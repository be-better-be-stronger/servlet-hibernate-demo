<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin - Categories</title>
</head>
<body>
	<h2>Admin - Category Management</h2>

	<c:if test="${not empty msg}">
		<p style="color: green;">
			<c:out value="${msg}" />
		</p>
	</c:if>
	<c:if test="${not empty err}">
		<p style="color: red;">
			<c:out value="${err}" />
		</p>
	</c:if>
	
	<c:url var="baseUrl" value="/admin/categories" />

	<p>
		<a href="${baseUrl}/create">
			+ Create category </a>
	</p>


	<table border="1" cellpadding="8" cellspacing="0">
		<thead>
			<tr>
				<th>ID</th>
				<th>Name</th>
				<th>Actions</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="cItem" items="${categories}">
				<tr>
					<td>${cItem.id}</td>
					<td><c:out value="${cItem.name}" /></td>
					<td> <a
						href="${baseUrl}/products?catId=${cItem.id}"> Show products </a> |
						<a href="${baseUrl}/edit?id=${cItem.id}"> Update </a> |
						<form action="${baseUrl}/delete" method="post"
							style="display: inline;">
							<input type="hidden" name="_csrf"
								value="${sessionScope.CSRF_TOKEN}" /> <input type="hidden"
								name="id" value="${cItem.id}" />
							<%-- nếu bạn có CSRF filter: nhét token vào đây --%>
							<button type="submit"
								onclick="return confirm('Delete this category?');">
								Delete</button>
						</form></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>
