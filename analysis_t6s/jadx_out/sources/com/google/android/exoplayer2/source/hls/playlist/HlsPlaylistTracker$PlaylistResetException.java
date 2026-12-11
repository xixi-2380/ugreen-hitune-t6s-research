package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class HlsPlaylistTracker$PlaylistResetException extends IOException {
    public final Uri url;

    public HlsPlaylistTracker$PlaylistResetException(Uri uri) {
        this.url = uri;
    }
}
