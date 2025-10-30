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
    <div id="header"><h2>Матвеева Полина Павловна, группа P3215, вариант 73319</h2></div>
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

        <input type="submit" value="Отправить" id="submitButton">
    </form>

    <div class="results">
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
</div>
</body>
<script src="${pageContext.request.contextPath}/resources/js/main.js"></script>
<script src="${pageContext.request.contextPath}/resources/js/coordinateSystem.js"></script>
<script src="${pageContext.request.contextPath}/resources/js/validator.js"></script>
</html>