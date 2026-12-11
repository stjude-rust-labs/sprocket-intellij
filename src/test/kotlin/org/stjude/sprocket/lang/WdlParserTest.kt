package org.stjude.sprocket.lang

import com.intellij.psi.PsiErrorElement
import com.intellij.psi.SyntaxTraverser
import com.intellij.testFramework.ParsingTestCase
import org.stjude.sprocket.lang.psi.WdlOutputSection

class WdlParserTest : ParsingTestCase("parser", "wdl", WdlParserDefinition()) {
    override fun getTestDataPath() = System.getProperty("user.dir") + "/src/test/assets"

    fun testStruct() = doTest(true, true)

    fun testPrecedence() = doTest(true, true)

    fun testValidation() = doTest(true, true)

    fun testUnwrap() = doTest(true, true)

    fun testImport() = doTest(true, true)

    fun testKeywordKeys() = doTest(true, true)

    fun testVersionedKeywordNames() = doTest(true, true)

    fun testWildcardAndMemberImportsRejectTrailingAs() {
        val cases =
            listOf(
                """
                version 1.4
                import * from "csvkit.wdl" as csv
                """.trimIndent(),
                """
                version 1.4
                import * from openwdl/csvkit as csv
                """.trimIndent(),
                """
                version 1.4
                import { CsvSort } from "csvkit.wdl" as csv
                """.trimIndent(),
                """
                version 1.4
                import { CsvSort } from openwdl/csvkit as csv
                """.trimIndent(),
            )

        for (source in cases) {
            val file = createPsiFile("invalid_import", source)
            assertTrue(
                "Expected parse error for:\n$source",
                SyntaxTraverser.psiTraverser(file).any { it is PsiErrorElement },
            )
        }
    }

    fun testIncompleteMemberAccessDoesNotSwallowFollowingSection() {
        val file =
            createPsiFile(
                "incomplete_member",
                """
                version 1.4

                task t {
                    Int y = x.
                    output {
                        Int z = 1
                    }
                }
                """.trimIndent(),
            )

        val outputSection =
            SyntaxTraverser.psiTraverser(file).filter(WdlOutputSection::class.java).first()
        assertNotNull("Expected `output` section to remain intact", outputSection)
        assertFalse(
            "Expected `output` section to parse without errors",
            SyntaxTraverser.psiTraverser(outputSection).any { it is PsiErrorElement },
        )
    }
}
