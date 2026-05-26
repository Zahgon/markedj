package io.github.gitbucket.markedj.token;

public class CodeToken implements Token {

    private String code;

    private String lang;

    private boolean escaped;

    public CodeToken(String code, String lang, boolean escaped) {
        this.code = code;
        this.lang = lang;
        this.escaped = escaped;
    }

    public String getCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLang() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEscaped() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
