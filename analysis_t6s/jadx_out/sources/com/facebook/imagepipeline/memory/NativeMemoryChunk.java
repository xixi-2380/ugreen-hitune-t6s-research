package com.facebook.imagepipeline.memory;

import android.util.Log;
import b3.o;
import java.io.Closeable;
import p242t2.c;
import p242t2.g;
import p289y3.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@c
public class NativeMemoryChunk implements o, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f20064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20065b;
    public boolean c;

    static {
        a.L("imagepipeline");
    }

    public NativeMemoryChunk(int i3) {
        if (!(i3 > 0)) {
            throw new IllegalArgumentException();
        }
        this.f20065b = i3;
        this.f20064a = nativeAllocate(i3);
        this.c = false;
    }

    @c
    private static native long nativeAllocate(int i3);

    @c
    private static native void nativeCopyFromByteArray(long j, byte[] bArr, int i3, int i10);

    @c
    private static native void nativeCopyToByteArray(long j, byte[] bArr, int i3, int i10);

    @c
    private static native void nativeFree(long j);

    @c
    private static native void nativeMemcpy(long j, long j2, int i3);

    @c
    private static native byte nativeReadByte(long j);

    @Override // b3.o
    public final int a() {
        return this.f20065b;
    }

    @Override // b3.o
    public final long c() {
        return this.f20064a;
    }

    @Override // b3.o, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (!this.c) {
            this.c = true;
            nativeFree(this.f20064a);
        }
    }

    @Override // b3.o
    public final void d(o oVar, int i3) {
        if (oVar.c() == this.f20064a) {
            Log.w("NativeMemoryChunk", "Copying from NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(this)) + " to NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(oVar)) + " which share the same address " + Long.toHexString(this.f20064a));
            g.a(Boolean.FALSE);
        }
        if (oVar.c() < this.f20064a) {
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

    public final void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        Log.w("NativeMemoryChunk", "finalize: Chunk " + Integer.toHexString(System.identityHashCode(this)) + " still active. ");
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // b3.o
    public final synchronized boolean isClosed() {
        return this.c;
    }

    @Override // b3.o
    public final synchronized int l(int i3, int i10, int i11, byte[] bArr) {
        int iF;
        g.e(!isClosed());
        iF = kotlin.reflect.full.a.f(i3, i11, this.f20065b);
        kotlin.reflect.full.a.h(i3, bArr.length, i10, iF, this.f20065b);
        nativeCopyToByteArray(this.f20064a + ((long) i3), bArr, i10, iF);
        return iF;
    }

    @Override // b3.o
    public final synchronized int m(int i3, int i10, int i11, byte[] bArr) {
        int iF;
        g.e(!isClosed());
        iF = kotlin.reflect.full.a.f(i3, i11, this.f20065b);
        kotlin.reflect.full.a.h(i3, bArr.length, i10, iF, this.f20065b);
        nativeCopyFromByteArray(this.f20064a + ((long) i3), bArr, i10, iF);
        return iF;
    }

    @Override // b3.o
    public final synchronized byte n(int i3) {
        boolean z10 = true;
        g.e(!isClosed());
        if (!(i3 >= 0)) {
            throw new IllegalArgumentException();
        }
        if (i3 >= this.f20065b) {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalArgumentException();
        }
        return nativeReadByte(this.f20064a + ((long) i3));
    }

    public final void r(o oVar, int i3) {
        if (!(oVar instanceof NativeMemoryChunk)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        g.e(!isClosed());
        NativeMemoryChunk nativeMemoryChunk = (NativeMemoryChunk) oVar;
        g.e(!nativeMemoryChunk.isClosed());
        kotlin.reflect.full.a.h(0, nativeMemoryChunk.f20065b, 0, i3, this.f20065b);
        long j = 0;
        nativeMemcpy(nativeMemoryChunk.f20064a + j, this.f20064a + j, i3);
    }

    public NativeMemoryChunk() {
        this.f20065b = 0;
        this.f20064a = 0L;
        this.c = true;
    }
}
