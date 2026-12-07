package org.stjude.sprocket.lang

import com.intellij.testFramework.ParsingTestCase

class WdlParserTest : ParsingTestCase("parser", "wdl", WdlParserDefinition()) {
    override fun getTestDataPath() = System.getProperty("user.dir") + "/src/test/assets"

    fun testStruct() = doTest(true, true)

    fun testPrecedence() = doTest(true, true)

    fun testValidation() = doTest(true, true)

    fun testUnwrap() = doTest(true, true)

    fun testImport() = doTest(true, true)

    fun testKeywordKeys() = doTest(true, true)

    fun testVersionedKeywordNames() = doTest(true, true)
}
