package com.jdbc.bank;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/currentdeposit")
public class DepositServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get deposit amount from the request
        double amount = Double.parseDouble(request.getParameter("amount"));
        long id = Long.parseLong(request.getParameter("id"));
        String name=request.getParameter("name");
        out.println("<center> <h1> Welcome "+name+"</h1>");
        if(amount <1000)
        {
        	amount=amount-10;
        	
        	out.println("<center> <h2>Your id number is :"+id+"</h2>");
        	 out.println("<center><h3>₹" + amount + " deposited successfully!with 10 rupees penalty </h3></center> ");
            
        }
        else
        {
        	amount=amount+10;
        	out.println("<center> <h2>Your id number is :"+id+"<h2></center>");
        	 out.println("<center><h2>₹" + amount + " deposited successfully!with 10 ruppess bonus </h2> </center>");
        	 
        }

        // Display output in webpage
      
    }
}
