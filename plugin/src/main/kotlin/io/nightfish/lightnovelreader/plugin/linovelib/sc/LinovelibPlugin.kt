package io.nightfish.lightnovelreader.plugin.linovelib.sc

import android.util.Log
import io.nightfish.lightnovelreader.plugin.linovelib.BuildConfig
import io.nightfish.lightnovelreader.api.plugin.LightNovelReaderPlugin
import io.nightfish.lightnovelreader.api.plugin.Plugin

@Suppress("unused")
@Plugin(
    version = BuildConfig.VERSION_CODE,
    name = "Linovelib TW 简体版",
    versionName = BuildConfig.VERSION_NAME,
    author = "LightNovelReader contributor",
    description = "基于 j955229 的 Linovelib TW 1.1.3，使用 OpenCC 字典离线转简体",
    updateUrl = "",
    apiVersion = 2
)
class LinovelibPlugin : LightNovelReaderPlugin {
    override fun onLoad() {
        Log.i("LinovelibPlugin", "Linovelib TW SC plugin loaded")
    }
}
