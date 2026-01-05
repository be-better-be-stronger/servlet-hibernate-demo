<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8" />
<title>Create Product</title>
<style>
.row {
	margin: 10px 0;
}

.label {
	display: inline-block;
	width: 110px;
}

input, select {
	min-width: 260px;
}

.error {
	color: #c00;
	margin: 8px 0;
}
</style>
</head>
<body>

		<h2>Create Product</h2>

		<c:if test="${not empty error}">
				<div class="error">
						<c:out value="${error}" />
				</div>
		</c:if>

		<c:url var="baseUrl" value="/products"></c:url>

		<form method="post" action="${baseUrl}/create">
				<input type="hidden" name="_csrf" value="${sessionScope.CSRF_TOKEN}" />

				<div class="row">
						<span class="label">Name</span> <input type="text" name="name"
								value="${fn:escapeXml(p.name)}" />
				</div>

				<div class="row">
						<span class="label">Price</span> <input type="text" name="price"
								value="${p.price}" />
				</div>

				<div class="row">
						<span class="label">Stock</span> <input type="text" name="stock"
								value="${p.stock}" />
				</div>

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

				<div class="row" style="margin-top: 14px;">
						<button type="submit">Create</button>
						<a href="${baseUrl}">Cancel</a>
				</div>
        </form>

</body>
</html>
