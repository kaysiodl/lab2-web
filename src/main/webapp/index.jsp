<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="ru.kaysiodl.bean.ResultsBean" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Lab2-web</title>
    <link rel="stylesheet" href="./resources/css/styles.css">
</head>
<body>
<div class="container">
    <div id="header"><h2>Матвеева Полина Павловна, группа P3215, <a href="variant.jsp">вариант 73319</a></h2></div>
    <canvas id="coordinateSystem" width="400px" height="400px"></canvas>
    <form id="pointForm">
        <div class="input-form">
            <label for="x">Значение X:</label>
            <div id="x">
                <%
                    for (int xVal = -3; xVal <= 5; xVal++) {
                %>
                <button type="button" class="x-button" value="<%= xVal %>"><%= xVal %>
                </button>
                <%
                    }
                %>
            </div>
        </div>

        <div class="input-form">
            <label for="y">Значение Y:</label>
            <input type="text" id="y" name="y" maxlength="7">
        </div>

        <div class="input-form">
            <label id="r"> Введите значение R:
                <%
                    for (int rVal = 1; rVal <= 5; rVal++) {
                %>
                <input type="checkbox" class="r-checkbox" value="<%= rVal %>"><%= rVal %>
                <%
                    }
                %>
            </label>
        </div>

        <input type="submit" value="Отправить" id="submitButton" class="navigationButton">
        <a href="${pageContext.request.contextPath}/table.jsp" id="resultsButton" class="navigationButton">
            Перейти к результатам
        </a>
    </form>
</div>
</body>
<script>
    const resultsFromBean = [
        <c:forEach items="${sessionScope.resultsBean.results}" var="result">
        { x: ${result.x}, y: ${result.y}, r: ${result.r}, hit: ${result.hit} },
        </c:forEach>
    ];
</script>
<script src="${pageContext.request.contextPath}/resources/js/main.js"></script>
<script src="${pageContext.request.contextPath}/resources/js/coordinateSystem.js"></script>
<script src="${pageContext.request.contextPath}/resources/js/validator.js"></script>
</html>