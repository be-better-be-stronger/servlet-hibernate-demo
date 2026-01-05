<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Order Success</title></head>
<body>
  <h2>Đặt hàng thành công</h2>

  <p>Mã đơn: <b>${param.id}</b></p>

  <p>
    <a href="${pageContext.request.contextPath}/orders/detail?id=${param.id}">Xem chi tiết đơn</a>
  </p>
  <p>
    <a href="${pageContext.request.contextPath}/orders">Danh sách đơn</a>
  </p>
</body>
</html>
