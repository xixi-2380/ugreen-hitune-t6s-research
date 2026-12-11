package androidx.media3.datasource;

import I0.a;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class HttpDataSource$InvalidResponseCodeException extends HttpDataSource$HttpDataSourceException {
    public final Map<String, List<String>> headerFields;
    public final byte[] responseBody;
    public final int responseCode;
    public final String responseMessage;

    public HttpDataSource$InvalidResponseCodeException(int i3, String str, IOException iOException, Map<String, List<String>> map, a aVar, byte[] bArr) {
        super(B.b(i3, "Response code: "), iOException, aVar, 2004, 1);
        this.responseCode = i3;
        this.responseMessage = str;
        this.headerFields = map;
        this.responseBody = bArr;
    }
}
