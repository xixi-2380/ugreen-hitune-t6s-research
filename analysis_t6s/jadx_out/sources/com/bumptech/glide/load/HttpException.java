package com.bumptech.glide.load;

import D0.c;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class HttpException extends IOException {
    public static final int UNKNOWN = -1;
    private static final long serialVersionUID = 1;
    private final int statusCode;

    public HttpException(int i3) {
        this("Http request failed", i3);
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    @Deprecated
    public HttpException(String str) {
        this(str, -1);
    }

    public HttpException(String str, int i3) {
        this(str, i3, null);
    }

    public HttpException(String str, int i3, Throwable th) {
        super(c.j(i3, str, ", status code: "), th);
        this.statusCode = i3;
    }
}
