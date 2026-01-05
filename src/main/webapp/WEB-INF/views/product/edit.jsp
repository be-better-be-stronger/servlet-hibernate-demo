<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Product</title>
<style>
.row {
	margin: 8px 0;
}

.label {
	display: inline-block;
	width: 110px;
}

.error {
	color: #c00;
	margin: 8px 0;
}

.field-error {
	color: #c00;
	font-size: 12px;
	margin-left: 110px;
}

input, select {
	min-width: 240px;
}
</style>
</head>
<body>
	<h2>Edit Product</h2>

	<%-- global error message (optional) --%>
	<c:if test="${not empty error}">
		<div class="error">
			<c:out value="${error}" />
		</div>
	</c:if>

	<form method="post"
		action="${pageContext.request.contextPath}/products/edit">

		<input type="hidden" name="_csrf" value="${sessionScope.CSRF_TOKEN}" />
		<input type="hidden" name="id" value="${p.id}" />

		<!-- giữ state list -->
		<input type="hidden" name="q" value="${state.q}" /> <input
			type="hidden" name="cat" value="${state.cat}" /> <input
			type="hidden" name="sort" value="${state.sort}" /> <input
			type="hidden" name="dir" value="${state.dir}" /> <input
			type="hidden" name="size" value="${state.size}" /> <input
			type="hidden" name="page" value="${state.page}" />

		<div class="row">
			<span class="label">ID</span> <b><c:out value="${p.id}" /></b>
		</div>

		<div class="row">
			<span class="label">Name</span> <input type="text" name="name"
				value="${fn:escapeXml(p.name)}" placeholder="Nhập tên sản phẩm..." />
		</div>
		<c:if test="${not empty errors and not empty errors['name']}">
			<div class="field-error">
				<c:out value="${errors['name']}" />
			</div>
		</c:if>

		<div class="row">
			<span class="label">Price</span> <input type="text" name="price"
				value="${p.price}" placeholder="Ví dụ: 199000" />
		</div>
		<c:if test="${not empty errors and not empty errors['price']}">
			<div class="field-error">
				<c:out value="${errors['price']}" />
			</div>
		</c:if>

		<div class="row">
			<span class="label">Stock</span> <input type="text" name="stock"
				value="${p.stock}" placeholder="Ví dụ: 10" />
		</div>
		<c:if test="${not empty errors and not empty errors['stock']}">
			<div class="field-error">
				<c:out value="${errors['stock']}" />
			</div>
		</c:if>

		<div class="row">
			<span class="label">Category</span> <select name="categoryId">
				<option value="" ${empty p.categoryId ? 'selected' : ''}>--
					Select --</option>

				<c:forEach var="cItem" items="${categories}">
					<option value="${cItem.id}"
						${p.categoryId == cItem.id ? 'selected' : ''}>
						<c:out value="${cItem.name}" />
					</option>
				</c:forEach>
			</select>
		</div>
		<c:if test="${not empty errors and not empty errors['categoryId']}">
			<div class="field-error">
				<c:out value="${errors['categoryId']}" />
			</div>
		</c:if>

		<c:url var="cancelUrl" value="/products">
			<c:if test="${not empty state.q}">
				<c:param name="q" value="${state.q}" />
			</c:if>
			<c:if test="${not empty state.cat}">
				<c:param name="cat" value="${state.cat}" />
			</c:if>
			<c:param name="sort" value="${state.sort}" />
			<c:param name="dir" value="${state.dir}" />
			<c:param name="size" value="${state.size}" />
			<c:param name="page" value="${state.page}" />
		</c:url>
		<div class="row" style="margin-top: 14px;">
			<button type="submit">Update</button>
			<a href="${cancelUrl}">Cancel</a>
		</div>
	</form>

</body>
</html>