package com.google.android.exoplayer2;

import C4.AbstractC0166a;
import C4.C0168c;
import C4.C0172g;
import N3.C0237b;
import android.content.Context;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.util.SparseBooleanArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d0 extends Ac.c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final boolean f20754A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f20755B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public P3.a f20756C;
    public final AbstractC1135d[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0168c f20757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1146o f20758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArraySet f20759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CopyOnWriteArraySet f20760g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArraySet f20761h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArraySet f20762i;
    public final CopyOnWriteArraySet j;
    public final M3.b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Z1.p f20763l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C1134c f20764m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final e0 f20765n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.g f20766o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.m f20767p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f20768q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AudioTrack f20769r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object f20770s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Surface f20771t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f20772u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f20773v;
    public final int w;
    public final float x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f20774y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public List f20775z;

    public d0(a0 a0Var) {
        super(9);
        C0168c c0168c = new C0168c();
        this.f20757d = c0168c;
        try {
            Context context = a0Var.f20723a;
            Context applicationContext = context.getApplicationContext();
            M3.b bVar = a0Var.f20728g;
            this.k = bVar;
            C0237b c0237b = a0Var.f20730i;
            int i3 = a0Var.j;
            this.f20774y = false;
            this.f20768q = a0Var.f20734o;
            b0 b0Var = new b0(this);
            c0 c0Var = new c0();
            this.f20759f = new CopyOnWriteArraySet();
            this.f20760g = new CopyOnWriteArraySet();
            this.f20761h = new CopyOnWriteArraySet();
            this.f20762i = new CopyOnWriteArraySet();
            this.j = new CopyOnWriteArraySet();
            Handler handler = new Handler(a0Var.f20729h);
            AbstractC1135d[] abstractC1135dArrA = a0Var.f20724b.a(handler, b0Var, b0Var, b0Var, b0Var);
            this.c = abstractC1135dArrA;
            this.x = 1.0f;
            if (C4.G.f575a < 21) {
                AudioTrack audioTrack = this.f20769r;
                if (audioTrack != null && audioTrack.getAudioSessionId() != 0) {
                    this.f20769r.release();
                    this.f20769r = null;
                }
                if (this.f20769r == null) {
                    this.f20769r = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
                }
                this.w = this.f20769r.getAudioSessionId();
            } else {
                UUID uuid = AbstractC1137f.f20783a;
                AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
                this.w = audioManager == null ? -1 : audioManager.generateAudioSessionId();
            }
            this.f20775z = Collections.EMPTY_LIST;
            this.f20754A = true;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {20, 21, 22, 23, 24, 25, 26, 27};
            for (int i10 = 0; i10 < 8; i10++) {
                int i11 = iArr[i10];
                AbstractC0166a.i(!false);
                sparseBooleanArray.append(i11, true);
            }
            AbstractC0166a.i(!false);
            C1146o c1146o = new C1146o(abstractC1135dArrA, a0Var.f20725d, a0Var.f20726e, a0Var.f20727f, bVar, a0Var.k, a0Var.f20731l, a0Var.f20732m, a0Var.f20733n, a0Var.c, a0Var.f20729h, this, new Q(new C0172g(sparseBooleanArray)));
            this.f20758e = c1146o;
            c1146o.E1(b0Var);
            c1146o.f20844i.add(b0Var);
            Z1.p pVar = new Z1.p(context, handler, b0Var);
            this.f20763l = pVar;
            pVar.h();
            this.f20764m = new C1134c(context, handler, b0Var);
            e0 e0Var = new e0(context, handler, b0Var);
            this.f20765n = e0Var;
            c0237b.getClass();
            int i12 = C4.G.f575a;
            e0Var.c(3);
            int i13 = 16;
            com.facebook.imagepipeline.cache.g gVar = new com.facebook.imagepipeline.cache.g(i13);
            this.f20766o = gVar;
            com.facebook.imagepipeline.cache.m mVar = new com.facebook.imagepipeline.cache.m(i13);
            this.f20767p = mVar;
            this.f20756C = new P3.a(e0Var.a(), e0Var.f20778d.getStreamMaxVolume(e0Var.f20780f));
            H1(1, 102, Integer.valueOf(this.w));
            H1(2, 102, Integer.valueOf(this.w));
            H1(1, 3, c0237b);
            H1(2, 4, Integer.valueOf(i3));
            H1(1, 101, Boolean.valueOf(this.f20774y));
            H1(2, 6, c0Var);
            H1(6, 7, c0Var);
            c0168c.c();
        } catch (Throwable th) {
            this.f20757d.c();
            throw th;
        }
    }

    public static void E1(d0 d0Var, int i3, int i10) {
        if (i3 == d0Var.f20772u && i10 == d0Var.f20773v) {
            return;
        }
        d0Var.f20772u = i3;
        d0Var.f20773v = i10;
        d0Var.k.l(i3, i10);
        Iterator it = d0Var.f20759f.iterator();
        while (it.hasNext()) {
            ((T) it.next()).l(i3, i10);
        }
    }

    public static void F1(d0 d0Var) {
        com.facebook.imagepipeline.cache.m mVar = d0Var.f20767p;
        com.facebook.imagepipeline.cache.g gVar = d0Var.f20766o;
        d0Var.L1();
        C1146o c1146o = d0Var.f20758e;
        int i3 = c1146o.f20856y.f20676e;
        if (i3 != 1) {
            if (i3 == 2 || i3 == 3) {
                d0Var.L1();
                boolean z10 = c1146o.f20856y.f20685p;
                d0Var.L1();
                boolean z11 = c1146o.f20856y.f20681l;
                gVar.getClass();
                d0Var.L1();
                boolean z12 = c1146o.f20856y.f20681l;
                mVar.getClass();
                return;
            }
            if (i3 != 4) {
                throw new IllegalStateException();
            }
        }
        gVar.getClass();
        mVar.getClass();
    }

    public final void G1() {
        L1();
        L1();
        C1146o c1146o = this.f20758e;
        boolean z10 = c1146o.f20856y.f20681l;
        int iC = this.f20764m.c(2, z10);
        K1(iC, (!z10 || iC == 1) ? 1 : 2, z10);
        N n6 = c1146o.f20856y;
        if (n6.f20676e != 1) {
            return;
        }
        N nE = n6.e(null);
        N nF = nE.f(nE.f20673a.o() ? 4 : 2);
        c1146o.f20851r++;
        C4.C c = c1146o.f20842g.f20913g;
        c.getClass();
        C4.B b10 = C4.C.b();
        b10.f563a = c.f565a.obtainMessage(0);
        b10.b();
        c1146o.L1(nF, 1, 1, false, 5, -9223372036854775807L);
    }

    public final void H1(int i3, int i10, Object obj) {
        for (AbstractC1135d abstractC1135d : this.c) {
            if (abstractC1135d.f20746a == i3) {
                C1146o c1146o = this.f20758e;
                W w = new W(c1146o.f20842g, abstractC1135d, c1146o.f20856y.f20673a, c1146o.i1(), c1146o.f20849p, c1146o.f20842g.f20915i);
                AbstractC0166a.i(!w.f20707g);
                w.f20704d = i10;
                AbstractC0166a.i(!w.f20707g);
                w.f20705e = obj;
                w.c();
            }
        }
    }

    public final void I1(Surface surface) {
        C1146o c1146o;
        ArrayList arrayList = new ArrayList();
        AbstractC1135d[] abstractC1135dArr = this.c;
        int length = abstractC1135dArr.length;
        boolean z10 = false;
        int i3 = 0;
        while (true) {
            c1146o = this.f20758e;
            if (i3 >= length) {
                break;
            }
            AbstractC1135d abstractC1135d = abstractC1135dArr[i3];
            if (abstractC1135d.f20746a == 2) {
                W w = new W(c1146o.f20842g, abstractC1135d, c1146o.f20856y.f20673a, c1146o.i1(), c1146o.f20849p, c1146o.f20842g.f20915i);
                AbstractC0166a.i(!w.f20707g);
                w.f20704d = 1;
                AbstractC0166a.i(!w.f20707g);
                w.f20705e = surface;
                w.c();
                arrayList.add(w);
            }
            i3++;
        }
        Object obj = this.f20770s;
        if (obj != null && obj != surface) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((W) it.next()).a(this.f20768q);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z10 = true;
            }
            Object obj2 = this.f20770s;
            Surface surface2 = this.f20771t;
            if (obj2 == surface2) {
                surface2.release();
                this.f20771t = null;
            }
        }
        this.f20770s = surface;
        if (z10) {
            c1146o.J1(ExoPlaybackException.createForUnexpected(new ExoTimeoutException(3), 1003));
        }
    }

    public final void J1() {
        L1();
        L1();
        C1146o c1146o = this.f20758e;
        this.f20764m.c(1, c1146o.f20856y.f20681l);
        c1146o.J1(null);
        this.f20775z = Collections.EMPTY_LIST;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void K1(int i3, int i10, boolean z10) {
        int i11 = 0;
        ?? r13 = (!z10 || i3 == -1) ? 0 : 1;
        if (r13 != 0 && i3 != 1) {
            i11 = 1;
        }
        C1146o c1146o = this.f20758e;
        N n6 = c1146o.f20856y;
        if (n6.f20681l == r13 && n6.f20682m == i11) {
            return;
        }
        c1146o.f20851r++;
        N nD = n6.d(i11, r13);
        C4.C c = c1146o.f20842g.f20913g;
        c.getClass();
        C4.B b10 = C4.C.b();
        b10.f563a = c.f565a.obtainMessage(1, r13, i11);
        b10.b();
        c1146o.L1(nD, 0, i10, false, 5, -9223372036854775807L);
    }

    public final void L1() {
        C0168c c0168c = this.f20757d;
        synchronized (c0168c) {
            boolean z10 = false;
            while (!c0168c.f591a) {
                try {
                    c0168c.wait();
                } catch (InterruptedException unused) {
                    z10 = true;
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
        }
        if (Thread.currentThread() != this.f20758e.f20847n.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = this.f20758e.f20847n.getThread().getName();
            int i3 = C4.G.f575a;
            Locale locale = Locale.US;
            String strI = androidx.media3.common.d.i("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread");
            if (this.f20754A) {
                throw new IllegalStateException(strI);
            }
            AbstractC0166a.w("SimpleExoPlayer", strI, this.f20755B ? null : new IllegalStateException());
            this.f20755B = true;
        }
    }

    @Override // Ac.c
    public final long b1() {
        L1();
        return this.f20758e.b1();
    }

    @Override // Ac.c
    public final int d1() {
        L1();
        return this.f20758e.d1();
    }

    @Override // Ac.c
    public final int e1() {
        L1();
        return this.f20758e.e1();
    }

    @Override // Ac.c
    public final int f1() {
        L1();
        return this.f20758e.f1();
    }

    @Override // Ac.c
    public final long g1() {
        L1();
        return this.f20758e.g1();
    }

    @Override // Ac.c
    public final i0 h1() {
        L1();
        return this.f20758e.f20856y.f20673a;
    }

    @Override // Ac.c
    public final int i1() {
        L1();
        return this.f20758e.i1();
    }

    @Override // Ac.c
    public final int k1() {
        L1();
        return this.f20758e.f20850q;
    }

    @Override // Ac.c
    public final void l1() {
        L1();
        this.f20758e.getClass();
    }

    @Override // Ac.c
    public final long n1() {
        L1();
        return this.f20758e.n1();
    }

    @Override // Ac.c
    public final boolean s1() {
        L1();
        return this.f20758e.s1();
    }
}
