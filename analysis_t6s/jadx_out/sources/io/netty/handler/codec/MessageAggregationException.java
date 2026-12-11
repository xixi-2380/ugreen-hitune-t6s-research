package io.netty.handler.codec;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class MessageAggregationException extends IllegalStateException {
    private static final long serialVersionUID = -1995826182950310255L;

    public MessageAggregationException() {
    }

    public MessageAggregationException(String str) {
        super(str);
    }

    public MessageAggregationException(String str, Throwable th) {
        super(str, th);
    }

    public MessageAggregationException(Throwable th) {
        super(th);
    }
}
