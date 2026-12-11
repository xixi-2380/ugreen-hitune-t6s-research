package b3;

import android.os.SharedMemory;
import android.system.ErrnoException;
import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements o, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedMemory f13798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f13799b;
    public final long c;

    public a(int i3) {
        p242t2.g.a(Boolean.valueOf(i3 > 0));
        try {
            SharedMemory sharedMemoryCreate = SharedMemory.create("AshmemMemoryChunk", i3);
            this.f13798a = sharedMemoryCreate;
            this.f13799b = sharedMemoryCreate.mapReadWrite();
            this.c = System.identityHashCode(this);
        } catch (ErrnoException e10) {
            throw new RuntimeException("Fail to create AshmemMemory", e10);
        }
    }

    @Override // b3.o
    public final int a() {
        this.f13798a.getClass();
        return this.f13798a.getSize();
    }

    @Override // b3.o
    public final long c() {
        return this.c;
    }

    @Override // b3.o, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (!isClosed()) {
                SharedMemory sharedMemory = this.f13798a;
                if (sharedMemory != null) {
                    sharedMemory.close();
                }
                ByteBuffer byteBuffer = this.f13799b;
                if (byteBuffer != null) {
                    SharedMemory.unmap(byteBuffer);
                }
                this.f13799b = null;
                this.f13798a = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // b3.o
    public final void d(o oVar, int i3) {
        if (oVar.c() == this.c) {
            Log.w("AshmemMemoryChunk", "Copying from AshmemMemoryChunk " + Long.toHexString(this.c) + " to AshmemMemoryChunk " + Long.toHexString(oVar.c()) + " which are the same ");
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
        return this.f13799b == null || this.f13798a == null;
    }

    @Override // b3.o
    public final synchronized int l(int i3, int i10, int i11, byte[] bArr) {
        int iF;
        this.f13799b.getClass();
        iF = kotlin.reflect.full.a.f(i3, i11, a());
        kotlin.reflect.full.a.h(i3, bArr.length, i10, iF, a());
        this.f13799b.position(i3);
        this.f13799b.get(bArr, i10, iF);
        return iF;
    }

    @Override // b3.o
    public final synchronized int m(int i3, int i10, int i11, byte[] bArr) {
        int iF;
        this.f13799b.getClass();
        iF = kotlin.reflect.full.a.f(i3, i11, a());
        kotlin.reflect.full.a.h(i3, bArr.length, i10, iF, a());
        this.f13799b.position(i3);
        this.f13799b.put(bArr, i10, iF);
        return iF;
    }

    @Override // b3.o
    public final synchronized byte n(int i3) {
        boolean z10 = true;
        p242t2.g.e(!isClosed());
        p242t2.g.a(Boolean.valueOf(i3 >= 0));
        if (i3 >= a()) {
            z10 = false;
        }
        p242t2.g.a(Boolean.valueOf(z10));
        this.f13799b.getClass();
        return this.f13799b.get(i3);
    }

    public final void r(o oVar, int i3) {
        if (!(oVar instanceof a)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        p242t2.g.e(!isClosed());
        a aVar = (a) oVar;
        p242t2.g.e(!aVar.isClosed());
        this.f13799b.getClass();
        aVar.f13799b.getClass();
        kotlin.reflect.full.a.h(0, aVar.a(), 0, i3, a());
        this.f13799b.position(0);
        aVar.f13799b.position(0);
        byte[] bArr = new byte[i3];
        this.f13799b.get(bArr, 0, i3);
        aVar.f13799b.put(bArr, 0, i3);
    }
}
