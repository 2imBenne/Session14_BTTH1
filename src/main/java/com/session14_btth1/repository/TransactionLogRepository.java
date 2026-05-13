package com.session14_btth1.repository;

import com.session14_btth1.entity.TransactionLog;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TransactionLogRepository {

    @Autowired
    private SessionFactory sessionFactory;

    protected Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

    public void save(TransactionLog log) {
        getCurrentSession().persist(log);
    }

    public List<TransactionLog> findAll() {
        return getCurrentSession().createQuery("from TransactionLog order by createdAt desc", TransactionLog.class).list();
    }
}
