package com.jdbc.bank;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/createaccount")
public class CreateAccountServlet extends GenericServlet{

    private BankController bankcontroller = new BankController();

    @Override
    public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {
        long id = Long.parseLong(req.getParameter("id"));
        String name = req.getParameter("name");
        double balance = Double.parseDouble(req.getParameter("balance"));
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        // Get deposit amount from the request
     
        DAO dao=new DAO();
        BankModel model = new BankModel(id, name, balance);
        bankcontroller.createAccount(model);
         out.println("<h1 >Welocme "+name);
         out.println("Your account number is :"+id);
         out.println("You Successfully deposited your initial amount "+balance);
       out.println("<cenetr><h1>Account Created Successfully!</h1></cenetr>");
        req.getRequestDispatcher("webpage.jsp").forward(req, resp);
        try {
			dao.saveAccount(model);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
}
