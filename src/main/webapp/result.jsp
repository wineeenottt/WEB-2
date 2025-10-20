<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="styles-result.css">
</head>
<body>
<main class="main" style="background-image: url(img/dungeon.jpg);">
    <form method="get" action="controller"> <button type="submit" class="submit">Очистить таблицу</button></form>
    <div class="table-wrapper" >
    <div class="table">
        <table id="table-result" >
            <th>X</th>
            <th>Y</th>
            <th>R</th>
            <th>Продолжительность</th>
            <th>Время</th>
            <th>Попадание</th>
            <c:forEach var="item" items="${results}">
                <tr>
                    <td>${item.x}</td>
                    <td>${item.y}</td>
                    <td>${item.r}</td>
                    <td>${item.executionTime} мс</td>
                    <td>${item.nowTime}</td>
                    <td><c:choose>
                        <c:when test="${item.hit}">Да</c:when>
                        <c:otherwise>Нет</c:otherwise>
                    </c:choose></td>
                </tr>
            </c:forEach>
        </table>
    </div>
    </div>
    <br/>
    <div>
        <a href="/WEB_LAB2/">
        <button name="back" id="back-btn">Вернуться на главную</button>
        </a>
    </div>
</main>
<footer>
    Университет ИТМО, ФПиКТ, 2025
</footer>
</body>
</html>

