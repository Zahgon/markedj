package io.github.gitbucket.markedj;

import io.github.gitbucket.markedj.rule.Rule;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import static io.github.gitbucket.markedj.Utils.*;

public class InlineLexer {

    protected Map<String, Rule> rules;

    protected Options options;

    protected Renderer renderer;

    protected boolean inLink = false;

    protected Map<String, Lexer.Link> links;

    public InlineLexer(Map<String, Rule> rules, Map<String, Lexer.Link> links, Options options, Renderer renderer) {
        this.rules = rules;
        this.links = links;
        this.options = options;
        this.renderer = renderer;
    }

    public String output(String src) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String outputLink(List<String> cap, Lexer.Link link) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
    //    protected String smartypants(String text){ // TODO
    //        return text;
    //    }
}
