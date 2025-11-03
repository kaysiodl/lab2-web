class TextCounter extends HTMLElement {
    connectedCallback() {
        setTimeout(() => {
            this.processContent();
        }, 50);
    }

    processContent() {
        const text = this.extractTextFromHTML(this.innerHTML);
        this.renderCounter(text);
    }

    extractTextFromHTML(html) {
        const temp = document.createElement('div');
        temp.innerHTML = html;
        return temp.textContent || temp.innerText || '';
    }

    renderCounter(text) {
        const show = this.getAttribute('show') || 'all';
        const excludeSpaces = this.getAttribute('excludeSpaces') === 'true';
        const id = this.getAttribute('id') || 'counter';

        const chars = this.countCharacters(text, excludeSpaces);
        const words = this.countWords(text);
        const lines = this.countLines(text);

        let statistics = '';

        switch (show) {
            case 'chars':
                statistics = `<div class="stat-item">Символов: ${chars}</div>`;
                break;
            case 'words':
                statistics = `<div class="stat-item">Слов: ${words}</div>`;
                break;
            case 'lines':
                statistics = `<div class="stat-item">Строк: ${lines}</div>`;
                break;
            case 'all':
            default:
                statistics = `
                    <div class="stat-item">Символов: ${chars}</div>
                    <div class="stat-item">Слов: ${words}</div>
                    <div class="stat-item">Строк: ${lines}</div>
                `;
        }

        this.innerHTML = `
            <div class="text-counter-container" id="${id}">
                <div class="text-counter-stats">
                    <div class="stats-header">Статистика текста:</div>
                    ${statistics}
                </div>
                <div class="text-counter-original">
                    <div class="original-header">Исходный текст:</div>
                    <pre class="text-counter-body">${text}</pre>
                </div>
            </div>
        `;
    }

    countCharacters(text, excludeSpaces) {
        if (!text) return 0;
        let str = text;
        if (excludeSpaces) {
            str = str.replace(/\s/g, '');
            console.log('text without spaces: ' + str, str.length);
        }
        console.log('text with spaaces: ' + str, str.length);
        return str.length;
    }

    countWords(text) {
        if (!text) return 0;
        const wordsArray = text.trim().split(/\s+/);
        return wordsArray.filter(word => word.length > 0).length;
    }

    countLines(text) {
        if (!text) return 0;
        const linesArray = text.split('\n');
        return linesArray.filter(line => line.trim().length > 0).length;
    }
}

customElements.define('text-counter', TextCounter);