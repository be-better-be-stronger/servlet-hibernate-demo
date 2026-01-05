<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>
</head>
<body>
	<h2>Checkout</h2>
	
	
	<form action="${pageContext.request.contextPath}/orders/place"
		method="post">
		<input type="hidden" name="_csrf" value="${sessionScope.CSRF_TOKEN}" />
		<button type="submit">Đặt hàng</button>
	</form>

	<p>
		<a href="${pageContext.request.contextPath}/cart">Quay lại giỏ hàng</a>
	</p>
</body>
</html>
