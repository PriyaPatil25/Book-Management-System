<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<body>

<div class="container mt-5 d-flex justify-content-center">
<div class="card p-4 shadow" style="width: 600px;">

<h3 class="text-center">Register</h3>

<form action="RegisterServlet" method="post">

    <div class="mb-2">
        <label>Name</label>
        <input type="text" name="username" class="form-control" required>
    </div>

    <div class="mb-2">
        <label>Email</label>
        <input type="email" name="email" class="form-control" required>
    </div>

    <div class="mb-2">
        <label>Password</label>
        <input type="password" name="password" class="form-control" required>
    </div>

    <button class="btn btn-primary w-70">Register</button>

</form>


<a href="Login.jsp">Already have account? Login</a>

</div>
</div>
</body>
</html>