package b3;

import com.facebook.imagepipeline.memory.MemoryPooledByteBufferOutputStream$InvalidStreamException;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class r extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f13826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p276x2.c f13827b;
    public int c;

    public r(p pVar, int i3) {
        if (i3 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        this.f13826a = pVar;
        this.c = 0;
        this.f13827b = p276x2.b.B(pVar.mo510get(i3), pVar, p276x2.b.f38362f);
    }

    public final void a() throws Throwable {
        try {
            super.close();
        } catch (IOException e10) {
            p242t2.g.h(e10);
            throw null;
        }
    }

    public final q c() {
        if (!p276x2.b.v(this.f13827b)) {
            throw new MemoryPooledByteBufferOutputStream$InvalidStreamException();
        }
        p276x2.c cVar = this.f13827b;
        if (cVar != null) {
            return new q(cVar, this.c);
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        p276x2.b.m(this.f13827b);
        this.f13827b = null;
        this.c = -1;
        a();
    }

    @Override // java.io.OutputStream
    public final void write(int i3) throws IOException {
        write(new byte[]{(byte) i3});
    }

    @Override // java.io.OutputStream
    public final void write(byte[] buffer, int i3, int i10) {
        kotlin.jvm.internal.h.g(buffer, "buffer");
        if (i3 >= 0 && i10 >= 0 && i3 + i10 <= buffer.length) {
            if (p276x2.b.v(this.f13827b)) {
                int i11 = this.c + i10;
                if (p276x2.b.v(this.f13827b)) {
                    p276x2.c cVar = this.f13827b;
                    if (cVar != null) {
                        if (i11 > ((o) cVar.n()).a()) {
                            p pVar = this.f13826a;
                            Object objMo510get = pVar.mo510get(i11);
                            kotlin.jvm.internal.h.f(objMo510get, "get(...)");
                            o oVar = (o) objMo510get;
                            p276x2.c cVar2 = this.f13827b;
                            if (cVar2 != null) {
                                ((o) cVar2.n()).d(oVar, this.c);
                                p276x2.c cVar3 = this.f13827b;
                                kotlin.jvm.internal.h.d(cVar3);
                                cVar3.close();
                                this.f13827b = p276x2.b.B(oVar, pVar, p276x2.b.f38362f);
                            } else {
                                throw new IllegalStateException("Required value was null.");
                            }
                        }
                        p276x2.c cVar4 = this.f13827b;
                        if (cVar4 != null) {
                            ((o) cVar4.n()).m(this.c, i3, i10, buffer);
                            this.c += i10;
                            return;
                        }
                        throw new IllegalStateException("Required value was null.");
                    }
                    throw new IllegalStateException("Required value was null.");
                }
                throw new MemoryPooledByteBufferOutputStream$InvalidStreamException();
            }
            throw new MemoryPooledByteBufferOutputStream$InvalidStreamException();
        }
        StringBuilder sbL = androidx.media3.common.d.l(buffer.length, i3, "length=", "; regionStart=", "; regionLength=");
        sbL.append(i10);
        throw new ArrayIndexOutOfBoundsException(sbL.toString());
    }
}
