package androidx.media3.datasource;

import I0.a;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class HttpEngineDataSource$OpenException extends HttpDataSource$HttpDataSourceException {
    public final int httpEngineConnectionStatus;

    public HttpEngineDataSource$OpenException(IOException iOException, a aVar, int i3, int i10) {
        super(iOException, aVar, i3, 1);
        this.httpEngineConnectionStatus = i10;
    }

    public HttpEngineDataSource$OpenException(String str, a aVar, int i3, int i10) {
        super(str, aVar, i3, 1);
        this.httpEngineConnectionStatus = i10;
    }

    public HttpEngineDataSource$OpenException(a aVar, int i3, int i10) {
        super(aVar, i3, 1);
        this.httpEngineConnectionStatus = i10;
    }
}
