<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>
</head>
<body>
	<h2>User Register (Case 2 – One-to-One)</h2>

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

	<form action="${pageContext.request.contextPath}/account/register"
		method="post">

		<input type="hidden" name="_csrf" value="${sessionScope.CSRF_TOKEN}" />
		<fieldset>
			<legend>Account</legend>
			<p>
				Email: <input type="text" name="email" />
			</p>
			<p>
				Password: <input type="password" name="password" />
			</p>
		</fieldset>

		<fieldset>
			<legend>Profile</legend>
			<p>
				Full name: <input type="text" name="fullName" />
			</p>
			<p>
				Phone: <input type="text" name="phone" />
			</p>
			<p>
				Address: <input type="text" name="address" size="60" />
			</p>
		</fieldset>

		<button type="submit">Register</button>
	</form>

	<hr />
	<p>
		<b>ORM check:</b> submit → xem log phải có 2 INSERT
	</p>
</body>
</html>
