<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Calculator Result</title>

<style>
body{
    font-family:Arial,sans-serif;
    background:#f2f2f2;
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
}

.container{
    background:white;
    padding:30px;
    border-radius:10px;
    box-shadow:0 0 10px gray;
    text-align:center;
}

h1{
    color:green;
}

a{
    text-decoration:none;
    background:#007bff;
    color:white;
    padding:10px 20px;
    border-radius:5px;
}
</style>
</head>
<body>

<div class="container">

<h1>Calculation Result</h1>

<h3>
Expression:
<%= request.getAttribute("expression") %>
</h3>

<h2>
Result:
<%= request.getAttribute("result") %>
</h2>

<br><br>

<a href="index.html">Back to Calculator</a>

</div>

</body>
</html>