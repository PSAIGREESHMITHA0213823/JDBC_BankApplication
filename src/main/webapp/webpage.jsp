<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Bank Menu</title>
    <style>
    body {
      margin: 0;
      font-family: 'Segoe UI', sans-serif;
      background-color: #FFF5E1;
      color: #333;
    }
     button {
      background-color:#a573f5;
      border: none;
      padding: 0.5rem 1rem;
      color: #FFFFFF;
      border-radius: 5px;
      cursor: pointer;
      margin-top: 0.5rem;
      font-size: 30px;
    }
    button:hover {
      background-color: #D48AA0;
    }
     
    
    </style>
</head>
<body>
<center>
<h2>Bank Operations</h2>

<form action="bank" method="post" >
     <button type="submit" name="choice" value="1"><a href="createaccount.jsp" target="blank" style="color: black; text-decoration: none;">
    Create Account</a></button><br><br>
   <button type="submit" name="choice" value="2"> <a href="SaveAccount.jsp" target="blank" style="color: black; text-decoration: none; "> Show Account</a></button><br><br>
     <button type="submit" name="choice" value="3"> <a href="deposit.jsp" target="blank"style="color: black; text-decoration: none;">Deposit</a></button><br><br>
    <button type="submit" name="choice" value="4"> <a href="Withdrawal.jsp"target="blank" style="color: black; text-decoration: none;">Withdraw</a></button><br><br> 
    <br>
     <button type="submit" name="choice" value="5"><a href="msg.jsp" style="color: black; text-decoration: none;">Exit<br>
    
</form>
</center>
</body>
</html>
