package com.server.springBootServer.repository;

import com.server.springBootServer.model.Task;
import com.server.springBootServer.util.HibernateSessionFactoryUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TaskRepository {

    public List<Task> findByUserId(Long userId) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Query<Task> query = session.createQuery(
                    "FROM Task WHERE user.id = :userId ORDER BY createdAt DESC", Task.class);
            query.setParameter("userId", userId);
            return query.list();
        }
    }

    public Task findByIdAndUserId(Long taskId, Long userId) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Query<Task> query = session.createQuery(
                    "FROM Task WHERE id = :taskId AND user.id = :userId", Task.class);
            query.setParameter("taskId", taskId);
            query.setParameter("userId", userId);
            return query.uniqueResult();
        }
    }

    public Task save(Task task) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(task);
            tx.commit();
            return task;
        }
    }

    public Task update(Task task) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(task);
            tx.commit();
            return task;
        }
    }

    public void delete(Task task) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.remove(task);
            tx.commit();
        }
    }
}