package io.github.gitbucket.markedj;

import io.github.gitbucket.markedj.rule.Rule;
import io.github.gitbucket.markedj.token.*;
import java.util.*;
import static io.github.gitbucket.markedj.Utils.*;
import io.github.gitbucket.markedj.extension.Extension;

public class Lexer {

    protected Options options;

    protected Map<String, Rule> rules = null;

    public Lexer(Options options) {
        this.options = options;
        if (!options.isGfm()) {
            this.rules = Grammer.BLOCK_RULES;
        } else if (options.isTables()) {
            this.rules = Grammer.BLOCK_TABLE_RULES;
        } else {
            this.rules = Grammer.BLOCK_GFM_RULES;
        }
    }

    public LexerResult lex(String src) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void token(String src, boolean top, boolean bq, LexerContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class LexerContext {

        private Stack<Token> tokens = new Stack<>();

        private Map<String, Link> links = new HashMap<>();

        public void pushToken(Token token) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void defineLink(String key, Link link) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Stack<Token> getTokens() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Map<String, Link> getLinks() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class LexerResult {

        private Stack<Token> tokens;

        private Map<String, Link> links = new HashMap<>();

        public LexerResult(Stack<Token> tokens, Map<String, Link> links) {
            this.tokens = tokens;
            this.links = links;
        }

        public Stack<Token> getTokens() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Map<String, Link> getLinks() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Link {

        private String href;

        private String title;

        public Link(String href, String title) {
            this.href = href;
            this.title = title;
        }

        public String getHref() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getTitle() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
