package io.github.gitbucket.markedj.token;

import java.util.List;

public class TableToken implements Token {

    private List<String> header;

    private List<String> align;

    private List<List<String>> cells;

    public TableToken(List<String> header, List<String> align, List<List<String>> cells) {
        this.header = header;
        this.align = align;
        this.cells = cells;
    }

    public List<String> getHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getAlign() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<List<String>> getCells() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
