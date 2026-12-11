package coil.disk;

import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends ForwardingSink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f14277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14278b;

    public g(Sink sink, Function1 function1) {
        super(sink);
        this.f14277a = function1;
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            super.close();
        } catch (IOException e10) {
            this.f14278b = true;
            this.f14277a.invoke(e10);
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
    public final void flush() {
        try {
            super.flush();
        } catch (IOException e10) {
            this.f14278b = true;
            this.f14277a.invoke(e10);
        }
    }

    @Override // okio.ForwardingSink, okio.Sink
    public final void write(Buffer buffer, long j) throws EOFException {
        if (this.f14278b) {
            buffer.skip(j);
            return;
        }
        try {
            super.write(buffer, j);
        } catch (IOException e10) {
            this.f14278b = true;
            this.f14277a.invoke(e10);
        }
    }
}
