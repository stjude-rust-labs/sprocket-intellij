package org.stjude.sprocket.lang

import com.intellij.psi.tree.IElementType
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.stjude.sprocket.lang.psi.WdlTokenTypes

class WdlTokenSetsTest {
    @Test
    fun `every keyword token is highlighted as a keyword`() {
        val missing =
            WdlTokenTypes::class.java.fields
                .filter { it.name.startsWith("KW_") }
                .map { it.get(null) as IElementType }
                .filterNot { WdlTokenSets.KEYWORDS.contains(it) }

        assertEquals(emptyList<IElementType>(), missing, "keyword tokens missing from `WdlTokenSets.KEYWORDS`")
    }
}
