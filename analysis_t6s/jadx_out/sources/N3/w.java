package N3;

import C4.AbstractC0166a;
import C4.G;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.AbstractC1137f;
import com.google.android.exoplayer2.C1148q;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.O;
import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import com.google.android.exoplayer2.audio.AudioSink$ConfigurationException;
import com.google.android.exoplayer2.audio.AudioSink$InitializationException;
import com.google.android.exoplayer2.audio.AudioSink$WriteException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f3659A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f3660B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f3661C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f3662D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f3663E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f3664F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public float f3665G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public f[] f3666H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public ByteBuffer[] f3667I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public ByteBuffer f3668J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f3669K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public ByteBuffer f3670L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public byte[] f3671M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f3672N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f3673O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f3674P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f3675Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f3676R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f3677S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f3678T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public n f3679U;
    public boolean V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public long f3680W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f3681X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f3682Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0239d f3683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.ugreen.unisdk.h6magic.jl.operate.c f3684b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f3685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final E f3686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f[] f3687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f[] f3688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConditionVariable f3689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f3690i;
    public final ArrayDeque j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public v f3691l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Gb.a f3692m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Gb.a f3693n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public org.bouncycastle.jcajce.util.a f3694o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public r f3695p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public r f3696q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AudioTrack f3697r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C0237b f3698s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public s f3699t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public s f3700u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public O f3701v;
    public ByteBuffer w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f3702y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f3703z;

    public w(C0239d c0239d, com.ugreen.unisdk.h6magic.jl.operate.c cVar) {
        this.f3683a = c0239d;
        this.f3684b = cVar;
        int i3 = G.f575a;
        this.c = false;
        this.k = false;
        this.f3689h = new ConditionVariable(true);
        this.f3690i = new m(new p056e1.h(this, 6));
        p pVar = new p();
        this.f3685d = pVar;
        E e10 = new E();
        e10.f3560m = G.f579f;
        this.f3686e = e10;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new A(), pVar, e10);
        Collections.addAll(arrayList, (f[]) cVar.f29910b);
        this.f3687f = (f[]) arrayList.toArray(new f[0]);
        this.f3688g = new f[]{new x()};
        this.f3665G = 1.0f;
        this.f3698s = C0237b.f3579b;
        this.f3678T = 0;
        this.f3679U = new n();
        O o3 = O.f20689d;
        this.f3700u = new s(o3, false, 0L, 0L);
        this.f3701v = o3;
        this.f3673O = -1;
        this.f3666H = new f[0];
        this.f3667I = new ByteBuffer[0];
        this.j = new ArrayDeque();
        this.f3692m = new Gb.a(1);
        this.f3693n = new Gb.a(1);
    }

    public static AudioFormat e(int i3, int i10, int i11) {
        return new AudioFormat.Builder().setSampleRate(i3).setChannelMask(i10).setEncoding(i11).build();
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00af  */
    public static Pair f(C1155y c1155y, C0239d c0239d) {
        int i3;
        if (c0239d != null) {
            int[] iArr = c0239d.f3583a;
            String str = c1155y.f20969l;
            str.getClass();
            int iA = C4.q.a(str, c1155y.f20968i);
            int i10 = 6;
            if (iA == 5 || iA == 6 || iA == 18 || iA == 17 || iA == 7 || iA == 8 || iA == 14) {
                if (iA == 18 && Arrays.binarySearch(iArr, 18) < 0) {
                    iA = 6;
                } else if (iA == 8 && Arrays.binarySearch(iArr, 8) < 0) {
                    iA = 7;
                }
                if (Arrays.binarySearch(iArr, iA) < 0) {
                    return null;
                }
                if (iA != 18) {
                    i3 = c1155y.f20980y;
                    if (i3 <= c0239d.f3584b) {
                    }
                } else if (G.f575a >= 29) {
                    int i11 = c1155y.f20981z;
                    AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
                    i3 = 8;
                    while (true) {
                        if (i3 <= 0) {
                            i3 = 0;
                            break;
                        }
                        if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(18).setSampleRate(i11).setChannelMask(G.j(i3)).build(), audioAttributesBuild)) {
                            break;
                        }
                        i3--;
                    }
                    if (i3 == 0) {
                        Log.w("DefaultAudioSink", "E-AC3 JOC encoding supported but no channel count supported");
                        return null;
                    }
                } else {
                    i3 = 6;
                }
                int i12 = G.f575a;
                if (i12 > 28) {
                    i10 = i3;
                } else if (i3 == 7) {
                    i10 = 8;
                } else if (i3 != 3 && i3 != 4 && i3 != 5) {
                    i10 = i3;
                }
                if (i12 <= 26 && "fugu".equals(G.f576b) && i10 == 1) {
                    i10 = 2;
                }
                int iJ = G.j(i10);
                if (iJ != 0) {
                    return Pair.create(Integer.valueOf(iA), Integer.valueOf(iJ));
                }
            }
        }
        return null;
    }

    public static boolean o(AudioTrack audioTrack) {
        return G.f575a >= 29 && audioTrack.isOffloadedPlayback();
    }

    public final void a(long j) {
        O o3;
        boolean z10;
        D4.u uVar;
        Handler handler;
        boolean zU = u();
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = this.f3684b;
        if (zU) {
            o3 = h().f3652a;
            D d10 = (D) cVar.f29911d;
            float f10 = o3.f20690a;
            if (d10.c != f10) {
                d10.c = f10;
                d10.f3552i = true;
            }
            float f11 = o3.f20691b;
            if (d10.f3547d != f11) {
                d10.f3547d = f11;
                d10.f3552i = true;
            }
        } else {
            o3 = O.f20689d;
        }
        O o5 = o3;
        int i3 = 0;
        if (u()) {
            boolean z11 = h().f3653b;
            ((B) cVar.c).f3519m = z11;
            z10 = z11;
        } else {
            z10 = false;
        }
        this.j.add(new s(o5, z10, Math.max(0L, j), (j() * 1000000) / ((long) this.f3696q.f3647e)));
        f[] fVarArr = this.f3696q.f3651i;
        ArrayList arrayList = new ArrayList();
        for (f fVar : fVarArr) {
            if (fVar.isActive()) {
                arrayList.add(fVar);
            } else {
                fVar.flush();
            }
        }
        int size = arrayList.size();
        this.f3666H = (f[]) arrayList.toArray(new f[size]);
        this.f3667I = new ByteBuffer[size];
        while (true) {
            f[] fVarArr2 = this.f3666H;
            if (i3 >= fVarArr2.length) {
                break;
            }
            f fVar2 = fVarArr2[i3];
            fVar2.flush();
            this.f3667I[i3] = fVar2.a();
            i3++;
        }
        org.bouncycastle.jcajce.util.a aVar = this.f3694o;
        if (aVar == null || (handler = (uVar = ((y) aVar.f36565b).f3706G1).f914a) == null) {
            return;
        }
        handler.post(new h(uVar, z10, 0));
    }

    public final void b(C1155y c1155y, int[] iArr) throws AudioSink$ConfigurationException {
        int iIntValue;
        int i3;
        int i10;
        int i11;
        f[] fVarArr;
        int i12;
        int i13;
        int[] iArr2;
        String str = c1155y.f20969l;
        int i14 = c1155y.f20981z;
        int i15 = c1155y.f20980y;
        int i16 = c1155y.f20955A;
        if ("audio/raw".equals(str)) {
            AbstractC0166a.e(G.p(i16));
            int iM = G.m(i16, i15);
            f[] fVarArr2 = (this.c && (i16 == 536870912 || i16 == 805306368 || i16 == 4)) ? this.f3688g : this.f3687f;
            int i17 = c1155y.f20956B;
            int i18 = c1155y.f20957C;
            E e10 = this.f3686e;
            e10.f3558i = i17;
            e10.j = i18;
            if (G.f575a < 21 && i15 == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i19 = 0; i19 < 6; i19++) {
                    iArr2[i19] = i19;
                }
            } else {
                iArr2 = iArr;
            }
            this.f3685d.f3641i = iArr2;
            C0240e c0240e = new C0240e(i14, i15, i16);
            for (f fVar : fVarArr2) {
                try {
                    C0240e c0240eC = fVar.c(c0240e);
                    if (fVar.isActive()) {
                        c0240e = c0240eC;
                    }
                } catch (AudioProcessor$UnhandledAudioFormatException e11) {
                    throw new AudioSink$ConfigurationException(e11, c1155y);
                }
            }
            int i20 = c0240e.c;
            int i21 = c0240e.f3587b;
            int i22 = c0240e.f3586a;
            iIntValue = G.j(i21);
            int iM2 = G.m(i20, i21);
            i12 = iM;
            i3 = iM2;
            i11 = i20;
            fVarArr = fVarArr2;
            i13 = i22;
            i10 = 0;
        } else {
            f[] fVarArr3 = new f[0];
            int i23 = G.f575a;
            Pair pairF = f(c1155y, this.f3683a);
            if (pairF == null) {
                String strValueOf = String.valueOf(c1155y);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 37);
                sb2.append("Unable to configure passthrough for: ");
                sb2.append(strValueOf);
                throw new AudioSink$ConfigurationException(sb2.toString(), c1155y);
            }
            int iIntValue2 = ((Integer) pairF.first).intValue();
            iIntValue = ((Integer) pairF.second).intValue();
            i3 = -1;
            i10 = 2;
            i11 = iIntValue2;
            fVarArr = fVarArr3;
            i12 = -1;
            i13 = i14;
        }
        if (i11 == 0) {
            String strValueOf2 = String.valueOf(c1155y);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 48);
            sb3.append("Invalid output encoding (mode=");
            sb3.append(i10);
            sb3.append(") for: ");
            sb3.append(strValueOf2);
            throw new AudioSink$ConfigurationException(sb3.toString(), c1155y);
        }
        if (iIntValue != 0) {
            this.f3681X = false;
            r rVar = new r(c1155y, i12, i10, i3, i13, iIntValue, i11, this.k, fVarArr);
            if (n()) {
                this.f3695p = rVar;
                return;
            } else {
                this.f3696q = rVar;
                return;
            }
        }
        String strValueOf3 = String.valueOf(c1155y);
        StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 54);
        sb4.append("Invalid output channel config (mode=");
        sb4.append(i10);
        sb4.append(") for: ");
        sb4.append(strValueOf3);
        throw new AudioSink$ConfigurationException(sb4.toString(), c1155y);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final boolean c() {
        /*
            r9 = this;
            int r0 = r9.f3673O
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.f3673O = r2
        L9:
            r0 = r1
            goto Lc
        Lb:
            r0 = r2
        Lc:
            int r4 = r9.f3673O
            N3.f[] r5 = r9.f3666H
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.d()
        L1f:
            r9.q(r7)
            boolean r0 = r4.e()
            if (r0 != 0) goto L29
            goto L3a
        L29:
            int r0 = r9.f3673O
            int r0 = r0 + r1
            r9.f3673O = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.f3670L
            if (r0 == 0) goto L3b
            r9.v(r0, r7)
            java.nio.ByteBuffer r0 = r9.f3670L
            if (r0 == 0) goto L3b
        L3a:
            return r2
        L3b:
            r9.f3673O = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: N3.w.c():boolean");
    }

    public final void d() {
        if (n()) {
            this.f3702y = 0L;
            this.f3703z = 0L;
            this.f3659A = 0L;
            this.f3660B = 0L;
            this.f3682Y = false;
            this.f3661C = 0;
            this.f3700u = new s(h().f3652a, h().f3653b, 0L, 0L);
            this.f3664F = 0L;
            this.f3699t = null;
            this.j.clear();
            this.f3668J = null;
            this.f3669K = 0;
            this.f3670L = null;
            this.f3675Q = false;
            this.f3674P = false;
            this.f3673O = -1;
            this.w = null;
            this.x = 0;
            this.f3686e.f3562o = 0L;
            int i3 = 0;
            while (true) {
                f[] fVarArr = this.f3666H;
                if (i3 >= fVarArr.length) {
                    break;
                }
                f fVar = fVarArr[i3];
                fVar.flush();
                this.f3667I[i3] = fVar.a();
                i3++;
            }
            m mVar = this.f3690i;
            AudioTrack audioTrack = mVar.c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.f3697r.pause();
            }
            if (o(this.f3697r)) {
                v vVar = this.f3691l;
                vVar.getClass();
                vVar.a(this.f3697r);
            }
            AudioTrack audioTrack2 = this.f3697r;
            this.f3697r = null;
            if (G.f575a < 21 && !this.f3677S) {
                this.f3678T = 0;
            }
            r rVar = this.f3695p;
            if (rVar != null) {
                this.f3696q = rVar;
                this.f3695p = null;
            }
            mVar.f3622l = 0L;
            mVar.w = 0;
            mVar.f3632v = 0;
            mVar.f3623m = 0L;
            mVar.f3610C = 0L;
            mVar.f3613F = 0L;
            mVar.k = false;
            mVar.c = null;
            mVar.f3618f = null;
            this.f3689h.close();
            new q(this, audioTrack2).start();
        }
        this.f3693n.c = null;
        this.f3692m.c = null;
    }

    public final int g(C1155y c1155y) {
        String str = c1155y.f20969l;
        int i3 = c1155y.f20955A;
        if (!"audio/raw".equals(str)) {
            if (!this.f3681X) {
                int i10 = G.f575a;
            }
            if (f(c1155y, this.f3683a) == null) {
                return 0;
            }
        } else {
            if (!G.p(i3)) {
                androidx.media3.common.d.t(33, i3, "Invalid PCM encoding: ", "DefaultAudioSink");
                return 0;
            }
            if (i3 != 2 && (!this.c || i3 != 4)) {
                return 1;
            }
        }
        return 2;
    }

    public final s h() {
        s sVar = this.f3699t;
        if (sVar != null) {
            return sVar;
        }
        ArrayDeque arrayDeque = this.j;
        return !arrayDeque.isEmpty() ? (s) arrayDeque.getLast() : this.f3700u;
    }

    public final long i() {
        r rVar = this.f3696q;
        return rVar.c == 0 ? this.f3702y / ((long) rVar.f3645b) : this.f3703z;
    }

    public final long j() {
        r rVar = this.f3696q;
        return rVar.c == 0 ? this.f3659A / ((long) rVar.f3646d) : this.f3660B;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x01c5 A[LOOP:0: B:92:0x01a3->B:100:0x01c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:103:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:104:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:106:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:113:0x0204  */
    /* JADX WARN: Code duplicated, block: B:114:0x0208  */
    /* JADX WARN: Code duplicated, block: B:117:0x021b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0227  */
    /* JADX WARN: Code duplicated, block: B:123:0x022d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0237 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x0239  */
    /* JADX WARN: Code duplicated, block: B:128:0x023d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0251  */
    /* JADX WARN: Code duplicated, block: B:133:0x0264  */
    /* JADX WARN: Code duplicated, block: B:134:0x0275  */
    /* JADX WARN: Code duplicated, block: B:136:0x0289  */
    /* JADX WARN: Code duplicated, block: B:138:0x0299  */
    /* JADX WARN: Code duplicated, block: B:141:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:143:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:144:0x02c1 A[PHI: r12
  0x02c1: PHI (r12v12 int) = 
  (r12v11 int)
  (r12v13 int)
  (r12v14 int)
  (r12v15 int)
  (r12v16 int)
  (r12v17 int)
  (r12v20 int)
  (r12v21 int)
  (r12v22 int)
  (r12v23 int)
 binds: [B:86:0x016b, B:143:0x02bf, B:142:0x02b8, B:135:0x0285, B:119:0x0223, B:113:0x0204, B:112:0x01f3, B:103:0x01d0, B:90:0x0195, B:89:0x017c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:149:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:152:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:153:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:155:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:160:0x0312  */
    /* JADX WARN: Code duplicated, block: B:163:0x0319  */
    /* JADX WARN: Code duplicated, block: B:165:0x032a  */
    /* JADX WARN: Code duplicated, block: B:170:0x033a  */
    /* JADX WARN: Code duplicated, block: B:171:0x0345  */
    /* JADX WARN: Code duplicated, block: B:173:0x0352  */
    /* JADX WARN: Code duplicated, block: B:175:0x035d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0363  */
    /* JADX WARN: Code duplicated, block: B:179:0x0372  */
    /* JADX WARN: Code duplicated, block: B:186:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x01c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00be  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:71:0x013b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0141  */
    /* JADX WARN: Code duplicated, block: B:76:0x0149  */
    /* JADX WARN: Code duplicated, block: B:77:0x014b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0157  */
    /* JADX WARN: Code duplicated, block: B:87:0x016e  */
    /* JADX WARN: Code duplicated, block: B:89:0x017c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0195  */
    /* JADX WARN: Code duplicated, block: B:91:0x0199  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b8  */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02c3, code lost:
    
        if (r12 == 0) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f2, code lost:
    
        if (r9.a() == 0) goto L12;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:136:0x0289, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean k(java.nio.ByteBuffer r26, final long r27, int r29) throws com.google.android.exoplayer2.audio.AudioSink$WriteException, com.google.android.exoplayer2.audio.AudioSink$InitializationException {
        /*
            Method dump skipped, instruction units count: 944
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N3.w.k(java.nio.ByteBuffer, long, int):boolean");
    }

    public final boolean l() {
        return n() && this.f3690i.b(j());
    }

    public final void m() throws AudioSink$InitializationException {
        this.f3689h.block();
        try {
            r rVar = this.f3696q;
            rVar.getClass();
            AudioTrack audioTrackA = rVar.a(this.V, this.f3698s, this.f3678T);
            this.f3697r = audioTrackA;
            if (o(audioTrackA)) {
                AudioTrack audioTrack = this.f3697r;
                if (this.f3691l == null) {
                    this.f3691l = new v(this);
                }
                v vVar = this.f3691l;
                final Handler handler = vVar.f3657a;
                Objects.requireNonNull(handler);
                audioTrack.registerStreamEventCallback(new Executor() { // from class: N3.t
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        handler.post(runnable);
                    }
                }, vVar.f3658b);
                AudioTrack audioTrack2 = this.f3697r;
                C1155y c1155y = this.f3696q.f3644a;
                audioTrack2.setOffloadDelayPadding(c1155y.f20956B, c1155y.f20957C);
            }
            this.f3678T = this.f3697r.getAudioSessionId();
            AudioTrack audioTrack3 = this.f3697r;
            r rVar2 = this.f3696q;
            boolean z10 = rVar2.c == 2;
            int i3 = rVar2.f3649g;
            int i10 = rVar2.f3646d;
            int i11 = rVar2.f3650h;
            m mVar = this.f3690i;
            mVar.c = audioTrack3;
            mVar.f3616d = i10;
            mVar.f3617e = i11;
            mVar.f3618f = new l(audioTrack3);
            mVar.f3619g = audioTrack3.getSampleRate();
            mVar.f3620h = z10 && G.f575a < 23 && (i3 == 5 || i3 == 6);
            boolean zP = G.p(i3);
            mVar.f3627q = zP;
            mVar.f3621i = zP ? (((long) (i11 / i10)) * 1000000) / ((long) mVar.f3619g) : -9223372036854775807L;
            mVar.f3629s = 0L;
            mVar.f3630t = 0L;
            mVar.f3631u = 0L;
            mVar.f3626p = false;
            mVar.x = -9223372036854775807L;
            mVar.f3633y = -9223372036854775807L;
            mVar.f3628r = 0L;
            mVar.f3625o = 0L;
            mVar.j = 1.0f;
            if (n()) {
                if (G.f575a >= 21) {
                    this.f3697r.setVolume(this.f3665G);
                } else {
                    AudioTrack audioTrack4 = this.f3697r;
                    float f10 = this.f3665G;
                    audioTrack4.setStereoVolume(f10, f10);
                }
            }
            this.f3679U.getClass();
            this.f3663E = true;
        } catch (AudioSink$InitializationException e10) {
            if (this.f3696q.c == 1) {
                this.f3681X = true;
            }
            org.bouncycastle.jcajce.util.a aVar = this.f3694o;
            if (aVar != null) {
                aVar.J(e10);
            }
            throw e10;
        }
    }

    public final boolean n() {
        return this.f3697r != null;
    }

    public final void p() {
        if (this.f3675Q) {
            return;
        }
        this.f3675Q = true;
        long j = j();
        m mVar = this.f3690i;
        mVar.f3634z = mVar.a();
        mVar.x = SystemClock.elapsedRealtime() * 1000;
        mVar.f3608A = j;
        this.f3697r.stop();
        this.x = 0;
    }

    public final void q(long j) throws AudioSink$WriteException {
        ByteBuffer byteBuffer;
        int length = this.f3666H.length;
        int i3 = length;
        while (i3 >= 0) {
            if (i3 > 0) {
                byteBuffer = this.f3667I[i3 - 1];
            } else {
                byteBuffer = this.f3668J;
                if (byteBuffer == null) {
                    byteBuffer = f.f3589a;
                }
            }
            if (i3 == length) {
                v(byteBuffer, j);
            } else {
                f fVar = this.f3666H[i3];
                if (i3 > this.f3673O) {
                    fVar.b(byteBuffer);
                }
                ByteBuffer byteBufferA = fVar.a();
                this.f3667I[i3] = byteBufferA;
                if (byteBufferA.hasRemaining()) {
                    i3++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i3--;
            }
        }
    }

    public final void r() {
        d();
        for (f fVar : this.f3687f) {
            fVar.reset();
        }
        for (f fVar2 : this.f3688g) {
            fVar2.reset();
        }
        this.f3676R = false;
        this.f3681X = false;
    }

    public final void s(O o3, boolean z10) {
        s sVarH = h();
        if (o3.equals(sVarH.f3652a) && z10 == sVarH.f3653b) {
            return;
        }
        s sVar = new s(o3, z10, -9223372036854775807L, -9223372036854775807L);
        if (n()) {
            this.f3699t = sVar;
        } else {
            this.f3700u = sVar;
        }
    }

    public final void t(O o3) {
        if (n()) {
            try {
                this.f3697r.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(o3.f20690a).setPitch(o3.f20691b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e10) {
                AbstractC0166a.w("DefaultAudioSink", "Failed to set playback params", e10);
            }
            o3 = new O(this.f3697r.getPlaybackParams().getSpeed(), this.f3697r.getPlaybackParams().getPitch());
            float f10 = o3.f20690a;
            m mVar = this.f3690i;
            mVar.j = f10;
            l lVar = mVar.f3618f;
            if (lVar != null) {
                lVar.a();
            }
        }
        this.f3701v = o3;
    }

    public final boolean u() {
        if (this.V || !"audio/raw".equals(this.f3696q.f3644a.f20969l)) {
            return false;
        }
        int i3 = this.f3696q.f3644a.f20955A;
        if (!this.c) {
            return true;
        }
        int i10 = G.f575a;
        return (i3 == 536870912 || i3 == 805306368 || i3 == 4) ? false : true;
    }

    public final void v(ByteBuffer byteBuffer, long j) throws AudioSink$WriteException {
        ByteBuffer byteBuffer2;
        int iWrite;
        int iWrite2;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer3 = this.f3670L;
            if (byteBuffer3 != null) {
                AbstractC0166a.e(byteBuffer3 == byteBuffer);
            } else {
                this.f3670L = byteBuffer;
                if (G.f575a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.f3671M;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.f3671M = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.f3671M, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.f3672N = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            int i3 = G.f575a;
            m mVar = this.f3690i;
            if (i3 < 21) {
                int iA = mVar.f3617e - ((int) (this.f3659A - (mVar.a() * ((long) mVar.f3616d))));
                if (iA > 0) {
                    iWrite = this.f3697r.write(this.f3671M, this.f3672N, Math.min(iRemaining2, iA));
                    if (iWrite > 0) {
                        this.f3672N += iWrite;
                        byteBuffer.position(byteBuffer.position() + iWrite);
                    }
                } else {
                    iWrite = 0;
                }
                byteBuffer2 = byteBuffer;
            } else if (this.V) {
                AbstractC0166a.i(j != -9223372036854775807L);
                AudioTrack audioTrack = this.f3697r;
                if (i3 >= 26) {
                    byteBuffer2 = byteBuffer;
                    iWrite2 = audioTrack.write(byteBuffer2, iRemaining2, 1, 1000 * j);
                } else {
                    byteBuffer2 = byteBuffer;
                    if (this.w == null) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                        this.w = byteBufferAllocate;
                        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
                        this.w.putInt(1431633921);
                    }
                    if (this.x == 0) {
                        this.w.putInt(4, iRemaining2);
                        this.w.putLong(8, j * 1000);
                        this.w.position(0);
                        this.x = iRemaining2;
                    }
                    int iRemaining3 = this.w.remaining();
                    if (iRemaining3 > 0) {
                        iWrite = audioTrack.write(this.w, iRemaining3, 1);
                        if (iWrite < 0) {
                            this.x = 0;
                        } else if (iWrite < iRemaining3) {
                            iWrite = 0;
                        }
                    }
                    iWrite2 = audioTrack.write(byteBuffer2, iRemaining2, 1);
                    if (iWrite2 < 0) {
                        this.x = 0;
                    } else {
                        this.x -= iWrite2;
                    }
                }
                iWrite = iWrite2;
            } else {
                byteBuffer2 = byteBuffer;
                iWrite = this.f3697r.write(byteBuffer2, iRemaining2, 1);
            }
            this.f3680W = SystemClock.elapsedRealtime();
            Gb.a aVar = this.f3693n;
            if (iWrite < 0) {
                boolean z10 = (i3 >= 24 && iWrite == -6) || iWrite == -32;
                if (z10 && this.f3696q.c == 1) {
                    this.f3681X = true;
                }
                AudioSink$WriteException audioSink$WriteException = new AudioSink$WriteException(iWrite, this.f3696q.f3644a, z10);
                org.bouncycastle.jcajce.util.a aVar2 = this.f3694o;
                if (aVar2 != null) {
                    aVar2.J(audioSink$WriteException);
                }
                if (audioSink$WriteException.isRecoverable) {
                    throw audioSink$WriteException;
                }
                aVar.x(audioSink$WriteException);
                return;
            }
            aVar.c = null;
            if (o(this.f3697r)) {
                long j2 = this.f3660B;
                if (j2 > 0) {
                    this.f3682Y = false;
                }
                if (this.f3676R && this.f3694o != null && iWrite < iRemaining2 && !this.f3682Y) {
                    long jC = AbstractC1137f.c(((j2 - mVar.a()) * 1000000) / ((long) mVar.f3619g));
                    C1148q c1148q = ((y) this.f3694o.f36565b).f3715P1;
                    if (c1148q != null && jC >= 2000) {
                        c1148q.f20859a.f20900F = true;
                    }
                }
            }
            int i10 = this.f3696q.c;
            if (i10 == 0) {
                this.f3659A += (long) iWrite;
            }
            if (iWrite == iRemaining2) {
                if (i10 != 0) {
                    AbstractC0166a.i(byteBuffer2 == this.f3668J);
                    this.f3660B += (long) (this.f3661C * this.f3669K);
                }
                this.f3670L = null;
            }
        }
    }
}
