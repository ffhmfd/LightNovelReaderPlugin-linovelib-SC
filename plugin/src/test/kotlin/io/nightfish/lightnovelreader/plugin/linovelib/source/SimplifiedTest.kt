package io.nightfish.lightnovelreader.plugin.linovelib.source

import org.junit.Assert.assertEquals
import org.junit.Test

class SimplifiedTest {
    private val parser = LinovelibHtmlParser(LinovelibChineseConverter::toSimplified)

    @Test fun phrasesOverrideSingleCharacters() {
        assertEquals("乾坤一目了然，干净🌙", LinovelibChineseConverter.toSimplified("乾坤一目瞭然，乾淨🌙"))
        assertEquals("", LinovelibChineseConverter.toSimplified(""))
    }

    @Test fun chapterKeepsImageAndSimplifiesText() {
        val chapter = parser.parseChapterContent("12", """
            <h1 id="atitle">學園</h1><div id="acontent"><p>龍飛過藍天。ABC 123</p>
            <p><img src="https://example.com/龍.jpg"></p></div>
        """)
        assertEquals("学园", chapter.title)
        assertEquals(listOf(ParsedContentBlock.Text("龙飞过蓝天。ABC 123"),
            ParsedContentBlock.Image("https://example.com/龍.jpg")), chapter.blocks)
    }

    @Test fun catalogKeepsChapterId() {
        val volume = parser.parseCatalog("9", """
            <div id="volumes"><div class="catalog-volume"><div class="chapter-bar"><h3>風</h3></div>
            <div class="jsChapter"><a href="/novel/9/123.html">雲</a></div></div></div>
        """).volumes.single()
        assertEquals(ParsedVolume("风", listOf(ParsedChapter("123", "云"))), volume)
    }

    @Test fun metadataAndTagLinks() {
        val info = parser.parseBookInformation("9", """
            <meta property="og:novel:book_name" content="飛龍"><meta property="og:description" content="學園">
            <meta property="og:novel:author" content="葉"><div class="tag-small-group">
            <span class="tag-small"><a href="/tag/8">戀愛</a></span></div>
        """)
        assertEquals(listOf("飞龙", "学园", "叶", "恋爱"), listOf(info.title, info.description, info.author, info.tags.single()))
        assertEquals("https://tw.linovelib.com/tag/8", parser.relatedTarget("恋爱"))
    }
}
