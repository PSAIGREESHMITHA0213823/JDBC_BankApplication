<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Deposit</title>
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
    }</style>
</head>
<body>
<center>
<h2>Deposit Money</h2>
<form action="currentdeposit" method="post">
    Account ID: <input type="number" name="id" required  ><br><br>
    Name: <input type="text" name="name" required><br><br>
    Amount: <input type="number" step="0.01" name="amount" required ><br><br>
    
    
    <input type="submit" value="Deposit" target="blank">
</form>
</center>
</body>
</html>
