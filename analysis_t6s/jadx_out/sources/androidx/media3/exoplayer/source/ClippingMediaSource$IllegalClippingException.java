package androidx.media3.exoplayer.source;

import J.c;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class ClippingMediaSource$IllegalClippingException extends IOException {
    public static final int REASON_INVALID_PERIOD_COUNT = 0;
    public static final int REASON_NOT_SEEKABLE_TO_START = 1;
    public static final int REASON_START_EXCEEDS_END = 2;
    public final int reason;

    public ClippingMediaSource$IllegalClippingException(int i3) {
        this(i3, -9223372036854775807L, -9223372036854775807L);
    }

    private static String getReasonDescription(int i3, long j, long j2) {
        if (i3 == 0) {
            return "invalid period count";
        }
        if (i3 == 1) {
            return "not seekable to start";
        }
        if (i3 != 2) {
            return "unknown";
        }
        c.k((j == -9223372036854775807L || j2 == -9223372036854775807L) ? false : true);
        return "start exceeds end. Start time: " + j + ", End time: " + j2;
    }

    public ClippingMediaSource$IllegalClippingException(int i3, long j, long j2) {
        super("Illegal clipping: " + getReasonDescription(i3, j, j2));
        this.reason = i3;
    }
}
