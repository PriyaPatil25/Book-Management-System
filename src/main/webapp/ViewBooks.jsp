<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<body class="bg-light">

<div class="container mt-5">

    <h4>Welcome, ${sessionScope.user.myname}</h4>

    <h2 class="text-center mb-3">Book List</h2>

    <div class="mb-3">
        <a href="AddBook.jsp" class="btn btn-success">Add Book</a>
        <a href="LogoutServlet" class="btn btn-danger float-end">Logout</a>
    </div>

    <table class="table table-bordered table-hover text-center">

        <tr class="table-dark">
            <th>Sr. No.</th>
            <th>Title</th>
            <th>Author</th>
            <th>Price</th>
           <!-- <th>Delete</th>
            <th>Edit</th> -->
            <th>Action</th>
        </tr>

        <c:forEach var="b" items="${booklist}" varStatus="status">
        <tr>
            <!-- td>${b.id}</td> -->
            <td>${status.index + 1}</td>
            <td>${b.title}</td>
    		<td>${b.author}</td>
   			<td>${b.price}</td>

            <td>
            
            <a href="EditBookServlet?id=${b.id}" 
                   class="btn btn-warning btn-sm me-3">
                   Edit ✏️
                </a>
                
                
                <a href="DeleteBookServlet?id=${b.id}" 
                   class="btn btn-danger btn-sm"
                   onclick="return confirm('Are you sure?')">
                   Delete 🗑️
                </a>&nbsp;&nbsp;&nbsp;&nbsp;
                
            </td>

            <!-- <td>
                <a href="EditBookServlet?id=${b.id}" 
                   class="btn btn-warning btn-sm">
                   Edit
                </a>
            </td>  -->
        </tr>
        </c:forEach>

    </table>

</div>

</body>
</html>