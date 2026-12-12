package io.github.bi0shacker001.aria2engine

import dev.droidtop.shared.downloads.DownloadFile
import dev.droidtop.shared.downloads.DownloadStatus
import org.json.JSONObject

/**
 * Parses the engine's typed status; [realPath] turns the engine's virtual paths into the host's. This is Android's
 * part of DownloadStatus (it uses org.json); the type itself is in mytop-downloads.
 */
fun parseDownloadStatus(gid: String, json: String, realPath: (String) -> String): DownloadStatus {
    val o = JSONObject(json)
    val followed = o.optJSONArray("followedBy")
    val filesJson = o.optJSONArray("files")
    return DownloadStatus(
        gid = gid,
        state = o.optString("status"),
        totalLength = o.optLong("totalLength"),
        completedLength = o.optLong("completedLength"),
        uploadLength = o.optLong("uploadLength"),
        downloadSpeed = o.optInt("downloadSpeed"),
        uploadSpeed = o.optInt("uploadSpeed"),
        errorCode = o.optInt("errorCode"),
        followedBy = List(followed?.length() ?: 0) { followed!!.getString(it) },
        files = List(filesJson?.length() ?: 0) {
            val f = filesJson!!.getJSONObject(it)
            val uris = f.optJSONArray("uris")
            DownloadFile(
                realPath(f.optString("path")), f.optLong("length"), f.optLong("completedLength"), f.optBoolean("selected"),
                List(uris?.length() ?: 0) { i -> uris!!.getString(i) },
            )
        },
        torrentName = o.optString("torrentName"),
        announceList = o.optJSONArray("announceList").let { a -> List(a?.length() ?: 0) { a!!.getString(it) } },
    )
}
