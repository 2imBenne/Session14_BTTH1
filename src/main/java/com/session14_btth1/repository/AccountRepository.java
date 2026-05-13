package com.session14_btth1.repository;

import com.session14_btth1.entity.Account;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AccountRepository {

    @Autowired
    private SessionFactory sessionFactory;

    protected Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

    public List<Account> findAll() {
        return getCurrentSession().createQuery("from Account", Account.class).list();
    }

    public Account findById(Long id) {
        return getCurrentSession().get(Account.class, id);
    }

    public void update(Account account) {
        getCurrentSession().merge(account);
    }

    public void save(Account account) {
        getCurrentSession().persist(account);
    }
}
