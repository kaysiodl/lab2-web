const plot = document.getElementById("coordinateSystem");
const rCheckboxes = document.querySelectorAll('.r-checkbox');
const submitButton = document.getElementById('submitButton');
const inputX = document.getElementById('x');
const inputY = document.getElementById('y');
const inputR = document.getElementById('r');
const xButtons = document.querySelectorAll('.x-button');
let selectedX = null;

let selectedR = [];
const clearButton = document.getElementById('clearButton');


function updateData() {
    return {
        x: selectedX,
        y: inputY.value,
        r: selectedR
    }
}

document.addEventListener('DOMContentLoaded', function () {
    draw();
    drawLabels();
    restoreState();
});

const originalStyles = new Map();

xButtons.forEach(button => {
    originalStyles.set(button, {
        background: button.style.background,
        color: button.style.color,
        borderColor: button.style.borderColor
    });

    button.addEventListener('click', function () {
        xButtons.forEach(btn => {
            const original = originalStyles.get(btn);
            btn.style.background = original.background;
            btn.style.color = original.color;
            btn.style.borderColor = original.borderColor;
        });

        this.style.background = '#c65e6c';
        this.style.color = 'white';
        this.style.borderColor = '#c65e6c';

        selectedX = this.value;
    });
});

rCheckboxes.forEach(checkbox => {
    checkbox.addEventListener('change', function () {
        if (this.checked) {
            selectedR.push(this.value);
        } else {
            selectedR = selectedR.filter(r => r !== this.value);
        }

        if (selectedR.length === 1) {
            const value = parseFloat(selectedR[0]);
            localStorage.setItem('selectedR', JSON.stringify(selectedR));
            animateLabels(value);
        } else {
            draw();
            drawLabels();
        }
        console.log('Selected R:', selectedR);
    });
});

submitButton.addEventListener('click', (event) => {
    event.preventDefault();
    const data = updateData();
    let isValid = printErrors(data);
    if (isValid) {
        sendToServer(data.x, data.y, data.r);
        location.href = "table.jsp";
    }
});

async function sendRequest(x, y, selectedR) {
    try {
        const params = new URLSearchParams();
        params.append('x', x);
        params.append('y', y);
        console.log(selectedR);
        selectedR.forEach(r => params.append('r', r));
        const response = await fetch(`/lab2/controller?${params}`, {
            method: 'GET'
        });

        if (!response.ok) throw new Error(`Ошибка: ${response.status}`);

        return await response.json();
    } catch (error) {
        throw new Error(`Ошибка подключения: ${error.message}`);
    }
}

function sendToServer(x, y, r) {
    sendRequest(x, y, r)
        .then(results => {
            results.forEach((data) => {
                let color = data.hit ? 'green' : 'red';
                drawPoint(x * 20 * 8 / r, -y * 20 * 8 / r, color);
                savePointToStorage({x: x * 20 * 8 / r, y: -y * 20 * 8 / r, color: color});
            })
        })
        .catch(err => {
            alert(err);
        });
}

plot.addEventListener('click', (e) => {
    if (selectedR.length !== 1) {
        clearErrors();
        printError(plot, selectedR.length === 0 ? 'Выберите значение R' : 'Выберите только один R для графика');
    } else {
        clearErrors();
        const rect = plot.getBoundingClientRect();
        const x = round(((e.clientX - rect.left - centerX) / 20 / 8) * selectedR[0], 3);
        const y = -round(((e.clientY - rect.top - centerY) / 20 / 8) * selectedR[0], 3);
        sendToServer(x, y, selectedR);
    }
})

function round(number, precision) {
    const coefficient = Math.pow(10, precision);
    return Math.round(number * coefficient) / coefficient;
}

function printError(element, message) {
    const errorDiv = document.createElement('div');
    errorDiv.className = 'error-text';
    errorDiv.textContent = message;
    errorDiv.style.color = 'red';
    errorDiv.style.fontStyle = '14px';
    errorDiv.style.textAlign = 'center';
    element.parentNode.insertBefore(errorDiv, element.nextSibling);
}

function printErrors(data) {
    clearErrors();
    let isValid = true;
    if (!validate(data.x)) {
        printError(inputX, 'Выберите значение Х');
        isValid = false;
    }
    if (!validate(data.y)) {
        printError(inputY, 'Введите значение Y');
        isValid = false;
    } else if (!validateNumber(data.y)) {
        printError(inputY, 'Введите целое или дробное число');
        isValid = false;
    } else if (!validateRange(data.y, -5, 3)) {
        printError(inputY, 'Число должно быть в пределах от -5 до 3');
        isValid = false;
    }
    if (!validate(data.r)) {
        printError(inputR, 'Выберите значение R');
        isValid = false;
    }
    return isValid;
}

function clearErrors() {
    document.querySelectorAll('.error-text').forEach(element => element.remove());
}

function savePointToStorage(point) {
    const points = JSON.parse(localStorage.getItem('canvasPoints') || '[]');
    points.push(point);
    console.log('saving point: ' + JSON.stringify(point));
    localStorage.setItem('canvasPoints', JSON.stringify(points));
}

function restoreState() {
    const savedR = JSON.parse(localStorage.getItem('selectedR') || '[]');
    selectedR = savedR;
    console.log('saved R: ' + JSON.stringify(selectedR));

    rCheckboxes.forEach(checkbox => {
        checkbox.checked = selectedR.includes(checkbox.value);
    });

    if (selectedR.length === 1) {
        const value = parseFloat(selectedR[0]);
        animateLabels(value);
    }

    restorePoints();
}


function restorePoints() {
    const points = JSON.parse(localStorage.getItem('canvasPoints') || '[]');
    console.log('restore points: ' + JSON.stringify(points));
    points.forEach(point => {
        console.log('saved point:', point);
        drawPoint(point.x, point.y, point.color);
    });
    ctx.fillStyle = 'black';
}

