/*
 * Copyright 2023 GitBucket.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.github.gitbucket.markedj.extension.gfm.alert;

import io.github.gitbucket.markedj.Lexer;
import io.github.gitbucket.markedj.Parser;
import io.github.gitbucket.markedj.extension.Extension;
import io.github.gitbucket.markedj.extension.TokenConsumer;
import io.github.gitbucket.markedj.rule.FindFirstRule;
import io.github.gitbucket.markedj.rule.Rule;
import io.github.gitbucket.markedj.token.Token;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;

/**
 * @author t.marx
 */
public class GFMAlertExtension implements Extension {

    public static String EXPRESSION = "(?s)(?m)\\A^> \\[!(NOTE|TIP|IMPORTANT|WARNING|CAUTION)\\](.+?)(^\n|\\Z)";

    private static final Rule RULE = new FindFirstRule(EXPRESSION);

    private GFMAlertRenderer renderer = new DefaultGFMAlertRenderer();

    private GFMAlertOptions options;

    public GFMAlertExtension() {
        this(new GFMAlertOptions());
    }

    public GFMAlertExtension(GFMAlertOptions options) {
        this.options = options;
    }

    public void setRenderer(GFMAlertRenderer renderer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOptions(GFMAlertOptions options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LexResult lex(String source, final Lexer.LexerContext context, final TokenConsumer consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean handlesToken(String token) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String parse(Parser.ParserContext context, Function<Parser.ParserContext, String> tok) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String render(String message, GFMAlerts.Alert alert) {
        return renderer.render(options, message, alert);
    }
}
