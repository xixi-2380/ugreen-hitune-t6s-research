package androidx.webkit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PrefetchNetworkException extends PrefetchException {
    public static final int NO_HTTP_RESPONSE_STATUS_CODE = 0;
    public final int httpResponseStatusCode;

    public PrefetchNetworkException(String str) {
        this(str, 0);
    }

    public PrefetchNetworkException(String str, int i3) {
        super(str);
        this.httpResponseStatusCode = i3;
    }

    public PrefetchNetworkException(int i3) {
        this.httpResponseStatusCode = i3;
    }

    public PrefetchNetworkException() {
        this(0);
    }
}
