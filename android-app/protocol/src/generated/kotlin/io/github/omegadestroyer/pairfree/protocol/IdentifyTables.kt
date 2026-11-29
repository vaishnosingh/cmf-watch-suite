// Generated from data/identify.json by the generateIdentifyTables task. Do not edit.
package io.github.omegadestroyer.pairfree.protocol

/** The words that name each brand, and the names of devices that are not ours (data/identify.json). */
internal object IdentifyTables {
    val BRAND_WORDS: Map<String, List<String>> = mapOf(
        "SOUNDPEATS" to listOf("SOUNDPEATS", "TRUEFREE"),
        "SOUNDCORE" to listOf("soundcore"),
        "SAMSUNG" to listOf("Galaxy", "Samsung"),
        "SONY" to listOf("Sony"),
        "BOSE" to listOf("Bose"),
        "JBL" to listOf("JBL"),
        "APPLE" to listOf("AirPods"),
        "NOTHING" to listOf("Nothing", "CMF"),
        "PIXEL" to listOf("Pixel"),
        "QCY" to listOf("QCY"),
        "ONEMORE" to listOf("1MORE"),
        "EARFUN" to listOf("EarFun", "ATVEL"),
        "CAMBRIDGE" to listOf(),
        "ONEPLUS" to listOf("OnePlus", "OPPO"),
        "SENNHEISER" to listOf("Sennheiser"),
        "JABRA" to listOf("Jabra"),
        "SKULLCANDY" to listOf("Skullcandy"),
        "HUAWEI" to listOf("FreeBuds", "FreeClip", "FreeLace", "FreeArc", "FlyPods"),
    )
    val NOT_OURS: List<String> = listOf("Pixel Watch", "OnePlus Watch", "OnePlus Nord Watch", "OPPO Watch", "Redmi Buds", "Galaxy Watch", "SOUNDPEATS Watch", "Nothing Phone", "CMF Watch")
}
