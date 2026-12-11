package p182o4;

import C4.AbstractC0166a;
import C4.G;
import C4.q;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.load.resource.bitmap.y;
import com.google.android.exoplayer2.AbstractC1135d;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.b0;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.Collections;
import java.util.List;
import p193p4.c;
import p193p4.f;
import p207q4.a;
import p231s4.b;
import p269w4.d;
import p290y4.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends AbstractC1135d implements Handler.Callback {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f36277l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b0 f36278m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final g f36279n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final y f36280o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f36281p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f36282q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f36283r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f36284s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C1155y f36285t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public f f36286u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public h f36287v;
    public i w;
    public i x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f36288y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f36289z;

    public k(b0 b0Var, Looper looper) {
        Handler handler;
        super(3);
        this.f36278m = b0Var;
        if (looper == null) {
            handler = null;
        } else {
            int i3 = G.f575a;
            handler = new Handler(looper, this);
        }
        this.f36277l = handler;
        this.f36279n = g.f36273a;
        this.f36280o = new y(6);
        this.f36289z = -9223372036854775807L;
    }

    public final void A() {
        f aVar;
        byte b10 = 1;
        this.f36283r = true;
        C1155y c1155y = this.f36285t;
        c1155y.getClass();
        this.f36279n.getClass();
        String str = c1155y.f20969l;
        int i3 = c1155y.f20958D;
        List list = c1155y.f20971n;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    b10 = !str.equals("application/dvbsubs") ? (byte) -1 : (byte) 0;
                    break;
                case -1248334819:
                    if (!str.equals("application/pgs")) {
                        b10 = -1;
                    }
                    break;
                case -1026075066:
                    b10 = !str.equals("application/x-mp4-vtt") ? (byte) -1 : (byte) 2;
                    break;
                case -1004728940:
                    b10 = !str.equals("text/vtt") ? (byte) -1 : (byte) 3;
                    break;
                case 691401887:
                    b10 = !str.equals("application/x-quicktime-tx3g") ? (byte) -1 : (byte) 4;
                    break;
                case 822864842:
                    b10 = !str.equals("text/x-ssa") ? (byte) -1 : (byte) 5;
                    break;
                case 930165504:
                    b10 = !str.equals("application/x-mp4-cea-608") ? (byte) -1 : (byte) 6;
                    break;
                case 1566015601:
                    b10 = !str.equals("application/cea-608") ? (byte) -1 : (byte) 7;
                    break;
                case 1566016562:
                    b10 = !str.equals("application/cea-708") ? (byte) -1 : (byte) 8;
                    break;
                case 1668750253:
                    b10 = !str.equals("application/x-subrip") ? (byte) -1 : (byte) 9;
                    break;
                case 1693976202:
                    b10 = !str.equals("application/ttml+xml") ? (byte) -1 : (byte) 10;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    aVar = new a(list);
                    break;
                case 1:
                    aVar = new b();
                    break;
                case 2:
                    aVar = new a();
                    break;
                case 3:
                    aVar = new i();
                    break;
                case 4:
                    aVar = new p278x4.a(list);
                    break;
                case 5:
                    aVar = new p253u4.a(list);
                    break;
                case 6:
                case 7:
                    aVar = new c(str, i3);
                    break;
                case 8:
                    aVar = new f(i3, list);
                    break;
                case 9:
                    aVar = new v4.a();
                    break;
                case 10:
                    aVar = new d();
                    break;
            }
            this.f36286u = aVar;
            return;
        }
        String strValueOf = String.valueOf(str);
        throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
    }

    public final void B() {
        this.f36287v = null;
        this.f36288y = -1;
        i iVar = this.w;
        if (iVar != null) {
            iVar.k();
            this.w = null;
        }
        i iVar2 = this.x;
        if (iVar2 != null) {
            iVar2.k();
            this.x = null;
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final String g() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        this.f36278m.a((List) message.obj);
        return true;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final boolean i() {
        return this.f36282q;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final boolean j() {
        return true;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void k() {
        this.f36285t = null;
        this.f36289z = -9223372036854775807L;
        List list = Collections.EMPTY_LIST;
        Handler handler = this.f36277l;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            this.f36278m.a(list);
        }
        B();
        f fVar = this.f36286u;
        fVar.getClass();
        fVar.release();
        this.f36286u = null;
        this.f36284s = 0;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void m(long j, boolean z10) {
        List list = Collections.EMPTY_LIST;
        Handler handler = this.f36277l;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            this.f36278m.a(list);
        }
        this.f36281p = false;
        this.f36282q = false;
        this.f36289z = -9223372036854775807L;
        if (this.f36284s == 0) {
            B();
            f fVar = this.f36286u;
            fVar.getClass();
            fVar.flush();
            return;
        }
        B();
        f fVar2 = this.f36286u;
        fVar2.getClass();
        fVar2.release();
        this.f36286u = null;
        this.f36284s = 0;
        A();
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void q(C1155y[] c1155yArr, long j, long j2) {
        this.f36285t = c1155yArr[0];
        if (this.f36286u != null) {
            this.f36284s = 1;
        } else {
            A();
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void s(long j, long j2) {
        boolean z10;
        y yVar = this.f36280o;
        if (this.j) {
            long j3 = this.f36289z;
            if (j3 != -9223372036854775807L && j >= j3) {
                B();
                this.f36282q = true;
            }
        }
        if (this.f36282q) {
            return;
        }
        if (this.x == null) {
            f fVar = this.f36286u;
            fVar.getClass();
            fVar.b(j);
            try {
                f fVar2 = this.f36286u;
                fVar2.getClass();
                this.x = fVar2.c();
            } catch (SubtitleDecoderException e10) {
                z(e10);
                return;
            }
        }
        if (this.f20749e != 2) {
            return;
        }
        if (this.w != null) {
            long jY = y();
            z10 = false;
            while (jY <= j) {
                this.f36288y++;
                jY = y();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        i iVar = this.x;
        if (iVar != null) {
            if (iVar.b(4)) {
                if (!z10 && y() == Long.MAX_VALUE) {
                    if (this.f36284s == 2) {
                        B();
                        f fVar3 = this.f36286u;
                        fVar3.getClass();
                        fVar3.release();
                        this.f36286u = null;
                        this.f36284s = 0;
                        A();
                    } else {
                        B();
                        this.f36282q = true;
                    }
                }
            } else if (iVar.c <= j) {
                i iVar2 = this.w;
                if (iVar2 != null) {
                    iVar2.k();
                }
                this.f36288y = iVar.e(j);
                this.w = iVar;
                this.x = null;
                z10 = true;
            }
        }
        if (z10) {
            this.w.getClass();
            List listH = this.w.h(j);
            Handler handler = this.f36277l;
            if (handler != null) {
                handler.obtainMessage(0, listH).sendToTarget();
            } else {
                this.f36278m.a(listH);
            }
        }
        if (this.f36284s == 2) {
            return;
        }
        while (!this.f36281p) {
            try {
                h hVar = this.f36287v;
                if (hVar == null) {
                    f fVar4 = this.f36286u;
                    fVar4.getClass();
                    hVar = (h) fVar4.d();
                    if (hVar == null) {
                        return;
                    } else {
                        this.f36287v = hVar;
                    }
                }
                if (this.f36284s == 1) {
                    hVar.f3874b = 4;
                    f fVar5 = this.f36286u;
                    fVar5.getClass();
                    fVar5.a(hVar);
                    this.f36287v = null;
                    this.f36284s = 2;
                    return;
                }
                int iR = r(yVar, hVar, 0);
                if (iR == -4) {
                    if (hVar.b(4)) {
                        this.f36281p = true;
                        this.f36283r = false;
                    } else {
                        C1155y c1155y = (C1155y) yVar.c;
                        if (c1155y == null) {
                            return;
                        }
                        hVar.f36274i = c1155y.f20973p;
                        hVar.o();
                        this.f36283r &= !hVar.b(1);
                    }
                    if (!this.f36283r) {
                        f fVar6 = this.f36286u;
                        fVar6.getClass();
                        fVar6.a(hVar);
                        this.f36287v = null;
                    }
                } else if (iR == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e11) {
                z(e11);
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final int w(C1155y c1155y) {
        this.f36279n.getClass();
        String str = c1155y.f20969l;
        if ("text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str)) {
            return c1155y.f20959E == null ? 4 : 2;
        }
        return q.f(c1155y.f20969l) ? 1 : 0;
    }

    public final long y() {
        if (this.f36288y == -1) {
            return Long.MAX_VALUE;
        }
        this.w.getClass();
        if (this.f36288y >= this.w.p()) {
            return Long.MAX_VALUE;
        }
        return this.w.m(this.f36288y);
    }

    public final void z(SubtitleDecoderException subtitleDecoderException) {
        String strValueOf = String.valueOf(this.f36285t);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 39);
        sb2.append("Subtitle decoding failed. streamFormat=");
        sb2.append(strValueOf);
        AbstractC0166a.l("TextRenderer", sb2.toString(), subtitleDecoderException);
        List list = Collections.EMPTY_LIST;
        Handler handler = this.f36277l;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            this.f36278m.a(list);
        }
        B();
        f fVar = this.f36286u;
        fVar.getClass();
        fVar.release();
        this.f36286u = null;
        this.f36284s = 0;
        A();
    }
}
