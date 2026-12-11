package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.AbstractC1141j;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class SampleQueueMappingException extends IOException {
    public SampleQueueMappingException(String str) {
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(60, str));
        sb2.append("Unable to bind a sample queue to TrackGroup with mime type ");
        sb2.append(str);
        sb2.append(".");
        super(sb2.toString());
    }
}
