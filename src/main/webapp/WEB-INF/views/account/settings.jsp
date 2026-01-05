<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Account Settings</title>
</head>
<body>
	<h2>Account Settings</h2>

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

	<form action="${pageContext.request.contextPath}/account/delete"
		method="post"
		onsubmit="return confirm('Disable account? Your profile will be deleted.');">
		<input type="hidden" name="_csrf" value="${sessionScope.CSRF_TOKEN}" />
		<button type="submit">Disable Account</button>
	</form>

	<p>
		<b>ORM check:</b> submit → Hibernate DELETE user_profiles
	</p>
</body>
</html>
