<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Product List</title>
<style>
table {
	border-collapse: collapse;
	width: 100%;
}

th, td {
	border: 1px solid #ccc;
	padding: 8px;
}

th {
	white-space: nowrap;
}

.row {
	display: flex;
	gap: 12px;
	flex-wrap: wrap;
	align-items: flex-end;
}

.field {
	display: flex;
	flex-direction: column;
	gap: 4px;
}

.paging a {
	margin-right: 6px;
}

a {
	text-decoration: none;
}

.msg {
	padding: 8px;
	border: 1px solid #ddd;
	margin: 10px 0;
}
</style>
</head>
<body>
	<h2>Danh sách Product</h2>

	<%-- ===== Flash message (cho bước delete/redirect sau này) ===== --%>
	<c:if test="${not empty sessionScope.msg}">
		<div class="msg">
			<c:out value="${sessionScope.msg}" />
		</div>
		<c:remove var="msg" scope="session" />
	</c:if>


	<%-- ===== Normalize fallback để JSP không bị null ===== --%>
	<c:set var="st" value="${pageResult.state}" />
	<c:set var="qVal" value="${empty st.q ? '' : st.q}" />
	<c:set var="catVal" value="${empty st.cat ? '' : st.cat}" />
	<c:set var="sortVal" value="${st.sort}" />
	<c:set var="dirVal" value="${st.dir}" />
	<c:set var="sizeVal" value="${st.size}" />

	<%-- ===== Form GET: search + filter + sort + size ===== --%>
	<c:url var="listAction" value="/products" />
	<form action="${listAction}" method="get">
		<div class="row">
			<div class="field">
				<label>Từ khóa (q)</label>
				<input type="text" name="q" value="${fn:escapeXml(qVal)}"
					placeholder="Nhập tên sản phẩm..." />
			</div>

			<div class="field">
				<label>Category (cat)</label> <select name="cat">
					<option value="" ${empty catVal ? 'selected' : ''}>-- All --</option>
					<c:if test="${not empty categories}">
						<c:forEach var="cItem" items="${categories}">
							<option value="${cItem.id}" ${catVal == cItem.id ? 'selected' : ''}>
								<c:out value="${cItem.name}" />
							</option>
						</c:forEach>
					</c:if>
				</select>
			</div>

			<div class="field">
				<label>Sort</label> <select name="sort">
					<option value="id" ${sortVal == 'id' ? 'selected' : ''}>ID</option>
					<option value="name" ${sortVal == 'name' ? 'selected' : ''}>Name</option>
					<option value="price" ${sortVal == 'price' ? 'selected' : ''}>Price</option>
					<option value="stock" ${sortVal == 'stock' ? 'selected' : ''}>Stock</option>
					<option value="category" ${sortVal == 'category' ? 'selected' : ''}>Category</option>
				</select>
			</div>

			<div class="field">
				<label>Dir</label> <select name="dir">
					<option value="asc" ${dirVal == 'asc' ? 'selected' : ''}>ASC</option>
					<option value="desc" ${dirVal == 'desc' ? 'selected' : ''}>DESC</option>
				</select>
			</div>

			<div class="field">
				<label>Size</label> <select name="size">
					<option value="5" ${sizeVal == 5 ? 'selected' : ''}>5</option>
					<option value="10" ${sizeVal == 10 ? 'selected' : ''}>10</option>
					<option value="20" ${sizeVal == 20 ? 'selected' : ''}>20</option>
					<option value="50" ${sizeVal == 50 ? 'selected' : ''}>50</option>
				</select>
			</div>

			<div class="field">
				<button type="submit">Apply</button>
			</div>
		</div>

		<%-- Khi user bấm Apply, luôn reset về page=1 để tránh page out of range --%>
		<input type="hidden" name="page" value="1" />
	</form>

	<hr />

	<%-- ===== Base URL giữ state cho paging ===== --%>
	<c:url var="baseUrl" value="/products">
		<c:if test="${not empty qVal}">
			<c:param name="q" value="${qVal}" />
		</c:if>
		<c:if test="${not empty catVal}">
			<c:param name="cat" value="${catVal}" />
		</c:if>
		<c:param name="sort" value="${sortVal}" />
		<c:param name="dir" value="${dirVal}" />
		<c:param name="size" value="${sizeVal}" />
	</c:url>

	<c:set var="sep" value="${fn:contains(baseUrl,'?') ? '&' : '?'}" />

	<%-- ===== Bảng danh sách ===== --%>
	<table>
		<thead>
			<tr>
				<%-- ID --%>
				<c:set var="nextDirId"
					value="${(sortVal == 'id' && dirVal == 'asc') ? 'desc' : 'asc'}" />
				<c:url var="sortIdUrl" value="/products">
					<c:param name="q" value="${qVal}" />
					<c:param name="cat" value="${catVal}" />
					<c:param name="size" value="${sizeVal}" />
					<c:param name="sort" value="id" />
					<c:param name="dir" value="${nextDirId}" />
					<c:param name="page" value="1" />
				</c:url>
				<th><a href="${sortIdUrl}">ID</a></th>

				<%-- Name --%>
				<c:set var="nextDirName"
					value="${(sortVal == 'name' && dirVal == 'asc') ? 'desc' : 'asc'}" />
				<c:url var="sortNameUrl" value="/products">
					<c:param name="q" value="${qVal}" />
					<c:param name="cat" value="${catVal}" />
					<c:param name="size" value="${sizeVal}" />
					<c:param name="sort" value="name" />
					<c:param name="dir" value="${nextDirName}" />
					<c:param name="page" value="1" />
				</c:url>
				<th><a href="${sortNameUrl}">Name</a></th>

				<%-- Price --%>
				<c:set var="nextDirPrice"
					value="${(sortVal == 'price' && dirVal == 'asc') ? 'desc' : 'asc'}" />
				<c:url var="sortPriceUrl" value="/products">
					<c:param name="q" value="${qVal}" />
					<c:param name="cat" value="${catVal}" />
					<c:param name="size" value="${sizeVal}" />
					<c:param name="sort" value="price" />
					<c:param name="dir" value="${nextDirPrice}" />
					<c:param name="page" value="1" />
				</c:url>
				<th><a href="${sortPriceUrl}">Price</a></th>

				<%-- Stock --%>
				<c:set var="nextDirStock"
					value="${(sortVal == 'stock' && dirVal == 'asc') ? 'desc' : 'asc'}" />
				<c:url var="sortStockUrl" value="/products">
					<c:param name="q" value="${qVal}" />
					<c:param name="cat" value="${catVal}" />
					<c:param name="size" value="${sizeVal}" />
					<c:param name="sort" value="stock" />
					<c:param name="dir" value="${nextDirStock}" />
					<c:param name="page" value="1" />
				</c:url>
				<th><a href="${sortStockUrl}">Stock</a></th>

				<%-- Category --%>
				<c:set var="nextDirCat"
					value="${(sortVal == 'category' && dirVal == 'asc') ? 'desc' : 'asc'}" />
				<c:url var="sortCatUrl" value="/products">
					<c:param name="q" value="${qVal}" />
					<c:param name="cat" value="${catVal}" />
					<c:param name="size" value="${sizeVal}" />
					<c:param name="sort" value="category" />
					<c:param name="dir" value="${nextDirCat}" />
					<c:param name="page" value="1" />
				</c:url>
				<th><a href="${sortCatUrl}">Category</a></th>

				<th>Action</th>
			</tr>
		</thead>

		<tbody>
			<c:choose>
				<c:when test="${empty pageResult or empty pageResult.items}">
					<tr>
						<td colspan="6">Không có dữ liệu.</td>
					</tr>
				</c:when>
				<c:otherwise>
					<c:forEach var="p" items="${pageResult.items}">
						<tr>
							<td>
								<c:out value="${p.id}" />
							</td>
							<td>
								<c:url var="detailUrl" value="/products/detail">
									<c:param name="id" value="${p.id}" />
								</c:url>
								<a href="${detailUrl}"><c:out value="${p.name}" /></a>
							</td>
							<td>
								<c:out value="${p.price}" />
							</td>
							<td>
								<c:out value="${p.stock}" />
							</td>
							<td>
								<c:out value="${p.categoryName}" />
							</td>
							<td>
								<!-- ===== ADD TO CART ===== -->
								<form action="${pageContext.request.contextPath}/cart/add"
									method="post" style="display: inline-block; margin-right: 6px;">

									<input type="hidden" name="_csrf" value="${sessionScope.CSRF_TOKEN}" />
									<input type="hidden" name="productId" value="${p.id}" />

									<button type="submit">Add to cart</button>
								</form>
								
								<!-- EDIT -->
								<c:url var="editUrl" value="/products/edit">
									<c:param name="id" value="${p.id}" />
									<c:if test="${not empty qVal}">
										<c:param name="q" value="${qVal}" />
									</c:if>
									<c:if test="${not empty catVal}">
										<c:param name="cat" value="${catVal}" />
									</c:if>
									<c:param name="sort" value="${sortVal}" />
									<c:param name="dir" value="${dirVal}" />
									<c:param name="size" value="${sizeVal}" />
									<c:param name="page" value="${pageResult.page}" />
								</c:url>
								<button type="button" onclick="location.href='${editUrl}'">Edit</button>
								<c:url var="deleteAction" value="/products/delete" />
								<form action="${deleteAction}" method="post"
									style="display: inline;"
									onsubmit="return confirm('Xóa sản phẩm ${p.name}?');">

									<input type="hidden" name="_csrf"
										value="${sessionScope.CSRF_TOKEN}" />
									<input type="hidden" name="id" value="${p.id}" />

									<!-- giữ state -->
									<input type="hidden" name="q" value="${qVal}" />
									<input type="hidden" name="cat" value="${catVal}" />
									<input type="hidden" name="sort" value="${sortVal}" />
									<input type="hidden" name="dir" value="${dirVal}" />
									<input type="hidden" name="size" value="${sizeVal}" />
									<input type="hidden" name="page" value="${pageResult.page}" />

									<button type="submit">Delete</button>

								</form>
							</td>
						</tr>
					</c:forEach>
				</c:otherwise>
			</c:choose>
		</tbody>
	</table>


	<!-- PAGINATION -->
	<c:if test="${not empty pageResult and pageResult.totalPages > 1}">
		<c:set var="currentPage" value="${pageResult.page}" />
		<c:set var="totalPages" value="${pageResult.totalPages}" />

		<div
			style="margin-top: 20px; display: flex; gap: 10px; align-items: center;">
			<!-- First -->
			<c:choose>
				<c:when test="${currentPage <= 1}">
					<span style="opacity: .4; cursor: not-allowed;">First</span>
				</c:when>
				<c:otherwise>
					<a href="${baseUrl}${sep}page=1">First</a>
				</c:otherwise>
			</c:choose>

			<!-- Prev -->
			<c:choose>
				<c:when test="${currentPage <= 1}">
					<span style="opacity: .4; cursor: not-allowed;">Prev</span>
				</c:when>
				<c:otherwise>
					<a href="${baseUrl}${sep}page=${currentPage-1}">Prev</a>
				</c:otherwise>
			</c:choose>

			<%-- Page numbers --%>
			<c:forEach begin="1" end="${totalPages}" var="i">
				<c:choose>
					<c:when test="${i == currentPage}">
						<strong style="padding: 2px 6px; border: 1px solid #000;">${i}</strong>
					</c:when>
					<c:otherwise>
						<a href="${baseUrl}${sep}page=${i}"
							style="padding: 2px 6px; border: 1px solid #ccc; text-decoration: none;">${i}</a>
					</c:otherwise>
				</c:choose>
			</c:forEach>

			<%-- Next --%>
			<c:choose>
				<c:when test="${currentPage >= totalPages}">
					<span style="opacity: .4; cursor: not-allowed;">Next</span>
				</c:when>
				<c:otherwise>
					<a href="${baseUrl}${sep}page=${currentPage+1}">Next</a>
				</c:otherwise>
			</c:choose>

			<%-- Last --%>
			<c:choose>
				<c:when test="${currentPage >= totalPages}">
					<span style="opacity: .4; cursor: not-allowed;">Last</span>
				</c:when>
				<c:otherwise>
					<a href="${baseUrl}${sep}page=${totalPages}">Last</a>
				</c:otherwise>
			</c:choose>

		</div>
	</c:if>
</body>
</html>