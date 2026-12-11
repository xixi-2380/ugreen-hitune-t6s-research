package com.http.helper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class HttpFailCode extends Throwable {
    int code;

    public HttpFailCode(int i3) {
        this.code = i3;
    }

    public int getCode() {
        return this.code;
    }
}
