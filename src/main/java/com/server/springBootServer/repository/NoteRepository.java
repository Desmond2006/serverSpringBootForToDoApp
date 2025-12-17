package com.server.springBootServer.repository;

import com.server.springBootServer.model.Note;
import com.server.springBootServer.util.HibernateSessionFactoryUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class NoteRepository {

    public List<Note> findByUserId(Long userId) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Query<Note> query = session.createQuery(
                    "FROM Note WHERE user.id = :userId ORDER BY updatedAt DESC", Note.class);
            query.setParameter("userId", userId);
            return query.list();
        }
    }

    public Note findByIdAndUserId(Long noteId, Long userId) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Query<Note> query = session.createQuery(
                    "FROM Note WHERE id = :noteId AND user.id = :userId", Note.class);
            query.setParameter("noteId", noteId);
            query.setParameter("userId", userId);
            return query.uniqueResult();
        }
    }

    public Note save(Note note) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(note);
            tx.commit();
            return note;
        }
    }

    public Note update(Note note) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(note);
            tx.commit();
            return note;
        }
    }

    public void delete(Note note) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.remove(note);
            tx.commit();
        }
    }

    public List<Note> searchByTitleOrContent(Long userId, String query) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Query<Note> hqlQuery = session.createQuery(
                    "FROM Note WHERE user.id = :userId AND " +
                            "(LOWER(title) LIKE LOWER(:query) OR LOWER(content) LIKE LOWER(:query)) " +
                            "ORDER BY updatedAt DESC", Note.class);
            hqlQuery.setParameter("userId", userId);
            hqlQuery.setParameter("query", "%" + query + "%");
            return hqlQuery.list();
        }
    }
}