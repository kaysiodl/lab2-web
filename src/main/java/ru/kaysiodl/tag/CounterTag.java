package ru.kaysiodl.tag;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.SimpleTagSupport;
import lombok.Setter;

import java.io.IOException;
import java.io.StringWriter;

@Setter
public class CounterTag extends SimpleTagSupport {
    private String show;
    private String excludeSpaces;
    private String id;


    @Override
    public void doTag() throws JspException, IOException {
        JspWriter out = getJspContext().getOut();

        StringWriter writer = new StringWriter();
        getJspBody().invoke(writer);
        String text = writer.toString().trim();

        boolean excludeSpacesBool = "true".equalsIgnoreCase(this.excludeSpaces);
        String showMode = this.show == null ? "all" : this.show;
        String counterId = this.id != null ? this.id : String.valueOf(System.currentTimeMillis());

        TextCounter textCounter = new TextCounter();
        int chars = textCounter.countCharacters(text, excludeSpacesBool);
        int words = textCounter.countWords(text);
        int lines = textCounter.countLines(text);

        HTMLGenerator htmlGenerator = new HTMLGenerator(text, chars, words, lines, showMode, counterId);
        String html = htmlGenerator.generateHTML();

        out.print(html);
    }
}