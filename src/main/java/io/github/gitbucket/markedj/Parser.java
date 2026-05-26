package io.github.gitbucket.markedj;

import io.github.gitbucket.markedj.extension.Extension;
import io.github.gitbucket.markedj.rule.Rule;
import io.github.gitbucket.markedj.token.*;
import java.util.Map;
import java.util.Optional;
import java.util.Stack;

public class Parser {

    protected Options options;

    protected Renderer renderer;

    public Parser(Options options, Renderer renderer) {
        this.options = options;
        this.renderer = renderer;
    }

    public String parse(Stack<Token> src, Map<String, Lexer.Link> links) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String parseText(ParserContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String tok(ParserContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public class ParserContext {

        private Stack<Token> tokens = new Stack<>();

        private Token token = null;

        private InlineLexer inline;

        public ParserContext(Stack<Token> src, Map<String, Lexer.Link> links, Map<String, Rule> rules) {
            // reverse
            tokens = new Stack<>();
            while (!src.isEmpty()) {
                tokens.push(src.pop());
            }
            inline = new InlineLexer(rules, links, options, renderer);
        }

        public Token currentToken() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Token nextToken() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Token peekToken() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public InlineLexer getInlineLexer() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
