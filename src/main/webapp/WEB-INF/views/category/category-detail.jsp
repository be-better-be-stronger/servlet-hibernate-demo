<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Category Details</title>
</head>
<body>
	<h2>Category: ${category.name}</h2>

	<h3>Products</h3>
	<c:if test="${empty category.products}">
		<p>Chưa có sản phẩm.</p>
	</c:if>

	<c:if test="${not empty category.products}">
		<table border="1" cellpadding="6">
			<tr>
				<th>ID</th>
				<th>Name</th>
				<th>Price</th>
				<th>Stock</th>
			</tr>
			<c:forEach var="p" items="${category.products}">
				<tr>
					<td>${p.id}</td>
					<td>
						<c:out value="${p.name}" />
					</td>
					<td>${p.price}</td>
					<td>${p.stock}</td>
				</tr>
			</c:forEach>
		</table>

		<c:url var="backUrl" value="/admin/categories" />
		<a href="${backUrl }">
			<button style="margin-top: 5px;">Back to category list</button>
		</a>
	</c:if>
</body>
</html>