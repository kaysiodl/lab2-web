package ru.kaysiodl.tag;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class HTMLGenerator {
    private String text;
    private int chars;
    private int words;
    private int lines;
    private String show;
    private String id;

    public String generateHTML(){
        return String.format("""
                <div class="text-counter-container" id="%s">
                <div class="text-counter-stats">
                    <div class="stats-header">Статистика текста:</div>
                    %s
                </div>
                <div class="text-counter-original">
                    <div class="original-header">Исходный текст:</div>
                    <pre class="text-counter-body">%s</pre>
                </div>
            </div>
               \s""", id, generateStats(show), text);
    }

    private String generateStats(String show){
        String statistics;
        statistics = switch (show) {
            case "chars" -> String.format("<div class=\"stat-item\">Символов: %s</div>", chars);
            case "words" -> String.format("<div class=\"stat-item\">Слов: %s</div>", words);
            case "lines" -> String.format("<div class=\"stat-item\">Строк: %s</div>", lines);
            default -> String.format("""
                    <div class="stat-item">Символов: %s</div>
                    <div class="stat-item">Слов: %s</div>
                    <div class="stat-item">Строк: %s</div>
                    """, chars, words, lines);
        };

        return statistics;
    }
}
