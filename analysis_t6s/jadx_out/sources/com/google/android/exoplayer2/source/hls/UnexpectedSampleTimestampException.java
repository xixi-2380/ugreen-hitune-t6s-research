package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.AbstractC1137f;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class UnexpectedSampleTimestampException extends IOException {
    public final long lastAcceptedSampleTimeUs;
    public final p171n4.a mediaChunk;
    public final long rejectedSampleTimeUs;

    public UnexpectedSampleTimestampException(p171n4.a aVar, long j, long j2) {
        AbstractC1137f.c(j2);
        throw null;
    }
}
