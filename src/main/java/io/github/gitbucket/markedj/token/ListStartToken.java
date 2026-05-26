package io.github.gitbucket.markedj.token;

public class ListStartToken implements Token {

    private boolean orderd;

    public ListStartToken(boolean orderd) {
        this.orderd = orderd;
    }

    public boolean isOrderd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
