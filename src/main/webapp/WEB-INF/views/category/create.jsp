<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Create Category</title>
</head>
<body>
	<h2>Create Category</h2>

	<c:url var="baseUrl" value="/admin/categories" />
	<form action="${baseUrl}/create" method="post">
		<input type="hidden" name="_csrf" value="${sessionScope.CSRF_TOKEN}" />
		<label>Name:</label> <input type="text" name="name" />
		<button type="submit">Create</button>
	</form>

	<p>
		<a href="${baseUrl}">Back</a>
	</p>
</body>
</html>
