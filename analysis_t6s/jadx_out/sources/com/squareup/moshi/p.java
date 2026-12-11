package com.squareup.moshi;

import java.io.IOException;
import okio.Buffer;
import okio.Sink;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements Sink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f26006a;

    public p(q qVar) {
        this.f26006a = qVar;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        q qVar = this.f26006a;
        if (qVar.n() != 9) {
            throw new AssertionError();
        }
        int i3 = qVar.f26008a;
        qVar.f26008a = i3 - 1;
        int[] iArr = qVar.f26010d;
        int i10 = i3 - 2;
        iArr[i10] = iArr[i10] + 1;
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() throws IOException {
        this.f26006a.f26007i.flush();
    }

    @Override // okio.Sink
    public final Timeout timeout() {
        return Timeout.NONE;
    }

    @Override // okio.Sink
    public final void write(Buffer buffer, long j) throws IOException {
        this.f26006a.f26007i.write(buffer, j);
    }
}
