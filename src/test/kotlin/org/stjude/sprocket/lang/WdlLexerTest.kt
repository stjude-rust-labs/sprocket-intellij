package org.stjude.sprocket.lang

import com.intellij.psi.TokenType
import com.intellij.psi.tree.IElementType
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test
import org.stjude.sprocket.lang.psi.WdlTokenTypes

class WdlLexerTest {
    @Test
    fun `keywords lex to a single keyword token`() {
        assertSingleToken("after", WdlTokenTypes.KW_AFTER)
        assertSingleToken("alias", WdlTokenTypes.KW_ALIAS)
        assertSingleToken("as", WdlTokenTypes.KW_AS)
        assertSingleToken("call", WdlTokenTypes.KW_CALL)
        assertSingleToken("command", WdlTokenTypes.KW_COMMAND)
        assertSingleToken("else", WdlTokenTypes.KW_ELSE)
        assertSingleToken("enum", WdlTokenTypes.KW_ENUM)
        assertSingleToken("from", WdlTokenTypes.KW_FROM)
        assertSingleToken("hints", WdlTokenTypes.KW_HINTS)
        assertSingleToken("if", WdlTokenTypes.KW_IF)
        assertSingleToken("in", WdlTokenTypes.KW_IN)
        assertSingleToken("import", WdlTokenTypes.KW_IMPORT)
        assertSingleToken("input", WdlTokenTypes.KW_INPUT)
        assertSingleToken("left", WdlTokenTypes.KW_LEFT)
        assertSingleToken("meta", WdlTokenTypes.KW_META)
        assertSingleToken("object", WdlTokenTypes.KW_OBJECT)
        assertSingleToken("output", WdlTokenTypes.KW_OUTPUT)
        assertSingleToken("parameter_meta", WdlTokenTypes.KW_PARAMETER_META)
        assertSingleToken("right", WdlTokenTypes.KW_RIGHT)
        assertSingleToken("requirements", WdlTokenTypes.KW_REQUIREMENTS)
        assertSingleToken("runtime", WdlTokenTypes.KW_RUNTIME)
        assertSingleToken("scatter", WdlTokenTypes.KW_SCATTER)
        assertSingleToken("struct", WdlTokenTypes.KW_STRUCT)
        assertSingleToken("task", WdlTokenTypes.KW_TASK)
        assertSingleToken("then", WdlTokenTypes.KW_THEN)
        assertSingleToken("version", WdlTokenTypes.KW_VERSION)
        assertSingleToken("workflow", WdlTokenTypes.KW_WORKFLOW)
        assertSingleToken("env", WdlTokenTypes.KW_ENV)
        assertSingleToken("validation", WdlTokenTypes.KW_VALIDATION)
    }

    @Test
    fun `all numeric literal forms are supported`() {
        assertSingleToken("0", WdlTokenTypes.NUMBER)
        assertSingleToken("1234", WdlTokenTypes.NUMBER)
        assertSingleToken("0xC4FEBABE", WdlTokenTypes.NUMBER)
        assertSingleToken("0xC4FEbabe", WdlTokenTypes.NUMBER)
        assertSingleToken("0X1f", WdlTokenTypes.NUMBER)
        assertSingleToken("0o777", WdlTokenTypes.NUMBER)
        assertSingleToken("0O17", WdlTokenTypes.NUMBER)
        assertSingleToken("0755", WdlTokenTypes.NUMBER)
        assertSingleToken("0b1010", WdlTokenTypes.NUMBER)
        assertSingleToken("0B1", WdlTokenTypes.NUMBER)
        assertSingleToken("1.0", WdlTokenTypes.FLOAT)
        assertSingleToken("1.", WdlTokenTypes.FLOAT)
        assertSingleToken(".1", WdlTokenTypes.FLOAT)
        assertSingleToken("1e10", WdlTokenTypes.FLOAT)
        assertSingleToken("1E10", WdlTokenTypes.FLOAT)
        assertSingleToken("1e+10", WdlTokenTypes.FLOAT)
        assertSingleToken("1e-10", WdlTokenTypes.FLOAT)
        assertSingleToken("1.25e-3", WdlTokenTypes.FLOAT)
        assertSingleToken(".5e2", WdlTokenTypes.FLOAT)
    }

    @Test
    fun `numeric literals stop at the first invalid digit`() {
        assertTokenTypes("0x1||true", WdlTokenTypes.NUMBER, WdlTokenTypes.DOUBLE_PIPE, WdlTokenTypes.BOOLEAN)
        assertTokenTypes("0b12", WdlTokenTypes.NUMBER, WdlTokenTypes.NUMBER)
        assertTokenTypes("a-1", WdlTokenTypes.IDENTIFIER, WdlTokenTypes.DASH, WdlTokenTypes.NUMBER)
    }

    @Test
    fun `unwrap and inequality operators`() {
        assertTokenTypes("x!", WdlTokenTypes.IDENTIFIER, WdlTokenTypes.LOGICAL_NOT)
        assertTokenTypes("x!=y", WdlTokenTypes.IDENTIFIER, WdlTokenTypes.NOT_EQUAL, WdlTokenTypes.IDENTIFIER)
        assertTokenTypes(
            "x! == y",
            WdlTokenTypes.IDENTIFIER,
            WdlTokenTypes.LOGICAL_NOT,
            WdlTokenTypes.DOUBLE_EQUAL,
            WdlTokenTypes.IDENTIFIER,
        )
    }

    @Test
    fun `placeholders balance braces`() {
        // @formatter:off
        assertTokenTypes(
            "command <<<~{write_json({\"x\": {\"y\": y}})}>>>",
            WdlTokenTypes.KW_COMMAND,
            WdlTokenTypes.HEREDOC_OPEN,
                WdlTokenTypes.PLACEHOLDER_OPEN,
                    WdlTokenTypes.IDENTIFIER,
                    WdlTokenTypes.L_PAREN,
                        WdlTokenTypes.L_BRACE,
                            WdlTokenTypes.QUOTE_DOUBLE,
                            WdlTokenTypes.STRING_CONTENT,
                            WdlTokenTypes.QUOTE_DOUBLE,
                            WdlTokenTypes.COLON,
                            WdlTokenTypes.L_BRACE,
                                WdlTokenTypes.QUOTE_DOUBLE,
                                WdlTokenTypes.STRING_CONTENT,
                                WdlTokenTypes.QUOTE_DOUBLE,
                                WdlTokenTypes.COLON,
                                WdlTokenTypes.IDENTIFIER,
                            WdlTokenTypes.R_BRACE,
                        WdlTokenTypes.R_BRACE,
                    WdlTokenTypes.R_PAREN,
                WdlTokenTypes.PLACEHOLDER_CLOSE,
            WdlTokenTypes.HEREDOC_CLOSE,
        )
        // @formatter:on
    }

    private fun assertSingleToken(
        text: String,
        expected: IElementType,
    ) {
        val lexer = WdlLexerAdapter()
        lexer.start(text, 0, text.length, 0)

        assertEquals(expected, lexer.tokenType, "token type for `$text`")
        assertEquals(text, lexer.tokenText, "token text for `$text`")

        lexer.advance()
        assertNull(lexer.tokenType, "`$text` should lex to a single token")
    }

    private fun assertTokenTypes(
        text: String,
        vararg expected: IElementType,
    ) {
        val lexer = WdlLexerAdapter()
        lexer.start(text, 0, text.length, 0)

        val actual = mutableListOf<IElementType>()
        while (lexer.tokenType != null) {
            if (lexer.tokenType != TokenType.WHITE_SPACE) {
                actual.add(lexer.tokenType!!)
            }

            lexer.advance()
        }

        assertEquals(expected.toList(), actual, "token types for `$text`")
    }
}
