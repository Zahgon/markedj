package io.github.gitbucket.markedj;

import io.github.gitbucket.markedj.extension.Extension;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.safety.Safelist;

public class Options {

    private boolean gfm = true;

    private boolean tables = true;

    private boolean breaks = false;

    private boolean sanitize = false;

    private String langPrefix = "lang-";

    private String headerPrefix = "";

    private Safelist safelist = new Safelist().addTags("a", "b", "blockquote", "br", "caption", "cite", "code", "col", "colgroup", "dd", "div", "dl", "dt", "em", "h1", "h2", "h3", "h4", "h5", "h6", "i", "img", "li", "ol", "p", "pre", "q", "small", "span", "strike", "strong", "sub", "sup", "table", "tbody", "td", "tfoot", "th", "thead", "tr", "u", "ul", "input", "del", "hr", "svg", "path").addAttributes("a", "href", "title").addProtocols("a", "href", "http", "https", "mailto", "ftp", "#").addAttributes("blockquote", "cite").addAttributes("col", "span", "width").addAttributes("colgroup", "span", "width").addAttributes("img", "align", "alt", "height", "src", "title", "width").addProtocols("img", "src", "http", "https").addAttributes("ol", "start", "type").addAttributes("q", "cite").addAttributes("table", "summary", "width").addAttributes("td", "abbr", "axis", "colspan", "rowspan", "width").addAttributes("th", "abbr", "axis", "colspan", "rowspan", "scope", "width").addAttributes("ul", "type").addAttributes("input", "type", "checked", "name", "value", "disabled").addAttributes("svg", "class", "viewBox", "version", "width", "height", "aria-hidden").addAttributes("path", "d").addAttributes(":all", "id", "class", "style");

    private List<Extension> extensions = new ArrayList<>();

    public void addExtension(Extension extension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Extension> getExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGfm(boolean gfm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTables(boolean tables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBreaks(boolean breaks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSanitize(boolean sanitize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLangPrefix(String langPrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHeaderPrefix(String headerPrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSafelist(Safelist safelist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isGfm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBreaks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSanitize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLangPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getHeaderPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Safelist getSafelist() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
