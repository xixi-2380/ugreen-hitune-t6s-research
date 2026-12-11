package com.google.android.exoplayer2.upstream;

import B4.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpDataSource$InvalidContentTypeException extends HttpDataSource$HttpDataSourceException {
    public final String contentType;

    /* JADX WARN: Illegal instructions before constructor call */
    public HttpDataSource$InvalidContentTypeException(String str, m mVar) {
        String strValueOf = String.valueOf(str);
        super(strValueOf.length() != 0 ? "Invalid content type: ".concat(strValueOf) : new String("Invalid content type: "), mVar, 2003, 1);
        this.contentType = str;
    }
}
