<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Product Detail</title>
</head>
<body>
	<h2>Product Detail</h2>

	<table border="1" cellpadding="8" cellspacing="0">
		<tr>
			<th>ID</th>
			<td><c:out value="${product.id}" /></td>
		</tr>
		<tr>
			<th>Name</th>
			<td><c:out value="${product.name}" /></td>
		</tr>
		<tr>
			<th>Price</th>
			<td><c:out value="${product.price}" /></td>
		</tr>
		<tr>
			<th>Stock</th>
			<td><c:out value="${product.stock}" /></td>
		</tr>
		<tr>
			<th>Category</th>
			<td><c:out value="${product.categoryName}" /></td>
		</tr>
	</table>

	<p><a href="<%=request.getContextPath()%>/products">Back to list</a></p>
</body>
</html>