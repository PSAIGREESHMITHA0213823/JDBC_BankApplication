package com.jdbc.bank;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/bank")
public class BankFormServlet extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {
		
        int choice = Integer.parseInt(req.getParameter("choice"));

        switch (choice) {
            case 1:
                req.getRequestDispatcher("createAccount.jsp").forward(req, resp);
                break;
            case 2:
                req.getRequestDispatcher("showAccount.jsp").forward(req, resp);
                break;
            case 3:
                req.getRequestDispatcher("deposit.jsp").forward(req, resp);
                break;
            case 4:
                req.getRequestDispatcher("Withdrawal.jsp").forward(req, resp);
                break;
            case 5:
                resp.getWriter().println("<h2>App exited</h2>");
                break;
            default:
                resp.getWriter().println("<h2>Invalid choice</h2>");
        }
    }
	
}
