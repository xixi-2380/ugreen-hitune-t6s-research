package b3;

import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements o, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ByteBuffer f13820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13821b;
    public final long c = System.identityHashCode(this);

    public i(int i3) {
        this.f13820a = ByteBuffer.allocateDirect(i3);
        this.f13821b = i3;
    }

    @Override // b3.o
    public final int a() {
        return this.f13821b;
    }

    @Override // b3.o
    public final long c() {
        return this.c;
    }

    @Override // b3.o, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f13820a = null;
    }

    @Override // b3.o
    public final void d(o oVar, int i3) {
        if (oVar.c() == this.c) {
            Log.w("BufferMemoryChunk", "Copying from BufferMemoryChunk " + Long.toHexString(this.c) + " to BufferMemoryChunk " + Long.toHexString(oVar.c()) + " which are the same ");
            p242t2.g.a(Boolean.FALSE);
        }
        if (oVar.c() < this.c) {
            synchronized (oVar) {
                synchronized (this) {
                    r(oVar, i3);
                }
            }
        } else {
            synchronized (this) {
                synchronized (oVar) {
                    r(oVar, i3);
                }
            }
        }
    }

    @Override // b3.o
    public final synchronized boolean isClosed() {
        return this.f13820a == null;
    }

    @Override // b3.o
    public final synchronized int l(int i3, int i10, int i11, byte[] bArr) {
        int iF;
        p242t2.g.e(!isClosed());
        this.f13820a.getClass();
        iF = kotlin.reflect.full.a.f(i3, i11, this.f13821b);
        kotlin.reflect.full.a.h(i3, bArr.length, i10, iF, this.f13821b);
        this.f13820a.position(i3);
        this.f13820a.get(bArr, i10, iF);
        return iF;
    }

    @Override // b3.o
    public final synchronized int m(int i3, int i10, int i11, byte[] bArr) {
        int iF;
        p242t2.g.e(!isClosed());
        this.f13820a.getClass();
        iF = kotlin.reflect.full.a.f(i3, i11, this.f13821b);
        kotlin.reflect.full.a.h(i3, bArr.length, i10, iF, this.f13821b);
        this.f13820a.position(i3);
        this.f13820a.put(bArr, i10, iF);
        return iF;
    }

    @Override // b3.o
    public final synchronized byte n(int i3) {
        boolean z10 = true;
        p242t2.g.e(!isClosed());
        p242t2.g.a(Boolean.valueOf(i3 >= 0));
        if (i3 >= this.f13821b) {
            z10 = false;
        }
        p242t2.g.a(Boolean.valueOf(z10));
        this.f13820a.getClass();
        return this.f13820a.get(i3);
    }

    public final void r(o oVar, int i3) {
        ByteBuffer byteBuffer;
        if (!(oVar instanceof i)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        p242t2.g.e(!isClosed());
        i iVar = (i) oVar;
        p242t2.g.e(!iVar.isClosed());
        this.f13820a.getClass();
        kotlin.reflect.full.a.h(0, iVar.f13821b, 0, i3, this.f13821b);
        this.f13820a.position(0);
        synchronized (iVar) {
            byteBuffer = iVar.f13820a;
        }
        byteBuffer.getClass();
        byteBuffer.position(0);
        byte[] bArr = new byte[i3];
        this.f13820a.get(bArr, 0, i3);
        byteBuffer.put(bArr, 0, i3);
    }
}
