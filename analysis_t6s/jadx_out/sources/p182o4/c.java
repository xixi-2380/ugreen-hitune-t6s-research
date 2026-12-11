package p182o4;

import C4.AbstractC0166a;
import O3.b;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import p085g5.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c implements f, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ba.c f36263a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i[] f36267f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public O3.c f36270i;
    public SubtitleDecoderException j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f36271l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f36264b = new Object();
    public final ArrayDeque c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f36265d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final O3.c[] f36266e = new h[2];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36268g = 2;

    public c() {
        i[] iVarArr = new i[2];
        int i3 = 0;
        while (true) {
            if (i3 >= this.f36268g) {
                break;
            }
            this.f36266e[i3] = new h(1);
            i3++;
        }
        this.f36267f = iVarArr;
        this.f36269h = 2;
        for (int i10 = 0; i10 < this.f36269h; i10++) {
            this.f36267f[i10] = new d(new j(this, 5));
        }
        Ba.c cVar = new Ba.c(this);
        this.f36263a = cVar;
        cVar.start();
        int i11 = this.f36268g;
        O3.c[] cVarArr = this.f36266e;
        AbstractC0166a.i(i11 == cVarArr.length);
        for (O3.c cVar2 : cVarArr) {
            cVar2.n(1024);
        }
    }

    @Override // O3.b
    public final void a(h hVar) {
        synchronized (this.f36264b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.j;
                if (subtitleDecoderException != null) {
                    throw subtitleDecoderException;
                }
                AbstractC0166a.e(hVar == this.f36270i);
                this.c.addLast(hVar);
                if (!this.c.isEmpty() && this.f36269h > 0) {
                    this.f36264b.notify();
                }
                this.f36270i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O3.b
    public final i c() {
        synchronized (this.f36264b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.j;
                if (subtitleDecoderException != null) {
                    throw subtitleDecoderException;
                }
                if (this.f36265d.isEmpty()) {
                    return null;
                }
                return (i) this.f36265d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O3.b
    public final Object d() {
        O3.c cVar;
        synchronized (this.f36264b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.j;
                if (subtitleDecoderException != null) {
                    throw subtitleDecoderException;
                }
                AbstractC0166a.i(this.f36270i == null);
                int i3 = this.f36268g;
                if (i3 == 0) {
                    cVar = null;
                } else {
                    O3.c[] cVarArr = this.f36266e;
                    int i10 = i3 - 1;
                    this.f36268g = i10;
                    cVar = cVarArr[i10];
                }
                this.f36270i = cVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public final SubtitleDecoderException e(O3.c cVar, i iVar, boolean z10) {
        h hVar = (h) cVar;
        try {
            ByteBuffer byteBuffer = hVar.f3875d;
            byteBuffer.getClass();
            e eVarF = f(byteBuffer.limit(), byteBuffer.array(), z10);
            long j = hVar.f3877f;
            long j2 = hVar.f36274i;
            iVar.c = j;
            iVar.f36275d = eVarF;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            iVar.f36276e = j;
            iVar.f3874b &= Integer.MAX_VALUE;
            return null;
        } catch (SubtitleDecoderException e10) {
            return e10;
        }
    }

    public abstract e f(int i3, byte[] bArr, boolean z10);

    @Override // O3.b
    public final void flush() {
        synchronized (this.f36264b) {
            try {
                this.k = true;
                O3.c cVar = this.f36270i;
                if (cVar != null) {
                    cVar.k();
                    O3.c[] cVarArr = this.f36266e;
                    int i3 = this.f36268g;
                    this.f36268g = i3 + 1;
                    cVarArr[i3] = cVar;
                    this.f36270i = null;
                }
                while (!this.c.isEmpty()) {
                    O3.c cVar2 = (O3.c) this.c.removeFirst();
                    cVar2.k();
                    O3.c[] cVarArr2 = this.f36266e;
                    int i10 = this.f36268g;
                    this.f36268g = i10 + 1;
                    cVarArr2[i10] = cVar2;
                }
                while (!this.f36265d.isEmpty()) {
                    ((i) this.f36265d.removeFirst()).k();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g() {
        SubtitleDecoderException subtitleDecoderException;
        SubtitleDecoderException subtitleDecoderExceptionE;
        synchronized (this.f36264b) {
            while (!this.f36271l) {
                try {
                    if (!this.c.isEmpty() && this.f36269h > 0) {
                        break;
                    }
                    this.f36264b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f36271l) {
                return false;
            }
            O3.c cVar = (O3.c) this.c.removeFirst();
            i[] iVarArr = this.f36267f;
            int i3 = this.f36269h - 1;
            this.f36269h = i3;
            i iVar = iVarArr[i3];
            boolean z10 = this.k;
            this.k = false;
            if (cVar.b(4)) {
                iVar.f3874b = 4 | iVar.f3874b;
            } else {
                if (cVar.b(Integer.MIN_VALUE)) {
                    iVar.f3874b |= Integer.MIN_VALUE;
                }
                try {
                    subtitleDecoderExceptionE = e(cVar, iVar, z10);
                } catch (OutOfMemoryError e10) {
                    subtitleDecoderException = new SubtitleDecoderException("Unexpected decode error", e10);
                    subtitleDecoderExceptionE = subtitleDecoderException;
                } catch (RuntimeException e11) {
                    subtitleDecoderException = new SubtitleDecoderException("Unexpected decode error", e11);
                    subtitleDecoderExceptionE = subtitleDecoderException;
                }
                if (subtitleDecoderExceptionE != null) {
                    synchronized (this.f36264b) {
                        this.j = subtitleDecoderExceptionE;
                    }
                    return false;
                }
            }
            synchronized (this.f36264b) {
                try {
                    if (this.k || iVar.b(Integer.MIN_VALUE)) {
                        iVar.k();
                    } else {
                        this.f36265d.addLast(iVar);
                    }
                    cVar.k();
                    O3.c[] cVarArr = this.f36266e;
                    int i10 = this.f36268g;
                    this.f36268g = i10 + 1;
                    cVarArr[i10] = cVar;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    @Override // O3.b
    public final void release() {
        synchronized (this.f36264b) {
            this.f36271l = true;
            this.f36264b.notify();
        }
        try {
            this.f36263a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // p182o4.f
    public final void b(long j) {
    }
}
