package com.google.android.exoplayer2.source;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class ClippingMediaSource$IllegalClippingException extends IOException {
    public static final int REASON_INVALID_PERIOD_COUNT = 0;
    public static final int REASON_NOT_SEEKABLE_TO_START = 1;
    public static final int REASON_START_EXCEEDS_END = 2;
    public final int reason;

    /* JADX WARN: Illegal instructions before constructor call */
    public ClippingMediaSource$IllegalClippingException(int i3) {
        String strValueOf = String.valueOf(getReasonDescription(i3));
        super(strValueOf.length() != 0 ? "Illegal clipping: ".concat(strValueOf) : new String("Illegal clipping: "));
        this.reason = i3;
    }

    private static String getReasonDescription(int i3) {
        if (i3 == 0) {
            return "invalid period count";
        }
        if (i3 != 1) {
            return i3 != 2 ? "unknown" : "start exceeds end";
        }
        return "not seekable to start";
    }
}
