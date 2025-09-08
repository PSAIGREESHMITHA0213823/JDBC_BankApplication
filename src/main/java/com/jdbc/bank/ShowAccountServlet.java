package com.jdbc.bank;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/SaveAccount")
public class ShowAccountServlet extends GenericServlet{

    private BankController bankcontroller = new BankController();

    @Override
    public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {
        long id = Long.parseLong(req.getParameter("id"));
        BankModel account = bankcontroller.showAccount(id);

        if (account == null) {
            resp.getWriter().println("<h2>Account not found</h2>");
        } else {
            resp.getWriter().println("<h2>Account ID: " + account.getAccountId() + "</h2>");
            resp.getWriter().println("<h2>Account Holder: " + account.getAccountHolder() + "</h2>");
            resp.getWriter().println("<h2>Balance: " + account.getBalance() + "</h2>");
        }

        req.getRequestDispatcher("webpage.jsp").forward(req, resp);
    }
}
