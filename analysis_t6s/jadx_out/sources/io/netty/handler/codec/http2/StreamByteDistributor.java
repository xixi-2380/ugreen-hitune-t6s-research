package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface StreamByteDistributor {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface StreamState {
        boolean hasFrame();

        long pendingBytes();

        Http2Stream stream();

        int windowSize();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface Writer {
        void write(Http2Stream http2Stream, int i3);
    }

    boolean distribute(int i3, Writer writer) throws Http2Exception;

    void updateDependencyTree(int i3, int i10, short s10, boolean z10);

    void updateStreamableBytes(StreamState streamState);
}
