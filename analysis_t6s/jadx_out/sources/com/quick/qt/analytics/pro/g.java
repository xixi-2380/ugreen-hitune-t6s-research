package com.quick.qt.analytics.pro;

import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public enum g {
    OK(200),
    BAD_REQUEST(400),
    UNAUTHORIZED(401),
    FORBIDDEN(HttpStatusCodesKt.HTTP_FORBIDDEN),
    NOT_FOUND(404),
    INTERNAL_SERVER_ERROR(500),
    SERVICE_UNAVAILABLE(503),
    GATEWAY_TIMEOUT(504),
    BAD_GATEWAY(502);

    private int j;

    g(int i3) {
        this.j = i3;
    }

    public int a() {
        return this.j;
    }
}
