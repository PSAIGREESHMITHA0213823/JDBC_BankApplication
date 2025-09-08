package com.jdbc.bank;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/Withdrawal")
public class WithdrawServlet extends GenericServlet {

    private BankController bankcontroller = new BankController();

    @Override
    public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {
        long id = Long.parseLong(req.getParameter("id"));
        double amount = Double.parseDouble(req.getParameter("amount"));

        BankModel account = bankcontroller.showAccount(id);

        if (account == null) {
            resp.getWriter().println("<h2>Account not found</h2>");
            return;
        }

        if (amount > account.getBalance()) {
            resp.getWriter().println("<h2>Insufficient Balance</h2>");
            return;
        }

        bankcontroller.deposit(id, -amount);
        req.getRequestDispatcher("webpage.jsp").forward(req, resp);
    }
}
