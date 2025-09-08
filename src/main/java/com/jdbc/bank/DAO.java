package com.jdbc.bank;

import java.sql.*;

public class DAO {

    public void saveAccount(BankModel model) throws SQLException {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO person (accountId, accountHolder, balance) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setLong(1, model.getAccountId());
        ps.setString(2, model.getAccountHolder());
        ps.setDouble(3, model.getBalance());
        ps.executeUpdate();
    }

    public void updateBalance(long id, double amount) throws SQLException {
        Connection con = DBConnection.getConnection();
        String sql = "UPDATE person SET balance = balance + ? WHERE accountId = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setDouble(1, amount);
        ps.setLong(2, id);
        ps.executeUpdate();
    }
    public void updateBalance2(long id, double amount) throws SQLException {
        Connection con = DBConnection.getConnection();
        String sql = "UPDATE person SET balance = balance -  ? WHERE accountId = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setDouble(1, amount);
        ps.setLong(2, id);
        ps.executeUpdate();
    }
    

    public BankModel getAccount(long id) throws SQLException {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT * FROM person WHERE accountId = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setLong(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return new BankModel(rs.getLong(1), rs.getString(2), rs.getDouble(3));
        }
        return null;
    }
}
