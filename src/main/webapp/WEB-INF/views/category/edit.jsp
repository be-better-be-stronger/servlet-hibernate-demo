<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Category</title>
</head>
<body>
	<h2>Edit Category</h2>
	<c:url var="baseUrl" value="/admin/categories" />
	<form action="${baseUrl}/edit"
		method="post">
		<input type="hidden" name="_csrf" value="${sessionScope.CSRF_TOKEN}" />
		<input type="hidden" name="id" value="${category.id}" /> <label>Name:</label>
		<input type="text" name="name"
			value="<c:out value='${category.name}'/>" />
		<button type="submit">Save</button>
	</form>

	<p>
		<a href="${baseUrl}">Back</a>
	</p>
</body>
</html>
