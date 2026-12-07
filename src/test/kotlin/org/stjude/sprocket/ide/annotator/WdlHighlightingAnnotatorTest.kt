package org.stjude.sprocket.ide.annotator

import com.intellij.lang.annotation.AnnotationBuilder
import com.intellij.lang.annotation.AnnotationHolder
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.psi.PsiErrorElement
import com.intellij.psi.SyntaxTraverser
import com.intellij.psi.impl.source.tree.LeafPsiElement
import com.intellij.testFramework.ParsingTestCase
import io.mockk.every
import io.mockk.mockk
import io.mockk.slot
import org.stjude.sprocket.ide.highlight.WdlSyntaxHighlighter
import org.stjude.sprocket.lang.WdlParserDefinition

class WdlHighlightingAnnotatorTest : ParsingTestCase("", "wdl", WdlParserDefinition()) {
    override fun getTestDataPath() = System.getProperty("user.dir") + "/src/test/assets"

    fun testKeywordsUsedAsKeysAreNotColoredAsKeywords() {
        val colors =
            annotate(
                """
                version 1.4

                task t {
                    meta {
                        import: "x"
                    }

                    command <<< >>>

                    runtime {
                        env: 1
                    }

                    output {
                        Int a = o.from
                    }
                }
                """.trimIndent(),
            )

        assertEquals(WdlSyntaxHighlighter.META_ENTRY, colors["import"])
        assertEquals(WdlSyntaxHighlighter.IDENTIFIER, colors["env"])
        assertEquals(WdlSyntaxHighlighter.IDENTIFIER, colors["from"])
        assertEquals(WdlSyntaxHighlighter.TASK, colors["t"])
        assertEquals(WdlSyntaxHighlighter.DECLARATION, colors["a"])

        // Keywords used as keywords keep the lexer's keyword color.
        for (keyword in listOf("version", "task", "meta", "command", "runtime", "output")) {
            assertNull("`$keyword` should not be annotated", colors[keyword])
        }
    }

    /** Runs the annotator over every leaf and returns the color assigned to each leaf's text. */
    private fun annotate(text: String): Map<String, TextAttributesKey> {
        val file = createPsiFile("test", text)
        assertFalse(SyntaxTraverser.psiTraverser(file).any { it is PsiErrorElement })

        val colors = mutableMapOf<String, TextAttributesKey>()
        val annotator = WdlHighlightingAnnotator()
        for (leaf in SyntaxTraverser.psiTraverser(file).filter(LeafPsiElement::class.java)) {
            val key = slot<TextAttributesKey>()
            val builder = mockk<AnnotationBuilder>()
            every { builder.textAttributes(capture(key)) } returns builder
            every { builder.create() } answers { colors[leaf.text] = key.captured }

            val holder = mockk<AnnotationHolder>()
            every { holder.isBatchMode } returns false
            every { holder.newSilentAnnotation(any()) } returns builder

            annotator.annotate(leaf, holder)
        }

        return colors
    }
}
