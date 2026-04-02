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

<h3 class="text-center">Edit Book</h3>

<form action="UpdateBookServlet" method="post">

<input type="hidden" name="id" value="${b.id}">

<div class="mb-2">
    <label>Title</label>
    <input type="text" name="title" value="${b.title}" class="form-control" required>
</div>

<div class="mb-2">
    <label>Author</label>
    <input type="text" name="author" value="${b.author}" class="form-control" required>
</div>

<div class="mb-2">
    <label>Price</label>
    <input type="number" name="price" value="${b.price}" class="form-control" required>
</div>

<button class="btn btn-primary w-70">Update Book</button>

</form>

</div>
</div>

</body>
</html>