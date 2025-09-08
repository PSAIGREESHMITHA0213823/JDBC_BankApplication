package com.jdbc.bank;

import java.sql.SQLException;

public class BankController {

    private DAO dao = new DAO();

    public void createAccount(BankModel model) {
        try {
            dao.saveAccount(model);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deposit(long id, double amount) {
        try {
            dao.updateBalance(id, amount);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void withdraw(long id, double amount) {
        try {
            dao.updateBalance2(id, amount);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public BankModel showAccount(long id) {
        try {
            return dao.getAccount(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
