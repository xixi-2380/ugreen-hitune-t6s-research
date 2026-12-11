package okhttp3;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0015¨\u0006\u001b"}, d2 = {"Lokhttp3/ConnectionListener;", "", "<init>", "()V", "Lokhttp3/Route;", "route", "Lokhttp3/Call;", "call", "Lkotlin/m;", "connectStart", "(Lokhttp3/Route;Lokhttp3/Call;)V", "Ljava/io/IOException;", "Lokio/IOException;", "failure", "connectFailed", "(Lokhttp3/Route;Lokhttp3/Call;Ljava/io/IOException;)V", "Lokhttp3/Connection;", "connection", "connectEnd", "(Lokhttp3/Connection;Lokhttp3/Route;Lokhttp3/Call;)V", "connectionClosed", "(Lokhttp3/Connection;)V", "connectionAcquired", "(Lokhttp3/Connection;Lokhttp3/Call;)V", "connectionReleased", "noNewExchanges", "Companion", "okhttp"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class ConnectionListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ConnectionListener NONE = new ConnectionListener() { // from class: okhttp3.ConnectionListener$Companion$NONE$1
    };

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lokhttp3/ConnectionListener$Companion;", "", "()V", "NONE", "Lokhttp3/ConnectionListener;", "getNONE", "()Lokhttp3/ConnectionListener;", "okhttp"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ConnectionListener getNONE() {
            return ConnectionListener.NONE;
        }

        private Companion() {
        }
    }

    public void connectEnd(Connection connection, Route route, Call call) {
        h.g(connection, "connection");
        h.g(route, "route");
        h.g(call, "call");
    }

    public void connectFailed(Route route, Call call, IOException failure) {
        h.g(route, "route");
        h.g(call, "call");
        h.g(failure, "failure");
    }

    public void connectStart(Route route, Call call) {
        h.g(route, "route");
        h.g(call, "call");
    }

    public void connectionAcquired(Connection connection, Call call) {
        h.g(connection, "connection");
        h.g(call, "call");
    }

    public void connectionClosed(Connection connection) {
        h.g(connection, "connection");
    }

    public void connectionReleased(Connection connection, Call call) {
        h.g(connection, "connection");
        h.g(call, "call");
    }

    public void noNewExchanges(Connection connection) {
        h.g(connection, "connection");
    }
}
