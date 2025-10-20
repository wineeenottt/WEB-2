document.addEventListener("DOMContentLoaded", () => {
    window.addEventListener('scroll', () => {
        document.documentElement.style.setProperty('--scrollTop', `${this.scrollY}px`)
    });

    gsap.registerPlugin(ScrollTrigger, ScrollSmoother);
    ScrollSmoother.create({
        wrapper: '.wrapper',
        content: '.content'
    });

    let xVal = null;
    let rVal = null;

    const xCheckboxes = document.querySelectorAll('.x-button input[type="checkbox"]');
    const xLabels = document.querySelectorAll('.x-button');

    xCheckboxes.forEach((cb, i) => {
        cb.addEventListener('change', () => {
            if (cb.checked) {
                xCheckboxes.forEach((other, j) => {
                    if (other !== cb) other.checked = false;
                });

                xLabels.forEach((label, j) => {
                    label.classList.toggle('selected', xCheckboxes[j].checked);
                });
                xVal = parseFloat(cb.value);
            } else {
                xLabels[i].classList.remove('selected');
                xVal = null;
            }
        });
    });

    const rCheckboxes = document.querySelectorAll('.r-button input[type="checkbox"]');
    const rLabels = document.querySelectorAll('.r-button');

    rCheckboxes.forEach((cb, i) => {
        cb.addEventListener('change', () => {
            if (cb.checked) {
                rCheckboxes.forEach((other, j) => {
                    if (other !== cb) other.checked = false;
                });

                rLabels.forEach((label, j) => {
                    label.classList.toggle('selected', rCheckboxes[j].checked);
                });
                rVal = parseFloat(cb.value);
                updateR(rVal);
               // clearPoints();
               updatePointsColor(rVal);
            } else {
                rLabels[i].classList.remove('selected');
                rVal = null;
            }
        });
    });

    const checkedR = document.querySelector('.r-button input[type="checkbox"]:checked');
        if (checkedR) {
            rVal = parseFloat(checkedR.value);
            updateR(rVal);
             updatePointsColor(rVal);
        }

    function showError(message) {
        const errorElement = document.getElementById('error');
        errorElement.textContent = message;
        errorElement.hidden = false;
        errorElement.style.animation = 'none';
        void errorElement.offsetWidth;
        errorElement.style.animation = 'errorShake 0.5s ease-out';
    }

    function hideError() {
        document.getElementById('error').hidden = true;
    }

    function updateR(rVal) {
        if (!rVal) return;

        document.getElementById('x-R').textContent = rVal;
        document.getElementById('x-R2').textContent = (rVal / 2).toFixed(2);
        document.getElementById('x-minus-R').textContent = -rVal;
        let x_r_2 = -rVal/2;
        document.getElementById('x-minus-R2').textContent = x_r_2.toFixed(2);

        document.getElementById('y-R').textContent = rVal;
        document.getElementById('y-R2').textContent = (rVal / 2).toFixed(2);
        document.getElementById('y-minus-R').textContent = -rVal;
        let y_r_2 = -rVal/2;
        document.getElementById('y-minus-R2').textContent = y_r_2.toFixed(2);
    }

    function validateForm() {
        if (xVal === null) {
            showError('Выберите X');
            return false;
        }

        const yStr = document.getElementById('y').value.trim().replace(',', '.');
        if (!/^-?\d+(\.\d+)?$/.test(yStr)) {
            showError('Y должен быть числом');
            return false;
        }
        const yVal = new Decimal(yStr);

        if (yVal.lessThan(-5) || yVal.greaterThan(5)) {
            showError('Y должен быть числом в диапазоне [-5; 5]');
            return false;
        }

        if (rVal === null) {
            showError('Выберите R');
            return false;
        }

        hideError();
        return true;
    }

    const form = document.getElementById('params');
    form.addEventListener('submit', (e) => {
        if (!validateForm()) e.preventDefault();
    });

    const serverError = document.getElementById('error');
    if (serverError && serverError.textContent.trim() !== '') {
        showError(serverError.textContent);
    }

    const svgGraph = document.getElementById('graph');

    svgGraph.addEventListener('click', e => {
        if (rVal === null) {
            showError("Невозможно определить координаты точки: R не установлен! Выберите R");
            return false;
        }

        const SCALE = 220;
        const CENTER = 275;

        const xClick = e.clientX - svgGraph.getBoundingClientRect().left;
        const yClick = e.clientY - svgGraph.getBoundingClientRect().top;

        const xPoint = (xClick - CENTER) / SCALE * rVal;
        const yPoint = (CENTER - yClick) / SCALE * rVal;
        drawPoint(xPoint, yPoint, rVal);

        const formData  = new URLSearchParams();
        formData.append('x', xPoint);
        formData.append('y', yPoint);
        formData.append('r', rVal);

        fetch('/WEB_LAB2/controller', {
            method: 'POST',
            body: formData,
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded'
            }
        })
            .then(response => {
                if (!response.ok) {
                    throw new Error(`Сервер вернул ошибку: ${response.status}`);
                }
                return response.text();
            })
            .then(html => {
                document.open();
                document.write(html);
                document.close();
            })
            .catch(error => {
                showError(`${error.message}`);
            });
    });

    function drawPoint(x, y, r) {
        const svgGraph = document.getElementById('graph');
        const CENTER = 275;
        const SCALE = 220;

        const xPixel = CENTER + x / r * SCALE;
        const yPixel = CENTER - y / r * SCALE;

        const point = document.createElementNS('http://www.w3.org/2000/svg', 'circle');
        point.setAttribute('cx', xPixel);
        point.setAttribute('cy', yPixel);
        point.setAttribute('r', 4);
        point.setAttribute('fill', 'yellow');
        point.setAttribute('stroke', 'black');
        point.setAttribute('stroke-width', '1');

        svgGraph.appendChild(point);
    }

//    function clearPoints() {
//        const svgGraph = document.getElementById('graph');
//        const points = svgGraph.querySelectorAll('.point');
//        points.forEach(point => point.remove());
//    }

//function isHit (x,y,rVal,callback) {
//        const formData  = new URLSearchParams();
//        formData.append('update', 'true')
//        formData.append('x', x.toFixed(10));
//        formData.append('y', y.toFixed(10));
//        formData.append('r', rVal);
//
//        fetch('/WEB_LAB2/controller', {
//            method: 'POST',
//             headers: {
//                    'Content-Type': 'application/x-www-form-urlencoded'
//                },
//            body: formData
//        }).then(response => {
//                  if (!response.ok) {
//                      throw new Error(`Ошибка HTTP: ${response.status}`);
//                  }
//                  return response.json();
//              })
//             .then(data => {
//                     callback(data.isHit);
//                 })
//              .catch(error => {
//                  console.error("Ошибка при запросе:", error);
//                  callback(false);
//              });
//          }

function updatePointsColor(rVal) {
    const CENTER = 275;
    const SCALE = 220;

    document.querySelectorAll("circle.point").forEach(point => {
        const x = parseFloat(point.dataset.x);
        const y = parseFloat(point.dataset.y);

        const cx = CENTER + (x / rVal) * SCALE;
        const cy = CENTER - (y / rVal) * SCALE;

        if (cx < 0 || cx > 550 || cy < 0 || cy > 550) {
            const errorElement = document.getElementById('error');
            errorElement.textContent = "Невозможно определить координаты точки/точек. Она/они выходят за пределы графика при текущем R";
            errorElement.hidden = false;
            errorElement.style.display = "block";
            errorElement.style.animation = 'none';
            void errorElement.offsetWidth;
            errorElement.style.animation = 'errorShake 0.5s ease-out';
            setTimeout(() => {
                errorElement.hidden = true;
                errorElement.style.display = "none";
            }, 3000);
        }

        point.setAttribute("cx", cx);
        point.setAttribute("cy", cy);

        const isHit = checkArea(x, y, rVal);
        point.setAttribute("fill", isHit ? "green" : "red");
    });
}

function checkArea(x, y, r) {
    return areaRectangle(x, r, y) || areaCircle(x, r, y) || areaTriangle(x, r, y);
}

function areaRectangle(x, r, y) {
    return x >= 0 && y >= 0 && x <= r && y <= r/2;
}

function areaCircle(x, r, y) {
    return x <= 0 && y >= 0 && (x*x + y*y <= r*r);
}

function areaTriangle(x, r, y) {
    return x <= 0 && y <= 0 && y >= -x - r/2;
}

});

