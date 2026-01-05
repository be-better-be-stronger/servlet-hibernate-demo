<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
</head>
<body>
		<h2>Đăng nhập</h2>

		<c:if test="${not empty error}">
				<p style="color: red;">
						<c:out value="${error}" />
				</p>
		</c:if>

		<form method="post" action="${pageContext.request.contextPath}/login">
				<input type="hidden" name="_csrf" value="${sessionScope.CSRF_TOKEN}" />
				<div>
						<label>Email</label> <input name="email" type="text" />
				</div>
				<div>
						<label>Password</label> <input name="password" type="password" />
				</div>
				<button type="submit">Login</button>
		</form>
</body>
</html>
