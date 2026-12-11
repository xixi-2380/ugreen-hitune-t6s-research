package androidx.media3.datasource;

import D0.c;
import I0.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class HttpDataSource$InvalidContentTypeException extends HttpDataSource$HttpDataSourceException {
    public final String contentType;

    public HttpDataSource$InvalidContentTypeException(String str, a aVar) {
        super(c.k("Invalid content type: ", str), aVar, 2003, 1);
        this.contentType = str;
    }
}
