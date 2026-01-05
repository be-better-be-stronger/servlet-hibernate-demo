<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>

<h2>Giỏ hàng</h2>

<c:choose>
	<c:when test="${empty cart || empty cart.items}">
		<p>Giỏ hàng trống.</p>
	</c:when>

	<c:otherwise>
		<table border="1" cellpadding="8" cellspacing="0">
			<tr>
				<th>Sản phẩm</th>
				<th>Đơn giá</th>
				<th>Số lượng</th>
				<th>Tạm tính</th>
				<th>Thao tác</th>
			</tr>

			<c:set var="total" value="0" />

			<c:forEach var="it" items="${cart.items}">
				<c:set var="lineTotal" value="${it.unitPrice * it.qty}" />
				<c:set var="total" value="${total + lineTotal}" />

				<tr>
					<!-- OSIV: it.product lazy vẫn đọc được -->
					<td>${it.product.name}</td>
					<td>${it.unitPrice}</td>

					<td>
						<form method="post"
							action="${pageContext.request.contextPath}/cart/update-qty">
							<input type="hidden" name="_csrf" value="${sessionScope.CSRF_TOKEN}" />
							<input type="hidden" name="cartItemId" value="${it.id}" />
							<input type="number" name="qty" value="${it.qty}" min="0" />
							<button type="submit">Cập nhật</button>
						</form>
						<small>(0 = xóa)</small>
					</td>

					<td>${lineTotal}</td>

					<td>
						<form method="post"
							action="${pageContext.request.contextPath}/cart/remove-item">
							<input type="hidden" name="_csrf" value="${sessionScope.CSRF_TOKEN}" />
							<input type="hidden" name="cartItemId" value="${it.id}" />
							<button type="submit">Xóa</button>
						</form>
					</td>
				</tr>
			</c:forEach>

			<tr>
				<td colspan="3" align="right">
					<b>Tổng</b>
				</td>
				<td colspan="2">
					<b>${total}</b>
				</td>
			</tr>
		</table>

		<br />

		<div style="display: flex; gap: 10px; align-items: center;">
			<form method="post"
				action="${pageContext.request.contextPath}/cart/clear">
				<input type="hidden" name="_csrf" value="${sessionScope.CSRF_TOKEN}" />
				<button type="submit">Xóa hết</button>
			</form>

			<form method="post"
				action="${pageContext.request.contextPath}/orders/place">
				<input type="hidden" name="_csrf" value="${sessionScope.CSRF_TOKEN}" />
				<button type="submit">Đặt hàng</button>
			</form>
		</div>
		<a href="${pageContext.request.contextPath}/products"> Trang chủ </a>
	</c:otherwise>
</c:choose>
