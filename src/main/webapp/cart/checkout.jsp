<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Checkout - Shopping Cart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css" type="text/css"/>
</head>
<body>

    <h1>Checkout</h1>
    <p>Thanks for your order.</p>

    <table border="1">
        <thead>
            <tr>
                <th>Quantity</th>
                <th>Description</th>
                <th class="right">Price</th>
                <th class="right">Amount</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="item" items="${cart.items}">
                <tr>
                    <td><c:out value="${item.quantity}"/></td>
                    <td><c:out value="${item.product.description}"/></td>
                    <td class="right"><c:out value="${item.product.formattedPrice}"/></td>
                    <td class="right"><c:out value="${item.formattedTotal}"/></td>
                </tr>
            </c:forEach>
            <tr>
                <td colspan="3" class="right"><b>Total</b></td>
                <td class="right"><c:out value="${cart.formattedSubtotal}"/></td>
            </tr>
        </tbody>
    </table>

    <form action="${pageContext.request.contextPath}/cart" method="post">
        <input type="hidden" name="action" value="shop">
        <input type="submit" value="Continue Shopping">
    </form>

    <form action="${pageContext.request.contextPath}/cart" method="post">
        <input type="hidden" name="action" value="confirm">
        <input type="submit" value="Confirm Order">
    </form>
</body>
</html>
