package androidx.media3.datasource;

import I0.a;
import com.google.common.base.y;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class HttpDataSource$HttpDataSourceException extends DataSourceException {
    public static final int TYPE_CLOSE = 3;
    public static final int TYPE_OPEN = 1;
    public static final int TYPE_READ = 2;
    public final a dataSpec;
    public final int type;

    @Deprecated
    public HttpDataSource$HttpDataSourceException(a aVar, int i3) {
        this(aVar, 2000, i3);
    }

    private static int assignErrorCode(int i3, int i10) {
        if (i3 == 2000 && i10 == 1) {
            return 2001;
        }
        return i3;
    }

    public static HttpDataSource$HttpDataSourceException createForIOException(final IOException iOException, final a aVar, int i3) {
        int i10;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i10 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i10 = 1004;
        } else {
            i10 = (message == null || !y.B(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i10 == 2007 ? new HttpDataSource$HttpDataSourceException(iOException, aVar) { // from class: androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException
        } : new HttpDataSource$HttpDataSourceException(iOException, aVar, i10, i3);
    }

    public HttpDataSource$HttpDataSourceException(a aVar, int i3, int i10) {
        super(assignErrorCode(i3, i10));
        this.dataSpec = aVar;
        this.type = i10;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(String str, a aVar, int i3) {
        this(str, aVar, 2000, i3);
    }

    public HttpDataSource$HttpDataSourceException(String str, a aVar, int i3, int i10) {
        super(str, assignErrorCode(i3, i10));
        this.dataSpec = aVar;
        this.type = i10;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(IOException iOException, a aVar, int i3) {
        this(iOException, aVar, 2000, i3);
    }

    public HttpDataSource$HttpDataSourceException(IOException iOException, a aVar, int i3, int i10) {
        super(iOException, assignErrorCode(i3, i10));
        this.dataSpec = aVar;
        this.type = i10;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(String str, IOException iOException, a aVar, int i3) {
        this(str, iOException, aVar, 2000, i3);
    }

    public HttpDataSource$HttpDataSourceException(String str, IOException iOException, a aVar, int i3, int i10) {
        super(str, iOException, assignErrorCode(i3, i10));
        this.dataSpec = aVar;
        this.type = i10;
    }
}
