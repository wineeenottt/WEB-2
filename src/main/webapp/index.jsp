<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>WEB_LABWORK_2</title>
    <link rel="stylesheet" href="styles-index.css">
    <script src="libs/gsap/gsap.min.js" defer></script>
    <script src="libs/gsap/ScrollTrigger.min.js" defer></script>
    <script src="libs/gsap/ScrollSmoother.min.js" defer></script>
    <script src="libs/decimal.min.js"></script>
    <script src="script.js" defer></script>
</head>
<body>
<div class="wrapper">
    <div class="content">

        <header class="main-header">
            <div class="layers">
                <div class="layer__header">
                    <div class="layers__caption">Лабораторная работа 2</div>
                    <div class="layers__title">Косогова Мария <br/> Вариант 438931</div>
                </div>
                <div class="layer layers__base" style="background-image: url(img/layer-base.png);"></div>
                <div class="layer layers__middle" style="background-image: url(img/layer-middle.png);"></div>
                <div class="layer layers__front" style="background-image: url(img/layer-front.png);"></div>
            </div>
        </header>

        <main class="main" style="background-image: url(img/dungeon.jpg);">

            <div class="main-content">
                <form id="params" method="post" action="controller">
                    <div class="inputs">
                        <div class="x-input">
                            <fieldset>
                                <legend>Выберите X</legend>
                                <div class="x-group">
                                    <label class="x-button"><input type="checkbox" name="x" value="2">2</label>
                                    <label class="x-button"><input type="checkbox" name="x" value="1.5">1.5</label>
                                    <label class="x-button"><input type="checkbox" name="x" value="1">1</label>
                                    <label class="x-button"><input type="checkbox" name="x" value="0.5">0.5</label>
                                    <label class="x-button"><input type="checkbox" name="x" value="0">0</label>
                                    <label class="x-button"><input type="checkbox" name="x" value="-0.5">-0.5</label>
                                    <label class="x-button"><input type="checkbox" name="x" value="-1">-1</label>
                                    <label class="x-button"><input type="checkbox" name="x" value="-1.5">-1.5</label>
                                    <label class="x-button"><input type="checkbox" name="x" value="-2">-2</label>
                                </div>
                            </fieldset>
                        </div>

                        <div class="y-input">
                            <fieldset>
                                <legend>Введите Y</legend>
                                <input type="text" name="y" class="y-select" id="y" placeholder="[-5;5]">
                            </fieldset>
                        </div>
                        <c:if test="${not empty results}">
                            <c:set var="lastR" value="${results[fn:length(results)-1].r}" />
                        </c:if>
                        <div class="r-input">
                            <fieldset>
                                <legend>Выберите R</legend>
                               <div class="r-group">
                                   <label class="r-button ${lastR == 1 ? 'selected' : ''}">
                                       <input type="checkbox" name="r" value="1" ${lastR == 1 ? 'checked' : ''}>1
                                   </label>
                                   <label class="r-button ${lastR == 1.5 ? 'selected' : ''}">
                                       <input type="checkbox" name="r" value="1.5" ${lastR == 1.5 ? 'checked' : ''}>1.5
                                   </label>
                                   <label class="r-button ${lastR == 2 ? 'selected' : ''}">
                                       <input type="checkbox" name="r" value="2" ${lastR == 2 ? 'checked' : ''}>2
                                   </label>
                                   <label class="r-button ${lastR == 2.5 ? 'selected' : ''}">
                                       <input type="checkbox" name="r" value="2.5" ${lastR == 2.5 ? 'checked' : ''}>2.5
                                   </label>
                                   <label class="r-button ${lastR == 3 ? 'selected' : ''}">
                                       <input type="checkbox" name="r" value="3" ${lastR == 3 ? 'checked' : ''}>3
                                   </label>
                               </div>
                            </fieldset>
                        </div>

                        <c:if test="${not empty error}">
                            <div id="error" style="display: block;">
                                <c:out value="${error}" />
                            </div>
                        </c:if>

                        <c:if test="${empty error}">
                            <div id="error" hidden></div>
                        </c:if>
                    </div>

                    <div class="buttons">
                        <button type="submit" class="submit-button">Проверить</button>
                    </div>
                </form>
            </div>

            <div class="graphs-area">
                <h3>График</h3>
                    <div class="svg-wrapper">
                        <svg id="graph" width="550" height="550">
                            <polygon points="275,275 275,385 165,275" fill="color(srgb 56.1% 59.2% 47.5% / 87.5%)"/>
                            <rect x="275" y="165" width="220" height="110" fill="color(srgb 56.1% 59.2% 47.5% / 87.5%)" />
                            <defs>
                                <clipPath id="quarter-circle">
                                    <rect x="0" y="0" width="275" height="275"/>
                                </clipPath>
                            </defs>
                            <circle cx="275" cy="275" r="220"  clip-path="url(#quarter-circle)" fill="color(srgb 56.1% 59.2% 47.5% / 87.5%)"/>
                            <line x1="0" y1="275" x2="550" y2="275" stroke="black" stroke-width="3"/>
                            <line x1="275" y1="0" x2="275" y2="550" stroke="black" stroke-width="3"/>
                            <line x1="550" y1="275" x2="545" y2="270" stroke="black" stroke-width="3"/>
                            <line x1="550" y1="275" x2="545" y2="280" stroke="black" stroke-width="3"/>
                            <line x1="275" y1="0" x2="270" y2="5" stroke="black" stroke-width="3"/>
                            <line x1="275" y1="0" x2="280" y2="5" stroke="black" stroke-width="3"/>
                            <text x="540" y="290" stroke-width="3" font-size="14">x</text>
                            <text x="285" y="15"  stroke-width="3"font-size="14">y</text>
                            <line x1="55" y1="270" x2="55" y2="280" stroke="black" stroke-width="3"/>
                            <text id="x-minus-R" x="40" y="265" font-size="12">-R</text>
                            <line x1="165" y1="270" x2="165" y2="280" stroke="black" stroke-width="3"/>
                            <text id="x-minus-R2" x="150" y="265" font-size="12">-R/2</text>
                            <line x1="385" y1="270" x2="385" y2="280" stroke="black" stroke-width="3"/>
                            <text id="x-R2" x="375" y="265" font-size="12">R/2</text>
                            <line x1="495" y1="270" x2="495" y2="280" stroke="black" stroke-width="3"/>
                            <text id="x-R" x="485" y="265" font-size="12">R</text>
                            <line x1="270" y1="55" x2="280" y2="55" stroke="black" stroke-width="3"/>
                            <text id="y-R" x="285" y="60" font-size="12">R</text>
                            <line x1="270" y1="165" x2="280" y2="165" stroke="black" stroke-width="3"/>
                            <text id="y-R2" x="285" y="170" font-size="12">R/2</text>
                            <line x1="270" y1="385" x2="280" y2="385" stroke="black" stroke-width="3"/>
                            <text id="y-minus-R2" x="285" y="390" font-size="12">-R/2</text>
                            <line x1="270" y1="495" x2="280" y2="495" stroke="black" stroke-width="3"/>
                            <text id="y-minus-R" x="285" y="500" font-size="12">-R</text>
                            <c:if test="${not empty results}">
                                <c:set var="lastRow" value="${results[fn:length(results)-1]}"/>
                                <c:set var="scale" value="${220 / lastRow.r}" />
                                <c:forEach var="row" items="${results}">
                                    <c:set var="cx" value="${275 + (row.x * scale)}"/>
                                    <c:set var="cy" value="${275 - (row.y * scale)}"/>
                                    <circle class="point"
                                            cx="${cx}"
                                            cy="${cy}"
                                            r="4"
                                            fill="${row.hit ? 'green' : 'red'}"
                                            stroke="black"
                                            stroke-width="1"
                                            data-x="${row.x}"
                                            data-y="${row.y}"></circle>
                                </c:forEach>
                            </c:if>
                        </svg>
                    </div>
            </div>
            <div class="table">
                <table id="table-result">
                    <tr>
                        <th>X</th>
                        <th>Y</th>
                        <th>R</th>
                        <th>Продолжительность</th>
                        <th>Время</th>
                        <th>Попадание</th>
                    </tr>
                    <c:if test="${not empty results}">
                        <c:forEach begin="${fn:length(results)-5 >= 0 ? fn:length(results)-5 : 0}"
                                   end="${fn:length(results)-1}" var="item" items="${results}">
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
                    </c:if>
                    <c:if test="${empty results}">
                        <tr>
                            <td colspan="6">История пуста</td>
                        </tr>
                    </c:if>
                </table>
            </div>
        </main>
        <footer>
            Университет ИТМО, ФПиКТ, 2025
        </footer>
    </div>
</div>
</body>
</html>
