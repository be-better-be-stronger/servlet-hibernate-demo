<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Orders</title>
<style>
table { border-collapse: collapse; width: 100%; }
th, td { border: 1px solid #ccc; padding: 8px; }
</style>
</head>
<body>
  <h2>Đơn hàng của tôi</h2>

  <table>
    <thead>
      <tr>
        <th>ID</th>
        <th>Status</th>
        <th>Total</th>
        <th>Created</th>
        <th></th>
      </tr>
    </thead>
    <tbody>
      <c:forEach var="o" items="${orders}">
        <tr>
          <td>${o.id}</td>
          <td>${o.status}</td>
          <td>${o.total}</td>
          <td>${o.createdAt}</td>
          <td>
            <a href="${pageContext.request.contextPath}/orders/detail?id=${o.id}">Detail</a>
          </td>
        </tr>
      </c:forEach>
    </tbody>
  </table>

  <c:set var="totalPages" value="${(total + size - 1) / size}" />
  <div style="margin-top:10px;">
    <c:forEach begin="1" end="${totalPages}" var="p">
      <a href="${pageContext.request.contextPath}/orders?page=${p}&size=${size}">
        <c:choose>
          <c:when test="${p == page}"><b>[${p}]</b></c:when>
          <c:otherwise>[${p}]</c:otherwise>
        </c:choose>
      </a>
    </c:forEach>
  </div>
</body>
</html>
