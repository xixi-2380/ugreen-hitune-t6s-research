package com.google.android.exoplayer2;

import C4.AbstractC0166a;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bumptech.glide.load.resource.bitmap.C1041c;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class ExoPlaybackException extends PlaybackException {
    public static final InterfaceC1136e CREATOR = new C1041c(8);
    private static final int FIELD_IS_RECOVERABLE = 1006;
    private static final int FIELD_RENDERER_FORMAT = 1004;
    private static final int FIELD_RENDERER_FORMAT_SUPPORT = 1005;
    private static final int FIELD_RENDERER_INDEX = 1003;
    private static final int FIELD_RENDERER_NAME = 1002;
    private static final int FIELD_TYPE = 1001;
    public static final int TYPE_REMOTE = 3;
    public static final int TYPE_RENDERER = 1;
    public static final int TYPE_SOURCE = 0;
    public static final int TYPE_UNEXPECTED = 2;
    final boolean isRecoverable;
    public final p146l4.p mediaPeriodId;
    public final C1155y rendererFormat;
    public final int rendererFormatSupport;
    public final int rendererIndex;
    public final String rendererName;
    public final int type;

    private ExoPlaybackException(int i3, Throwable th, int i10) {
        this(i3, th, null, i10, null, -1, null, 4, false);
    }

    public static ExoPlaybackException createForRemote(String str) {
        return new ExoPlaybackException(3, null, str, 1001, null, -1, null, 4, false);
    }

    public static ExoPlaybackException createForRenderer(Throwable th, String str, int i3, C1155y c1155y, int i10, boolean z10, int i11) {
        if (c1155y == null) {
            i10 = 4;
        }
        return new ExoPlaybackException(1, th, null, i11, str, i3, c1155y, i10, z10);
    }

    public static ExoPlaybackException createForSource(IOException iOException, int i3) {
        return new ExoPlaybackException(0, iOException, i3);
    }

    @Deprecated
    public static ExoPlaybackException createForUnexpected(RuntimeException runtimeException) {
        return createForUnexpected(runtimeException, 1000);
    }

    private static String deriveMessage(int i3, String str, String str2, int i10, C1155y c1155y, int i11) {
        String strU;
        String str3;
        if (i3 == 0) {
            strU = "Source error";
        } else if (i3 != 1) {
            strU = i3 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            String strValueOf = String.valueOf(c1155y);
            UUID uuid = AbstractC1137f.f20783a;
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
            StringBuilder sb2 = new StringBuilder(str3.length() + strValueOf.length() + AbstractC1141j.b(53, str2));
            sb2.append(str2);
            sb2.append(" error, index=");
            sb2.append(i10);
            sb2.append(", format=");
            strU = androidx.compose.foundation.text.o.u(sb2, strValueOf, ", format_supported=", str3);
        }
        if (TextUtils.isEmpty(str)) {
            return strU;
        }
        String strValueOf2 = String.valueOf(strU);
        StringBuilder sb3 = new StringBuilder(AbstractC1141j.b(strValueOf2.length() + 2, str));
        sb3.append(strValueOf2);
        sb3.append(": ");
        sb3.append(str);
        return sb3.toString();
    }

    public ExoPlaybackException copyWithMediaPeriodId(p146l4.p pVar) {
        String message = getMessage();
        int i3 = C4.G.f575a;
        return new ExoPlaybackException(message, getCause(), this.errorCode, this.type, this.rendererName, this.rendererIndex, this.rendererFormat, this.rendererFormatSupport, pVar, this.timestampMs, this.isRecoverable);
    }

    @Override // com.google.android.exoplayer2.PlaybackException
    public boolean errorInfoEquals(PlaybackException playbackException) {
        if (!super.errorInfoEquals(playbackException)) {
            return false;
        }
        int i3 = C4.G.f575a;
        ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
        return this.type == exoPlaybackException.type && C4.G.a(this.rendererName, exoPlaybackException.rendererName) && this.rendererIndex == exoPlaybackException.rendererIndex && C4.G.a(this.rendererFormat, exoPlaybackException.rendererFormat) && this.rendererFormatSupport == exoPlaybackException.rendererFormatSupport && C4.G.a(this.mediaPeriodId, exoPlaybackException.mediaPeriodId) && this.isRecoverable == exoPlaybackException.isRecoverable;
    }

    public Exception getRendererException() {
        AbstractC0166a.i(this.type == 1);
        Throwable cause = getCause();
        cause.getClass();
        return (Exception) cause;
    }

    public IOException getSourceException() {
        AbstractC0166a.i(this.type == 0);
        Throwable cause = getCause();
        cause.getClass();
        return (IOException) cause;
    }

    public RuntimeException getUnexpectedException() {
        AbstractC0166a.i(this.type == 2);
        Throwable cause = getCause();
        cause.getClass();
        return (RuntimeException) cause;
    }

    @Override // com.google.android.exoplayer2.PlaybackException
    public Bundle toBundle() {
        Bundle bundle = super.toBundle();
        bundle.putInt(PlaybackException.keyForField(1001), this.type);
        bundle.putString(PlaybackException.keyForField(1002), this.rendererName);
        bundle.putInt(PlaybackException.keyForField(1003), this.rendererIndex);
        bundle.putParcelable(PlaybackException.keyForField(1004), this.rendererFormat);
        bundle.putInt(PlaybackException.keyForField(1005), this.rendererFormatSupport);
        bundle.putBoolean(PlaybackException.keyForField(FIELD_IS_RECOVERABLE), this.isRecoverable);
        return bundle;
    }

    private ExoPlaybackException(int i3, Throwable th, String str, int i10, String str2, int i11, C1155y c1155y, int i12, boolean z10) {
        this(deriveMessage(i3, str, str2, i11, c1155y, i12), th, i10, i3, str2, i11, c1155y, i12, null, SystemClock.elapsedRealtime(), z10);
    }

    public static ExoPlaybackException createForUnexpected(RuntimeException runtimeException, int i3) {
        return new ExoPlaybackException(2, runtimeException, i3);
    }

    private ExoPlaybackException(Bundle bundle) {
        super(bundle);
        this.type = bundle.getInt(PlaybackException.keyForField(1001), 2);
        this.rendererName = bundle.getString(PlaybackException.keyForField(1002));
        this.rendererIndex = bundle.getInt(PlaybackException.keyForField(1003), -1);
        this.rendererFormat = (C1155y) bundle.getParcelable(PlaybackException.keyForField(1004));
        this.rendererFormatSupport = bundle.getInt(PlaybackException.keyForField(1005), 4);
        this.isRecoverable = bundle.getBoolean(PlaybackException.keyForField(FIELD_IS_RECOVERABLE), false);
        this.mediaPeriodId = null;
    }

    private ExoPlaybackException(String str, Throwable th, int i3, int i10, String str2, int i11, C1155y c1155y, int i12, p146l4.p pVar, long j, boolean z10) {
        super(str, th, i3, j);
        AbstractC0166a.e(!z10 || i10 == 1);
        AbstractC0166a.e(th != null || i10 == 3);
        this.type = i10;
        this.rendererName = str2;
        this.rendererIndex = i11;
        this.rendererFormat = c1155y;
        this.rendererFormatSupport = i12;
        this.mediaPeriodId = pVar;
        this.isRecoverable = z10;
    }
}
