package io.github.gitbucket.markedj;

import static io.github.gitbucket.markedj.Utils.*;

public class Renderer {

    protected Options options;

    public Renderer(Options options) {
        this.options = options;
    }

    public String code(String code, String lang, boolean escaped) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String blockquote(String quote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String html(String html) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String heading(String text, int level, String raw) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String hr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String list(String body, boolean ordered) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String listitem(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String paragraph(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String table(String header, String body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String tablerow(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String tablecell(String content, TableCellFlags flags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String strong(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String em(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String codespan(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String br() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String del(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String link(String href, String title, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String image(String href, String title, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String nolink(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String text(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class TableCellFlags {

        private boolean header;

        private String align;

        public TableCellFlags(boolean header, String align) {
            this.header = header;
            this.align = align;
        }

        public boolean isHeader() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getAlign() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
