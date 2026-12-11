package coil.decode;

import okio.Buffer;
import okio.ForwardingSource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends ForwardingSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Exception f14208a;

    @Override // okio.ForwardingSource, okio.Source
    public final long read(Buffer buffer, long j) throws Exception {
        try {
            return super.read(buffer, j);
        } catch (Exception e10) {
            this.f14208a = e10;
            throw e10;
        }
    }
}
