package androidx.media3.exoplayer;

import J.c;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import androidx.media3.common.PlaybackException;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class ExoPlaybackException extends PlaybackException {
    public static final int TYPE_REMOTE = 3;
    public static final int TYPE_RENDERER = 1;
    public static final int TYPE_SOURCE = 0;
    public static final int TYPE_UNEXPECTED = 2;
    final boolean isRecoverable;
    public final M0.a mediaPeriodId;
    public final androidx.media3.common.a rendererFormat;
    public final int rendererFormatSupport;
    public final int rendererIndex;
    public final String rendererName;
    public final int type;

    private ExoPlaybackException(int i3, Throwable th, int i10) {
        this(i3, th, null, i10, null, -1, null, 4, null, false);
    }

    public static ExoPlaybackException createForRemote(String str) {
        return new ExoPlaybackException(3, null, str, 1001, null, -1, null, 4, null, false);
    }

    @Deprecated
    public static ExoPlaybackException createForRenderer(Throwable th, String str, int i3, androidx.media3.common.a aVar, int i10, boolean z10, int i11) {
        return createForRenderer(th, str, i3, aVar, i10, null, z10, i11);
    }

    public static ExoPlaybackException createForSource(IOException iOException, int i3) {
        return new ExoPlaybackException(0, iOException, i3);
    }

    @Deprecated
    public static ExoPlaybackException createForUnexpected(RuntimeException runtimeException) {
        return createForUnexpected(runtimeException, 1000);
    }

    private static String deriveMessage(int i3, String str, String str2, int i10, androidx.media3.common.a aVar, int i11) {
        String string;
        String str3;
        if (i3 == 0) {
            string = "Source error";
        } else if (i3 != 1) {
            string = i3 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(" error, index=");
            sb2.append(i10);
            sb2.append(", format=");
            sb2.append(aVar);
            sb2.append(", format_supported=");
            int i12 = H0.a.f2355a;
            if (i11 == 0) {
                str3 = "NO";
            } else if (i11 == 1) {
                str3 = "NO_UNSUPPORTED_TYPE";
            } else if (i11 == 2) {
                str3 = "NO_UNSUPPORTED_DRM";
            } else if (i11 == 3) {
                str3 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i11 != 4) {
                    throw new IllegalStateException();
                }
                str3 = "YES";
            }
            sb2.append(str3);
            string = sb2.toString();
        }
        return !TextUtils.isEmpty(str) ? o.o(string, ": ", str) : string;
    }

    public ExoPlaybackException copyWithMediaPeriodId(M0.a aVar) {
        String message = getMessage();
        int i3 = H0.a.f2355a;
        return new ExoPlaybackException(message, getCause(), this.errorCode, this.type, this.rendererName, this.rendererIndex, this.rendererFormat, this.rendererFormatSupport, aVar, this.timestampMs, this.isRecoverable);
    }

    @Override // androidx.media3.common.PlaybackException
    public boolean errorInfoEquals(PlaybackException playbackException) {
        if (!super.errorInfoEquals(playbackException)) {
            return false;
        }
        int i3 = H0.a.f2355a;
        ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
        return this.type == exoPlaybackException.type && Objects.equals(this.rendererName, exoPlaybackException.rendererName) && this.rendererIndex == exoPlaybackException.rendererIndex && Objects.equals(this.rendererFormat, exoPlaybackException.rendererFormat) && this.rendererFormatSupport == exoPlaybackException.rendererFormatSupport && Objects.equals(this.mediaPeriodId, exoPlaybackException.mediaPeriodId) && this.isRecoverable == exoPlaybackException.isRecoverable;
    }

    public Exception getRendererException() {
        c.k(this.type == 1);
        Throwable cause = getCause();
        cause.getClass();
        return (Exception) cause;
    }

    public IOException getSourceException() {
        c.k(this.type == 0);
        Throwable cause = getCause();
        cause.getClass();
        return (IOException) cause;
    }

    public RuntimeException getUnexpectedException() {
        c.k(this.type == 2);
        Throwable cause = getCause();
        cause.getClass();
        return (RuntimeException) cause;
    }

    private ExoPlaybackException(int i3, Throwable th, String str, int i10, String str2, int i11, androidx.media3.common.a aVar, int i12, M0.a aVar2, boolean z10) {
        this(deriveMessage(i3, str, str2, i11, aVar, i12), th, i10, i3, str2, i11, aVar, i12, aVar2, SystemClock.elapsedRealtime(), z10);
    }

    public static ExoPlaybackException createForRenderer(Throwable th, String str, int i3, androidx.media3.common.a aVar, int i10, M0.a aVar2, boolean z10, int i11) {
        return new ExoPlaybackException(1, th, null, i11, str, i3, aVar, 4, aVar2, z10);
    }

    public static ExoPlaybackException createForUnexpected(RuntimeException runtimeException, int i3) {
        return new ExoPlaybackException(2, runtimeException, i3);
    }

    private ExoPlaybackException(String str, Throwable th, int i3, int i10, String str2, int i11, androidx.media3.common.a aVar, int i12, M0.a aVar2, long j, boolean z10) {
        super(str, th, i3, Bundle.EMPTY, j);
        c.j(!z10 || i10 == 1);
        c.j(th != null || i10 == 3);
        this.type = i10;
        this.rendererName = str2;
        this.rendererIndex = i11;
        this.rendererFormat = aVar;
        this.rendererFormatSupport = i12;
        this.mediaPeriodId = aVar2;
        this.isRecoverable = z10;
    }
}
