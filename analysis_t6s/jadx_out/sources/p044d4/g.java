package p044d4;

import C4.G;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.load.resource.bitmap.y;
import com.google.android.exoplayer2.AbstractC1135d;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.b0;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends AbstractC1135d implements Handler.Callback {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f30004l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b0 f30005m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Handler f30006n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final e f30007o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.th3rdwave.safeareacontext.g f30008p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f30009q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f30010r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f30011s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f30012t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f30013u;

    public g(b0 b0Var, Looper looper) {
        Handler handler;
        super(5);
        this.f30005m = b0Var;
        if (looper == null) {
            handler = null;
        } else {
            int i3 = G.f575a;
            handler = new Handler(looper, this);
        }
        this.f30006n = handler;
        this.f30004l = d.f30002a;
        this.f30007o = new e(1);
        this.f30012t = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final String g() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        this.f30005m.b((c) message.obj);
        return true;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final boolean i() {
        return this.f30010r;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final boolean j() {
        return true;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void k() {
        this.f30013u = null;
        this.f30012t = -9223372036854775807L;
        this.f30008p = null;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void m(long j, boolean z10) {
        this.f30013u = null;
        this.f30012t = -9223372036854775807L;
        this.f30009q = false;
        this.f30010r = false;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void q(C1155y[] c1155yArr, long j, long j2) {
        this.f30008p = this.f30004l.a(c1155yArr[0]);
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void s(long j, long j2) {
        boolean z10 = true;
        while (z10) {
            if (!this.f30009q && this.f30013u == null) {
                e eVar = this.f30007o;
                eVar.k();
                y yVar = this.f20747b;
                yVar.q();
                int iR = r(yVar, eVar, 0);
                if (iR == -4) {
                    if (eVar.b(4)) {
                        this.f30009q = true;
                    } else {
                        eVar.f30003i = this.f30011s;
                        eVar.o();
                        com.th3rdwave.safeareacontext.g gVar = this.f30008p;
                        int i3 = G.f575a;
                        c cVarU = gVar.u(eVar);
                        if (cVarU != null) {
                            ArrayList arrayList = new ArrayList(cVarU.f30001a.length);
                            y(cVarU, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.f30013u = new c(arrayList);
                                this.f30012t = eVar.f3877f;
                            }
                        }
                    }
                } else if (iR == -5) {
                    C1155y c1155y = (C1155y) yVar.c;
                    c1155y.getClass();
                    this.f30011s = c1155y.f20973p;
                }
            }
            c cVar = this.f30013u;
            if (cVar == null || this.f30012t > j) {
                z10 = false;
            } else {
                Handler handler = this.f30006n;
                if (handler != null) {
                    handler.obtainMessage(0, cVar).sendToTarget();
                } else {
                    this.f30005m.b(cVar);
                }
                this.f30013u = null;
                this.f30012t = -9223372036854775807L;
                z10 = true;
            }
            if (this.f30009q && this.f30013u == null) {
                this.f30010r = true;
            }
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final int w(C1155y c1155y) {
        if (this.f30004l.b(c1155y)) {
            return c1155y.f20959E == null ? 4 : 2;
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    public final void y(c cVar, ArrayList arrayList) {
        int i3 = 0;
        while (true) {
            b[] bVarArr = cVar.f30001a;
            if (i3 >= bVarArr.length) {
                return;
            }
            C1155y c1155yD = bVarArr[i3].d();
            if (c1155yD != null) {
                d dVar = this.f30004l;
                if (dVar.b(c1155yD)) {
                    com.th3rdwave.safeareacontext.g gVarA = dVar.a(c1155yD);
                    byte[] bArrH = bVarArr[i3].h();
                    bArrH.getClass();
                    e eVar = this.f30007o;
                    eVar.k();
                    eVar.n(bArrH.length);
                    ByteBuffer byteBuffer = eVar.f3875d;
                    int i10 = G.f575a;
                    byteBuffer.put(bArrH);
                    eVar.o();
                    c cVarU = gVarA.u(eVar);
                    if (cVarU != null) {
                        y(cVarU, arrayList);
                    }
                } else {
                    arrayList.add(bVarArr[i3]);
                }
            } else {
                arrayList.add(bVarArr[i3]);
            }
            i3++;
        }
    }
}
