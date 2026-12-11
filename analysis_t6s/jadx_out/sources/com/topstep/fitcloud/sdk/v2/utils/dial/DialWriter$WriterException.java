package com.topstep.fitcloud.sdk.v2.utils.dial;

import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class DialWriter$WriterException extends Exception {
    public static final int ERROR_BACKGROUND_ACCESS = 2;
    public static final int ERROR_BACKGROUND_SIZE = 3;
    public static final int ERROR_FILE_ACCESS = 0;
    public static final int ERROR_FILE_SIZE = 1;
    public static final int ERROR_PREVIEW_ACCESS = 4;
    public static final int ERROR_PREVIEW_SIZE = 5;
    public static final int ERROR_UNKNOWN = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26947a;

    public DialWriter$WriterException(int i3) {
        super(B.b(i3, "Error code:"));
        this.f26947a = i3;
    }

    public int getErrorCode() {
        return this.f26947a;
    }

    public DialWriter$WriterException(int i3, Throwable th) {
        super(B.b(i3, "Error code:"), th);
        this.f26947a = i3;
    }
}
