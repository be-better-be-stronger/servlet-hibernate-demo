<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Detail</title>
<style>
table {
	border-collapse: collapse;
	width: 100%;
}

th, td {
	border: 1px solid #ccc;
	padding: 8px;
}
</style>
</head>
<body>
	<c:if test="${not empty msg}">
		<p>${msg }</p>
	</c:if>
	<c:if test="${not empty err}">
		<p>${err }</p>
	</c:if>

	<h2>Chi tiết đơn hàng</h2>

	<c:if test="${empty order}">
		<p>Không tìm thấy đơn hàng.</p>
	</c:if>

	<c:if test="${not empty order}">
		<p>
			<b>ID:</b> ${order.id}
		</p>
		<p>
			<b>Status:</b> ${order.status}
		</p>
		<c:if test="${not empty order.cancelledAt}">
			<p>
				<b>Cancelled at:</b> ${order.cancelledAt}
			</p>
		</c:if>
		<p>
			<b>Total:</b> ${order.total}
		</p>
		<p>
			<b>Created:</b> ${order.createdAt}
		</p>
		<c:if test="${order.status == 'NEW' || order.status == 'PLACED'}">
			<form method="post"
				action="${pageContext.request.contextPath}/orders/cancel"
				onsubmit="return confirm('Hủy đơn này?');">
				<input type="hidden" name="_csrf" value="${sessionScope.CSRF_TOKEN}" />
				<input type="hidden" name="id" value="${order.id}" />
				<button type="submit">Hủy đơn</button>
			</form>
		</c:if>
		<h3>Items</h3>
		<table>
			<thead>
				<tr>
					<th>Product</th>
					<th>Qty</th>
					<th>Unit price</th>
					<th>Line total</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="i" items="${order.items}">
					<tr>
						<td>${i.productName}</td>
						<td>${i.qty}</td>
						<td>${i.unitPrice}</td>
						<td>${i.lineTotal}</td>

					</tr>
				</c:forEach>
			</tbody>
		</table>
	</c:if>

	<p>
		<a href="${pageContext.request.contextPath}/orders">Back</a>
	</p>
</body>
</html>
