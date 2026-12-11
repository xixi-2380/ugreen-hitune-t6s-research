package N3;

import C4.AbstractC0166a;
import C4.G;
import android.content.Context;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.util.Log;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.selection.F;
import com.alibaba.fastjson.asm.Opcodes;
import com.google.android.exoplayer2.AbstractC1137f;
import com.google.android.exoplayer2.C1148q;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.O;
import com.google.android.exoplayer2.Y;
import com.google.android.exoplayer2.audio.AudioSink$ConfigurationException;
import com.google.android.exoplayer2.audio.AudioSink$InitializationException;
import com.google.android.exoplayer2.audio.AudioSink$WriteException;
import com.google.android.exoplayer2.b0;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class y extends p030c4.d implements C4.o {

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    public final Context f3705C1;

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    public final D4.u f3706G1;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    public final w f3707H1;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f3708I1;

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    public boolean f3709J1;

    /* JADX INFO: renamed from: K1, reason: collision with root package name */
    public C1155y f3710K1;

    /* JADX INFO: renamed from: L1, reason: collision with root package name */
    public long f3711L1;

    /* JADX INFO: renamed from: M1, reason: collision with root package name */
    public boolean f3712M1;

    /* JADX INFO: renamed from: N1, reason: collision with root package name */
    public boolean f3713N1;

    /* JADX INFO: renamed from: O1, reason: collision with root package name */
    public boolean f3714O1;

    /* JADX INFO: renamed from: P1, reason: collision with root package name */
    public C1148q f3715P1;

    public y(Context context, Handler handler, b0 b0Var, w wVar) {
        super(1, 44100.0f);
        this.f3705C1 = context.getApplicationContext();
        this.f3707H1 = wVar;
        this.f3706G1 = new D4.u(handler, b0Var);
        wVar.f3694o = new org.bouncycastle.jcajce.util.a(this, 7);
    }

    @Override // p030c4.d
    public final float J(float f10, C1155y[] c1155yArr) {
        int iMax = -1;
        for (C1155y c1155y : c1155yArr) {
            int i3 = c1155y.f20981z;
            if (i3 != -1) {
                iMax = Math.max(iMax, i3);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f10;
    }

    @Override // p030c4.d
    public final List K(p030c4.e eVar, C1155y c1155y, boolean z10) {
        String str = c1155y.f20969l;
        if (str == null) {
            return Collections.EMPTY_LIST;
        }
        if (this.f3707H1.g(c1155y) != 0) {
            List listD = p030c4.j.d("audio/raw", false, false);
            p030c4.c cVar = listD.isEmpty() ? null : (p030c4.c) listD.get(0);
            if (cVar != null) {
                return Collections.singletonList(cVar);
            }
        }
        eVar.getClass();
        ArrayList arrayList = new ArrayList(p030c4.j.d(str, z10, false));
        Collections.sort(arrayList, new F(new D4.k(c1155y, 10), 1));
        if ("audio/eac3-joc".equals(str)) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList2.addAll(p030c4.j.d("audio/eac3", z10, false));
            arrayList = arrayList2;
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    @Override // p030c4.d
    public final D1.e M(p030c4.c cVar, C1155y c1155y, MediaCrypto mediaCrypto, float f10) {
        boolean z10;
        C1155y[] c1155yArr = this.f20751g;
        c1155yArr.getClass();
        int iN0 = n0(cVar, c1155y);
        if (c1155yArr.length != 1) {
            for (C1155y c1155y2 : c1155yArr) {
                if (cVar.b(c1155y, c1155y2).f3882d != 0) {
                    iN0 = Math.max(iN0, n0(cVar, c1155y2));
                }
            }
        }
        this.f3708I1 = iN0;
        String str = cVar.f13985a;
        int i3 = G.f575a;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(G.c)) {
            String str2 = G.f576b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f3709J1 = z10;
        String str3 = cVar.c;
        int i10 = this.f3708I1;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str3);
        int i11 = c1155y.f20980y;
        String str4 = c1155y.f20969l;
        mediaFormat.setInteger("channel-count", i11);
        int i12 = c1155y.f20981z;
        mediaFormat.setInteger("sample-rate", i12);
        AbstractC0166a.u(mediaFormat, c1155y.f20971n);
        AbstractC0166a.s(mediaFormat, "max-input-size", i10);
        if (i3 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f) {
                if (i3 == 23) {
                    String str5 = G.f577d;
                    if (!"ZTE B2017G".equals(str5) && !"AXON 7 mini".equals(str5)) {
                        mediaFormat.setFloat("operating-rate", f10);
                    }
                } else {
                    mediaFormat.setFloat("operating-rate", f10);
                }
            }
        }
        if (i3 <= 28 && "audio/ac4".equals(str4)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i3 >= 24) {
            int i13 = c1155y.f20980y;
            C1154x c1154x = new C1154x();
            c1154x.k = "audio/raw";
            c1154x.x = i13;
            c1154x.f20953y = i12;
            c1154x.f20954z = 4;
            if (this.f3707H1.g(new C1155y(c1154x)) == 2) {
                mediaFormat.setInteger("pcm-encoding", 4);
            }
        }
        Object obj = null;
        this.f3710K1 = (!"audio/raw".equals(cVar.f13986b) || "audio/raw".equals(str4)) ? null : c1155y;
        return new D1.e(cVar, mediaFormat, obj, mediaCrypto, 10);
    }

    @Override // p030c4.d
    public final void R(Exception exc) {
        AbstractC0166a.l("MediaCodecAudioRenderer", "Audio codec error", exc);
        D4.u uVar = this.f3706G1;
        Handler handler = uVar.f914a;
        if (handler != null) {
            handler.post(new i(uVar, exc, 0));
        }
    }

    @Override // p030c4.d
    public final void S(long j, long j2, String str) {
        D4.u uVar = this.f3706G1;
        Handler handler = uVar.f914a;
        if (handler != null) {
            handler.post(new D4.s(uVar, str, j, j2, 1));
        }
    }

    @Override // p030c4.d
    public final void T(String str) {
        D4.u uVar = this.f3706G1;
        Handler handler = uVar.f914a;
        if (handler != null) {
            handler.post(new A0.a(uVar, str, 13));
        }
    }

    @Override // p030c4.d
    public final O3.d U(com.bumptech.glide.load.resource.bitmap.y yVar) {
        O3.d dVarU = super.U(yVar);
        C1155y c1155y = (C1155y) yVar.c;
        D4.u uVar = this.f3706G1;
        Handler handler = uVar.f914a;
        if (handler != null) {
            handler.post(new D4.t(1, uVar, c1155y, dVarU));
        }
        return dVarU;
    }

    @Override // p030c4.d
    public final void V(C1155y c1155y, MediaFormat mediaFormat) throws ExoPlaybackException {
        C1155y c1155y2 = this.f3710K1;
        int[] iArr = null;
        if (c1155y2 != null) {
            c1155y = c1155y2;
        } else if (this.f13999H != null) {
            String str = c1155y.f20969l;
            int i3 = c1155y.f20980y;
            int iL = c1155y.f20955A;
            if (!"audio/raw".equals(str)) {
                if (G.f575a >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                    iL = mediaFormat.getInteger("pcm-encoding");
                } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                    iL = G.l(mediaFormat.getInteger("v-bits-per-sample"));
                } else if (!"audio/raw".equals(c1155y.f20969l)) {
                    iL = 2;
                }
            }
            C1154x c1154x = new C1154x();
            c1154x.k = "audio/raw";
            c1154x.f20954z = iL;
            c1154x.f20930A = c1155y.f20956B;
            c1154x.f20931B = c1155y.f20957C;
            c1154x.x = mediaFormat.getInteger("channel-count");
            c1154x.f20953y = mediaFormat.getInteger("sample-rate");
            c1155y = new C1155y(c1154x);
            if (this.f3709J1 && c1155y.f20980y == 6 && i3 < 6) {
                iArr = new int[i3];
                for (int i10 = 0; i10 < i3; i10++) {
                    iArr[i10] = i10;
                }
            }
        }
        try {
            this.f3707H1.b(c1155y, iArr);
        } catch (AudioSink$ConfigurationException e10) {
            throw e(e10, e10.format, false, 5001);
        }
    }

    @Override // p030c4.d
    public final void X() {
        this.f3707H1.f3662D = true;
    }

    @Override // p030c4.d
    public final void Y(O3.c cVar) {
        if (!this.f3712M1 || cVar.b(Integer.MIN_VALUE)) {
            return;
        }
        if (Math.abs(cVar.f3877f - this.f3711L1) > 500000) {
            this.f3711L1 = cVar.f3877f;
        }
        this.f3712M1 = false;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d, com.google.android.exoplayer2.V
    public final void a(int i3, Object obj) {
        w wVar = this.f3707H1;
        if (i3 == 2) {
            float fFloatValue = ((Float) obj).floatValue();
            if (wVar.f3665G != fFloatValue) {
                wVar.f3665G = fFloatValue;
                if (wVar.n()) {
                    if (G.f575a >= 21) {
                        wVar.f3697r.setVolume(wVar.f3665G);
                        return;
                    }
                    AudioTrack audioTrack = wVar.f3697r;
                    float f10 = wVar.f3665G;
                    audioTrack.setStereoVolume(f10, f10);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 3) {
            C0237b c0237b = (C0237b) obj;
            if (wVar.f3698s.equals(c0237b)) {
                return;
            }
            wVar.f3698s = c0237b;
            if (wVar.V) {
                return;
            }
            wVar.d();
            return;
        }
        if (i3 == 5) {
            n nVar = (n) obj;
            if (wVar.f3679U.equals(nVar)) {
                return;
            }
            nVar.getClass();
            if (wVar.f3697r != null) {
                wVar.f3679U.getClass();
            }
            wVar.f3679U = nVar;
            return;
        }
        switch (i3) {
            case 101:
                wVar.s(wVar.h().f3652a, ((Boolean) obj).booleanValue());
                break;
            case 102:
                int iIntValue = ((Integer) obj).intValue();
                if (wVar.f3678T != iIntValue) {
                    wVar.f3678T = iIntValue;
                    wVar.f3677S = iIntValue != 0;
                    wVar.d();
                }
                break;
            case 103:
                this.f3715P1 = (C1148q) obj;
                break;
        }
    }

    @Override // p030c4.d
    public final boolean a0(long j, long j2, com.google.common.reflect.x xVar, ByteBuffer byteBuffer, int i3, int i10, int i11, long j3, boolean z10, boolean z11, C1155y c1155y) throws ExoPlaybackException {
        byteBuffer.getClass();
        if (this.f3710K1 != null && (i10 & 2) != 0) {
            xVar.getClass();
            xVar.C(i3, false);
            return true;
        }
        w wVar = this.f3707H1;
        if (z10) {
            if (xVar != null) {
                xVar.C(i3, false);
            }
            this.f14029k1.getClass();
            wVar.f3662D = true;
            return true;
        }
        try {
            if (!wVar.k(byteBuffer, j3, i11)) {
                return false;
            }
            if (xVar != null) {
                xVar.C(i3, false);
            }
            this.f14029k1.getClass();
            return true;
        } catch (AudioSink$InitializationException e10) {
            throw e(e10, e10.format, e10.isRecoverable, 5001);
        } catch (AudioSink$WriteException e11) {
            throw e(e11, c1155y, e11.isRecoverable, 5002);
        }
    }

    @Override // C4.o
    public final O b() {
        w wVar = this.f3707H1;
        return wVar.k ? wVar.f3701v : wVar.h().f3652a;
    }

    @Override // C4.o
    public final long c() {
        if (this.f20749e == 2) {
            o0();
        }
        return this.f3711L1;
    }

    @Override // C4.o
    public final void d(O o3) {
        w wVar = this.f3707H1;
        wVar.getClass();
        O o5 = new O(G.f(o3.f20690a, 0.1f, 8.0f), G.f(o3.f20691b, 0.1f, 8.0f));
        if (!wVar.k || G.f575a < 23) {
            wVar.s(o5, wVar.h().f3653b);
        } else {
            wVar.t(o5);
        }
    }

    @Override // p030c4.d
    public final void d0() throws ExoPlaybackException {
        try {
            w wVar = this.f3707H1;
            if (!wVar.f3674P && wVar.n() && wVar.c()) {
                wVar.p();
                wVar.f3674P = true;
            }
        } catch (AudioSink$WriteException e10) {
            throw e(e10, e10.format, e10.isRecoverable, 5002);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final String g() {
        return "MediaCodecAudioRenderer";
    }

    @Override // p030c4.d, com.google.android.exoplayer2.AbstractC1135d
    public final boolean i() {
        if (!this.f14050u0) {
            return false;
        }
        w wVar = this.f3707H1;
        if (wVar.n()) {
            return wVar.f3674P && !wVar.l();
        }
        return true;
    }

    @Override // p030c4.d
    public final boolean i0(C1155y c1155y) {
        return this.f3707H1.g(c1155y) != 0;
    }

    @Override // p030c4.d, com.google.android.exoplayer2.AbstractC1135d
    public final boolean j() {
        return this.f3707H1.l() || super.j();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0081  */
    /* JADX WARN: Code duplicated, block: B:41:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x008f  */
    /* JADX WARN: Code duplicated, block: B:45:0x009b  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00aa  */
    @Override // p030c4.d
    public final int j0(p030c4.e eVar, C1155y c1155y) {
        C1154x c1154x;
        List listK;
        boolean zC;
        int i3;
        int i10;
        int i11;
        if (!"audio".equals(C4.q.d(c1155y.f20969l))) {
            return 0;
        }
        int i12 = G.f575a >= 21 ? 32 : 0;
        Class cls = c1155y.f20959E;
        boolean z10 = cls != null;
        boolean z11 = cls == null || Q3.k.class.equals(cls);
        w wVar = this.f3707H1;
        if (!z11 || wVar.g(c1155y) == 0) {
            if ("audio/raw".equals(c1155y.f20969l) || wVar.g(c1155y) != 0) {
                int i13 = c1155y.f20980y;
                int i14 = c1155y.f20981z;
                c1154x = new C1154x();
                c1154x.k = "audio/raw";
                c1154x.x = i13;
                c1154x.f20953y = i14;
                c1154x.f20954z = 2;
                if (wVar.g(new C1155y(c1154x)) != 0) {
                    listK = K(eVar, c1155y, false);
                    if (!listK.isEmpty()) {
                        if (!z11) {
                            return 2;
                        }
                        p030c4.c cVar = (p030c4.c) listK.get(0);
                        zC = cVar.c(c1155y);
                        if (zC || !cVar.d(c1155y)) {
                            i3 = 8;
                        } else {
                            i3 = 16;
                        }
                        if (zC) {
                            i10 = 4;
                        } else {
                            i10 = 3;
                        }
                        i11 = i3 | i10;
                    }
                }
            }
            return 1;
        }
        if (z10) {
            List listD = p030c4.j.d("audio/raw", false, false);
            if ((listD.isEmpty() ? null : (p030c4.c) listD.get(0)) == null) {
                if ("audio/raw".equals(c1155y.f20969l)) {
                    int i15 = c1155y.f20980y;
                    int i16 = c1155y.f20981z;
                    c1154x = new C1154x();
                    c1154x.k = "audio/raw";
                    c1154x.x = i15;
                    c1154x.f20953y = i16;
                    c1154x.f20954z = 2;
                    if (wVar.g(new C1155y(c1154x)) != 0) {
                        listK = K(eVar, c1155y, false);
                        if (!listK.isEmpty()) {
                            if (!z11) {
                                return 2;
                            }
                            p030c4.c cVar2 = (p030c4.c) listK.get(0);
                            zC = cVar2.c(c1155y);
                            if (zC) {
                                i3 = 8;
                            } else {
                                i3 = 8;
                            }
                            if (zC) {
                                i10 = 4;
                            } else {
                                i10 = 3;
                            }
                            i11 = i3 | i10;
                        }
                    }
                } else {
                    int i17 = c1155y.f20980y;
                    int i18 = c1155y.f20981z;
                    c1154x = new C1154x();
                    c1154x.k = "audio/raw";
                    c1154x.x = i17;
                    c1154x.f20953y = i18;
                    c1154x.f20954z = 2;
                    if (wVar.g(new C1155y(c1154x)) != 0) {
                        listK = K(eVar, c1155y, false);
                        if (!listK.isEmpty()) {
                            if (!z11) {
                                return 2;
                            }
                            p030c4.c cVar3 = (p030c4.c) listK.get(0);
                            zC = cVar3.c(c1155y);
                            if (zC) {
                                i3 = 8;
                            } else {
                                i3 = 8;
                            }
                            if (zC) {
                                i10 = 4;
                            } else {
                                i10 = 3;
                            }
                            i11 = i3 | i10;
                        }
                    }
                }
                return 1;
            }
        }
        i11 = 12;
        return i11 | i12;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void k() {
        D4.u uVar = this.f3706G1;
        this.f3714O1 = true;
        try {
            this.f3707H1.d();
            try {
                this.f14053y = null;
                this.f14040p1 = -9223372036854775807L;
                this.v1 = -9223372036854775807L;
                this.x1 = 0;
                G();
            } finally {
                uVar.a(this.f14029k1);
            }
        } catch (Throwable th) {
            try {
                this.f14053y = null;
                this.f14040p1 = -9223372036854775807L;
                this.v1 = -9223372036854775807L;
                this.x1 = 0;
                G();
                throw th;
            } finally {
                uVar.a(this.f14029k1);
            }
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void l(boolean z10, boolean z11) {
        A3.e eVar = new A3.e(3);
        this.f14029k1 = eVar;
        D4.u uVar = this.f3706G1;
        Handler handler = uVar.f914a;
        if (handler != null) {
            handler.post(new j(uVar, eVar, 0));
        }
        Y y6 = this.c;
        y6.getClass();
        boolean z12 = y6.f20718a;
        w wVar = this.f3707H1;
        if (!z12) {
            if (wVar.V) {
                wVar.V = false;
                wVar.d();
                return;
            }
            return;
        }
        wVar.getClass();
        AbstractC0166a.i(G.f575a >= 21);
        AbstractC0166a.i(wVar.f3677S);
        if (wVar.V) {
            return;
        }
        wVar.V = true;
        wVar.d();
    }

    @Override // p030c4.d, com.google.android.exoplayer2.AbstractC1135d
    public final void m(long j, boolean z10) {
        super.m(j, z10);
        this.f3707H1.d();
        this.f3711L1 = j;
        this.f3712M1 = true;
        this.f3713N1 = true;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void n() {
        w wVar = this.f3707H1;
        try {
            try {
                B();
                c0();
                org.bouncycastle.jcajce.util.a aVar = this.f13993B;
                if (aVar != null) {
                    aVar.M(null);
                }
                this.f13993B = null;
                if (this.f3714O1) {
                    this.f3714O1 = false;
                    wVar.r();
                }
            } catch (Throwable th) {
                org.bouncycastle.jcajce.util.a aVar2 = this.f13993B;
                if (aVar2 != null) {
                    aVar2.M(null);
                }
                this.f13993B = null;
                throw th;
            }
        } catch (Throwable th2) {
            if (this.f3714O1) {
                this.f3714O1 = false;
                wVar.r();
            }
            throw th2;
        }
    }

    public final int n0(p030c4.c cVar, C1155y c1155y) {
        int i3;
        if (!"OMX.google.raw.decoder".equals(cVar.f13985a) || (i3 = G.f575a) >= 24 || (i3 == 23 && G.q(this.f3705C1))) {
            return c1155y.f20970m;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void o() {
        w wVar = this.f3707H1;
        wVar.f3676R = true;
        if (wVar.n()) {
            l lVar = wVar.f3690i.f3618f;
            lVar.getClass();
            lVar.a();
            wVar.f3697r.play();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0273  */
    /* JADX WARN: Code duplicated, block: B:69:0x0145  */
    /* JADX WARN: Code duplicated, block: B:70:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0153  */
    /* JADX WARN: Code duplicated, block: B:72:0x015b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0165  */
    /* JADX WARN: Code duplicated, block: B:76:0x0168  */
    /* JADX WARN: Code duplicated, block: B:79:0x0176  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:84:0x0212  */
    /* JADX WARN: Code duplicated, block: B:86:0x0219  */
    /* JADX WARN: Code duplicated, block: B:89:0x0221  */
    /* JADX WARN: Code duplicated, block: B:96:0x0253 A[Catch: Exception -> 0x026e, TRY_LEAVE, TryCatch #0 {Exception -> 0x026e, blocks: (B:94:0x022e, B:96:0x0253), top: B:172:0x022e }] */
    public final void o0() {
        long j;
        long jMax;
        w wVar;
        long j2;
        w wVar2;
        long jA;
        com.ugreen.unisdk.h6magic.jl.operate.c cVar;
        long jK;
        long jU;
        D4.u uVar;
        Handler handler;
        long j3;
        boolean timestamp;
        long j9;
        long j10;
        long j11;
        m mVar;
        Method method;
        long jMax2;
        boolean zI = i();
        w wVar3 = this.f3707H1;
        com.ugreen.unisdk.h6magic.jl.operate.c cVar2 = wVar3.f3684b;
        if (!wVar3.n() || wVar3.f3663E) {
            j = Long.MIN_VALUE;
            jMax = Long.MIN_VALUE;
        } else {
            m mVar2 = wVar3.f3690i;
            w wVar4 = (w) mVar2.f3614a.f30184b;
            AudioTrack audioTrack = mVar2.c;
            audioTrack.getClass();
            j = Long.MIN_VALUE;
            if (audioTrack.getPlayState() == 3) {
                long[] jArr = mVar2.f3615b;
                long jA2 = (mVar2.a() * 1000000) / ((long) mVar2.f3619g);
                if (jA2 == 0) {
                    wVar = wVar4;
                } else {
                    wVar = wVar4;
                    long jNanoTime = System.nanoTime() / 1000;
                    if (jNanoTime - mVar2.f3623m >= 30000) {
                        int i3 = mVar2.f3632v;
                        jArr[i3] = jA2 - jNanoTime;
                        mVar2.f3632v = (i3 + 1) % 10;
                        int i10 = mVar2.w;
                        if (i10 < 10) {
                            mVar2.w = i10 + 1;
                        }
                        mVar2.f3623m = jNanoTime;
                        mVar2.f3622l = 0L;
                        int i11 = 0;
                        while (true) {
                            int i12 = mVar2.w;
                            if (i11 >= i12) {
                                break;
                            }
                            mVar2.f3622l = (jArr[i11] / ((long) i12)) + mVar2.f3622l;
                            i11++;
                        }
                    }
                    if (!mVar2.f3620h) {
                        l lVar = mVar2.f3618f;
                        lVar.getClass();
                        k kVar = lVar.f3603a;
                        if (kVar != null) {
                            AudioTimestamp audioTimestamp = (AudioTimestamp) kVar.f3602e;
                            j3 = 500000;
                            if (jNanoTime - lVar.f3606e >= lVar.f3605d) {
                                lVar.f3606e = jNanoTime;
                                timestamp = ((AudioTrack) kVar.f3601d).getTimestamp(audioTimestamp);
                                if (timestamp) {
                                    long j12 = audioTimestamp.framePosition;
                                    if (kVar.f3600b > j12) {
                                        kVar.f3599a++;
                                    }
                                    kVar.f3600b = j12;
                                    kVar.c = j12 + (kVar.f3599a << 32);
                                }
                                int i13 = lVar.f3604b;
                                if (i13 != 0) {
                                    if (i13 != 1) {
                                        if (i13 != 2) {
                                            if (i13 != 3) {
                                                if (i13 != 4) {
                                                    throw new IllegalStateException();
                                                }
                                            } else if (timestamp) {
                                                lVar.a();
                                            }
                                        } else if (!timestamp) {
                                            lVar.a();
                                        }
                                    } else if (!timestamp) {
                                        lVar.a();
                                    } else if (kVar.c > lVar.f3607f) {
                                        lVar.b(2);
                                    }
                                } else if (timestamp) {
                                    if (audioTimestamp.nanoTime / 1000 >= lVar.c) {
                                        lVar.f3607f = kVar.c;
                                        lVar.b(1);
                                    }
                                } else if (jNanoTime - lVar.c > 500000) {
                                    lVar.b(3);
                                }
                                if (timestamp) {
                                    if (kVar != null) {
                                        j9 = ((AudioTimestamp) kVar.f3602e).nanoTime / 1000;
                                    } else {
                                        j9 = -9223372036854775807L;
                                    }
                                    j10 = 5000000;
                                    if (kVar != null) {
                                        j11 = kVar.c;
                                    } else {
                                        j11 = -1;
                                    }
                                    if (Math.abs(j9 - jNanoTime) > 5000000) {
                                        cVar2 = cVar2;
                                        long jI = wVar.i();
                                        mVar = mVar2;
                                        long j13 = wVar.j();
                                        j2 = 1000;
                                        wVar2 = wVar3;
                                        StringBuilder sb2 = new StringBuilder(Opcodes.GETFIELD);
                                        sb2.append("Spurious audio timestamp (system clock mismatch): ");
                                        sb2.append(j11);
                                        sb2.append(", ");
                                        sb2.append(j9);
                                        d1.C(sb2, ", ", jNanoTime, ", ");
                                        sb2.append(jA2);
                                        d1.C(sb2, ", ", jI, ", ");
                                        sb2.append(j13);
                                        Log.w("DefaultAudioSink", sb2.toString());
                                        lVar.b(4);
                                    } else {
                                        cVar2 = cVar2;
                                        j2 = 1000;
                                        wVar2 = wVar3;
                                        if (Math.abs(((j11 * 1000000) / ((long) mVar2.f3619g)) - jA2) > 5000000) {
                                            long jI2 = wVar.i();
                                            mVar = mVar2;
                                            long j14 = wVar.j();
                                            StringBuilder sb3 = new StringBuilder(Opcodes.INVOKEVIRTUAL);
                                            sb3.append("Spurious audio timestamp (frame position mismatch): ");
                                            sb3.append(j11);
                                            sb3.append(", ");
                                            sb3.append(j9);
                                            d1.C(sb3, ", ", jNanoTime, ", ");
                                            sb3.append(jA2);
                                            d1.C(sb3, ", ", jI2, ", ");
                                            sb3.append(j14);
                                            Log.w("DefaultAudioSink", sb3.toString());
                                            lVar.b(4);
                                        } else {
                                            mVar = mVar2;
                                            if (lVar.f3604b == 4) {
                                                lVar.a();
                                            }
                                        }
                                    }
                                } else {
                                    cVar2 = cVar2;
                                    mVar = mVar2;
                                    j2 = 1000;
                                    j10 = 5000000;
                                    wVar2 = wVar3;
                                }
                                mVar2 = mVar;
                                if (mVar2.f3627q && (method = mVar2.f3624n) != null && jNanoTime - mVar2.f3628r >= j3) {
                                    try {
                                        AudioTrack audioTrack2 = mVar2.c;
                                        audioTrack2.getClass();
                                        Integer num = (Integer) method.invoke(audioTrack2, null);
                                        int i14 = G.f575a;
                                        long jIntValue = (((long) num.intValue()) * j2) - mVar2.f3621i;
                                        mVar2.f3625o = jIntValue;
                                        jMax2 = Math.max(jIntValue, 0L);
                                        mVar2.f3625o = jMax2;
                                        if (jMax2 > j10) {
                                            StringBuilder sb4 = new StringBuilder(61);
                                            sb4.append("Ignoring impossibly large audio latency: ");
                                            sb4.append(jMax2);
                                            Log.w("DefaultAudioSink", sb4.toString());
                                            mVar2.f3625o = 0L;
                                        }
                                    } catch (Exception unused) {
                                        mVar2.f3624n = null;
                                    }
                                    mVar2.f3628r = jNanoTime;
                                }
                            }
                            timestamp = false;
                            if (timestamp) {
                                cVar2 = cVar2;
                                mVar = mVar2;
                                j2 = 1000;
                                j10 = 5000000;
                                wVar2 = wVar3;
                            } else {
                                if (kVar != null) {
                                    j9 = ((AudioTimestamp) kVar.f3602e).nanoTime / 1000;
                                } else {
                                    j9 = -9223372036854775807L;
                                }
                                j10 = 5000000;
                                if (kVar != null) {
                                    j11 = kVar.c;
                                } else {
                                    j11 = -1;
                                }
                                if (Math.abs(j9 - jNanoTime) > 5000000) {
                                    cVar2 = cVar2;
                                    long jI3 = wVar.i();
                                    mVar = mVar2;
                                    long j15 = wVar.j();
                                    j2 = 1000;
                                    wVar2 = wVar3;
                                    StringBuilder sb5 = new StringBuilder(Opcodes.GETFIELD);
                                    sb5.append("Spurious audio timestamp (system clock mismatch): ");
                                    sb5.append(j11);
                                    sb5.append(", ");
                                    sb5.append(j9);
                                    d1.C(sb5, ", ", jNanoTime, ", ");
                                    sb5.append(jA2);
                                    d1.C(sb5, ", ", jI3, ", ");
                                    sb5.append(j15);
                                    Log.w("DefaultAudioSink", sb5.toString());
                                    lVar.b(4);
                                } else {
                                    cVar2 = cVar2;
                                    j2 = 1000;
                                    wVar2 = wVar3;
                                    if (Math.abs(((j11 * 1000000) / ((long) mVar2.f3619g)) - jA2) > 5000000) {
                                        long jI4 = wVar.i();
                                        mVar = mVar2;
                                        long j16 = wVar.j();
                                        StringBuilder sb6 = new StringBuilder(Opcodes.INVOKEVIRTUAL);
                                        sb6.append("Spurious audio timestamp (frame position mismatch): ");
                                        sb6.append(j11);
                                        sb6.append(", ");
                                        sb6.append(j9);
                                        d1.C(sb6, ", ", jNanoTime, ", ");
                                        sb6.append(jA2);
                                        d1.C(sb6, ", ", jI4, ", ");
                                        sb6.append(j16);
                                        Log.w("DefaultAudioSink", sb6.toString());
                                        lVar.b(4);
                                    } else {
                                        mVar = mVar2;
                                        if (lVar.f3604b == 4) {
                                            lVar.a();
                                        }
                                    }
                                }
                            }
                            mVar2 = mVar;
                            if (mVar2.f3627q) {
                                AudioTrack audioTrack3 = mVar2.c;
                                audioTrack3.getClass();
                                Integer num2 = (Integer) method.invoke(audioTrack3, null);
                                int i15 = G.f575a;
                                long jIntValue2 = (((long) num2.intValue()) * j2) - mVar2.f3621i;
                                mVar2.f3625o = jIntValue2;
                                jMax2 = Math.max(jIntValue2, 0L);
                                mVar2.f3625o = jMax2;
                                if (jMax2 > j10) {
                                    StringBuilder sb7 = new StringBuilder(61);
                                    sb7.append("Ignoring impossibly large audio latency: ");
                                    sb7.append(jMax2);
                                    Log.w("DefaultAudioSink", sb7.toString());
                                    mVar2.f3625o = 0L;
                                }
                                mVar2.f3628r = jNanoTime;
                            }
                        } else {
                            j3 = 500000;
                        }
                        zI = zI;
                        timestamp = false;
                        if (timestamp) {
                            cVar2 = cVar2;
                            mVar = mVar2;
                            j2 = 1000;
                            j10 = 5000000;
                            wVar2 = wVar3;
                        } else {
                            if (kVar != null) {
                                j9 = ((AudioTimestamp) kVar.f3602e).nanoTime / 1000;
                            } else {
                                j9 = -9223372036854775807L;
                            }
                            j10 = 5000000;
                            if (kVar != null) {
                                j11 = kVar.c;
                            } else {
                                j11 = -1;
                            }
                            if (Math.abs(j9 - jNanoTime) > 5000000) {
                                cVar2 = cVar2;
                                long jI5 = wVar.i();
                                mVar = mVar2;
                                long j17 = wVar.j();
                                j2 = 1000;
                                wVar2 = wVar3;
                                StringBuilder sb8 = new StringBuilder(Opcodes.GETFIELD);
                                sb8.append("Spurious audio timestamp (system clock mismatch): ");
                                sb8.append(j11);
                                sb8.append(", ");
                                sb8.append(j9);
                                d1.C(sb8, ", ", jNanoTime, ", ");
                                sb8.append(jA2);
                                d1.C(sb8, ", ", jI5, ", ");
                                sb8.append(j17);
                                Log.w("DefaultAudioSink", sb8.toString());
                                lVar.b(4);
                            } else {
                                cVar2 = cVar2;
                                j2 = 1000;
                                wVar2 = wVar3;
                                if (Math.abs(((j11 * 1000000) / ((long) mVar2.f3619g)) - jA2) > 5000000) {
                                    long jI6 = wVar.i();
                                    mVar = mVar2;
                                    long j18 = wVar.j();
                                    StringBuilder sb9 = new StringBuilder(Opcodes.INVOKEVIRTUAL);
                                    sb9.append("Spurious audio timestamp (frame position mismatch): ");
                                    sb9.append(j11);
                                    sb9.append(", ");
                                    sb9.append(j9);
                                    d1.C(sb9, ", ", jNanoTime, ", ");
                                    sb9.append(jA2);
                                    d1.C(sb9, ", ", jI6, ", ");
                                    sb9.append(j18);
                                    Log.w("DefaultAudioSink", sb9.toString());
                                    lVar.b(4);
                                } else {
                                    mVar = mVar2;
                                    if (lVar.f3604b == 4) {
                                        lVar.a();
                                    }
                                }
                            }
                        }
                        mVar2 = mVar;
                        if (mVar2.f3627q) {
                            AudioTrack audioTrack4 = mVar2.c;
                            audioTrack4.getClass();
                            Integer num3 = (Integer) method.invoke(audioTrack4, null);
                            int i16 = G.f575a;
                            long jIntValue3 = (((long) num3.intValue()) * j2) - mVar2.f3621i;
                            mVar2.f3625o = jIntValue3;
                            jMax2 = Math.max(jIntValue3, 0L);
                            mVar2.f3625o = jMax2;
                            if (jMax2 > j10) {
                                StringBuilder sb10 = new StringBuilder(61);
                                sb10.append("Ignoring impossibly large audio latency: ");
                                sb10.append(jMax2);
                                Log.w("DefaultAudioSink", sb10.toString());
                                mVar2.f3625o = 0L;
                            }
                            mVar2.f3628r = jNanoTime;
                        }
                    }
                }
                j2 = 1000;
                wVar2 = wVar3;
            } else {
                wVar = wVar4;
                j2 = 1000;
                wVar2 = wVar3;
            }
            long jNanoTime2 = System.nanoTime() / j2;
            l lVar2 = mVar2.f3618f;
            lVar2.getClass();
            boolean z10 = lVar2.f3604b == 2;
            if (z10) {
                k kVar2 = lVar2.f3603a;
                jA = G.k(mVar2.j, jNanoTime2 - (kVar2 != null ? ((AudioTimestamp) kVar2.f3602e).nanoTime / j2 : -9223372036854775807L)) + (((kVar2 != null ? kVar2.c : -1L) * 1000000) / ((long) mVar2.f3619g));
            } else {
                jA = mVar2.w == 0 ? (mVar2.a() * 1000000) / ((long) mVar2.f3619g) : mVar2.f3622l + jNanoTime2;
                if (!zI) {
                    jA = Math.max(0L, jA - mVar2.f3625o);
                }
            }
            if (mVar2.f3611D != z10) {
                mVar2.f3613F = mVar2.f3610C;
                mVar2.f3612E = mVar2.f3609B;
            }
            long j19 = jNanoTime2 - mVar2.f3613F;
            if (j19 < 1000000) {
                long jK2 = G.k(mVar2.j, j19) + mVar2.f3612E;
                long j20 = (j19 * j2) / 1000000;
                jA = (((j2 - j20) * jK2) + (jA * j20)) / j2;
            }
            if (!mVar2.k) {
                long j21 = mVar2.f3609B;
                if (jA > j21) {
                    mVar2.k = true;
                    long jC = AbstractC1137f.c(jA - j21);
                    float f10 = mVar2.j;
                    int i17 = G.f575a;
                    if (f10 != 1.0f) {
                        jC = Math.round(jC / ((double) f10));
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() - AbstractC1137f.c(jC);
                    org.bouncycastle.jcajce.util.a aVar = wVar.f3694o;
                    if (aVar != null && (handler = (uVar = ((y) aVar.f36565b).f3706G1).f914a) != null) {
                        handler.post(new E5.a(jCurrentTimeMillis, 1, uVar));
                    }
                }
            }
            mVar2.f3610C = jNanoTime2;
            mVar2.f3609B = jA;
            mVar2.f3611D = z10;
            w wVar5 = wVar2;
            long jMin = Math.min(jA, (wVar5.j() * 1000000) / ((long) wVar5.f3696q.f3647e));
            ArrayDeque arrayDeque = wVar5.j;
            while (!arrayDeque.isEmpty() && jMin >= ((s) arrayDeque.getFirst()).f3654d) {
                wVar5.f3700u = (s) arrayDeque.remove();
            }
            s sVar = wVar5.f3700u;
            long j22 = jMin - sVar.f3654d;
            if (sVar.f3652a.equals(O.f20689d)) {
                jK = wVar5.f3700u.c + j22;
                cVar = cVar2;
            } else if (arrayDeque.isEmpty()) {
                cVar = cVar2;
                D d10 = (D) cVar.f29911d;
                if (d10.f3556o >= 1024) {
                    long j23 = d10.f3555n;
                    C c = d10.j;
                    c.getClass();
                    long j24 = j23 - ((long) ((c.k * c.f3528b) * 2));
                    int i18 = d10.f3551h.f3586a;
                    int i19 = d10.f3550g.f3586a;
                    jU = i18 == i19 ? G.u(j22, j24, d10.f3556o) : G.u(j22, j24 * ((long) i18), d10.f3556o * ((long) i19));
                } else {
                    jU = (long) (((double) d10.c) * j22);
                }
                jK = jU + wVar5.f3700u.c;
            } else {
                cVar = cVar2;
                s sVar2 = (s) arrayDeque.getFirst();
                jK = sVar2.c - G.k(wVar5.f3700u.f3652a.f20690a, sVar2.f3654d - jMin);
            }
            jMax = ((((B) cVar.c).f3526t * 1000000) / ((long) wVar5.f3696q.f3647e)) + jK;
        }
        if (jMax != j) {
            if (!this.f3713N1) {
                jMax = Math.max(this.f3711L1, jMax);
            }
            this.f3711L1 = jMax;
            this.f3713N1 = false;
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void p() {
        o0();
        w wVar = this.f3707H1;
        wVar.f3676R = false;
        if (wVar.n()) {
            m mVar = wVar.f3690i;
            mVar.f3622l = 0L;
            mVar.w = 0;
            mVar.f3632v = 0;
            mVar.f3623m = 0L;
            mVar.f3610C = 0L;
            mVar.f3613F = 0L;
            mVar.k = false;
            if (mVar.x == -9223372036854775807L) {
                l lVar = mVar.f3618f;
                lVar.getClass();
                lVar.a();
                wVar.f3697r.pause();
            }
        }
    }

    @Override // p030c4.d
    public final O3.d z(p030c4.c cVar, C1155y c1155y, C1155y c1155y2) {
        O3.d dVarB = cVar.b(c1155y, c1155y2);
        int i3 = dVarB.f3883e;
        if (n0(cVar, c1155y2) > this.f3708I1) {
            i3 |= 64;
        }
        int i10 = i3;
        return new O3.d(cVar.f13985a, c1155y, c1155y2, i10 != 0 ? 0 : dVarB.f3882d, i10);
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final C4.o f() {
        return this;
    }
}
