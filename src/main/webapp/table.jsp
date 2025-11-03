<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Таблица с результатами</title>
    <link rel="stylesheet" href="resources/css/styles.css">
</head>
<body>
<div class="results">
    <a href="index.jsp" class="back-button">Назад</a>
    <h3>Результаты попадания</h3>
    <div class="table">
        <table id="resultsTable">
            <thead>
            <tr>
                <td>X</td>
                <td>Y</td>
                <td>R</td>
                <td>Результат</td>
                <td>Время</td>
                <td>Время выполнения</td>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${sessionScope.resultsBean.results}" var="result">
                <tr class="table-row">
                    <td>${result.x}</td>
                    <td>${result.y}</td>
                    <td>${result.r}</td>
                    <td>${result.hit}</td>
                    <td>${result.currentTime}</td>
                    <td>${result.time}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>
<button type="button" id="clearButton" class="clear-button">Очистить</button>
</body>
<script src="${pageContext.request.contextPath}/resources/js/table.js"></script>
<script src="${pageContext.request.contextPath}/resources/js/coordinateSystem.js"></script>

</html>
