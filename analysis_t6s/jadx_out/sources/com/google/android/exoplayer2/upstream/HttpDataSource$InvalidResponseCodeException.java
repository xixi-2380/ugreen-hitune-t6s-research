package com.google.android.exoplayer2.upstream;

import B4.m;
import C4.G;
import D0.c;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpDataSource$InvalidResponseCodeException extends HttpDataSource$HttpDataSourceException {
    public final Map<String, List<String>> headerFields;
    public final byte[] responseBody;
    public final int responseCode;
    public final String responseMessage;

    @Deprecated
    public HttpDataSource$InvalidResponseCodeException(int i3, Map<String, List<String>> map, m mVar) {
        this(i3, null, null, map, mVar, G.f579f);
    }

    @Deprecated
    public HttpDataSource$InvalidResponseCodeException(int i3, String str, Map<String, List<String>> map, m mVar) {
        this(i3, str, null, map, mVar, G.f579f);
    }

    public HttpDataSource$InvalidResponseCodeException(int i3, String str, IOException iOException, Map<String, List<String>> map, m mVar, byte[] bArr) {
        super(c.i(26, i3, "Response code: "), iOException, mVar, 2004, 1);
        this.responseCode = i3;
        this.responseMessage = str;
        this.headerFields = map;
        this.responseBody = bArr;
    }
}
