package androidx.compose.ui.node;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.facebook.imagepipeline.memory.AshmemMemoryChunkPool;
import com.facebook.imagepipeline.memory.BufferMemoryChunkPool;
import com.facebook.imagepipeline.memory.NativeMemoryChunkPool;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class U implements p272wb.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11665a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11666b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f11667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f11668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f11669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f11670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f11671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f11672i;

    public U(p272wb.d transformer, RectF plotWithTickLabelsBounds, RectF plotBounds, List xTicks, List yTicks, p283xb.d style) {
        kotlin.jvm.internal.h.g(transformer, "transformer");
        kotlin.jvm.internal.h.g(plotWithTickLabelsBounds, "plotWithTickLabelsBounds");
        kotlin.jvm.internal.h.g(plotBounds, "plotBounds");
        kotlin.jvm.internal.h.g(xTicks, "xTicks");
        kotlin.jvm.internal.h.g(yTicks, "yTicks");
        kotlin.jvm.internal.h.g(style, "style");
        this.f11666b = transformer;
        this.c = plotWithTickLabelsBounds;
        this.f11667d = plotBounds;
        this.f11668e = xTicks;
        this.f11669f = yTicks;
        this.f11670g = style;
        this.f11671h = new Rect();
        this.f11672i = new Paint.FontMetrics();
    }

    public static final void a(U u3, androidx.compose.ui.o oVar, Y y6) {
        for (androidx.compose.ui.o oVar2 = oVar.f11760e; oVar2 != null; oVar2 = oVar2.f11760e) {
            if (oVar2 == W.f11673a) {
                B bP = ((B) u3.f11666b).p();
                y6.k = bP != null ? (r) bP.f11577z.c : null;
                u3.f11667d = y6;
                return;
            } else {
                if ((oVar2.c & 2) != 0) {
                    return;
                }
                oVar2.L0(y6);
            }
        }
    }

    public static androidx.compose.ui.o b(androidx.compose.ui.n nVar, androidx.compose.ui.o oVar) {
        androidx.compose.ui.o oVarA;
        if (nVar instanceof S) {
            oVarA = ((S) nVar).a();
            oVarA.c = E.m(oVarA);
        } else {
            C0771c c0771c = new C0771c();
            c0771c.c = E.k(nVar);
            c0771c.f11708n = nVar;
            c0771c.f11710p = new HashSet();
            oVarA = c0771c;
        }
        if (oVarA.f11766m) {
            throw new IllegalStateException("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        oVarA.f11764i = true;
        androidx.compose.ui.o oVar2 = oVar.f11761f;
        if (oVar2 != null) {
            oVar2.f11760e = oVarA;
            oVarA.f11761f = oVar2;
        }
        oVar.f11761f = oVarA;
        oVarA.f11760e = oVar;
        return oVarA;
    }

    public static androidx.compose.ui.o d(androidx.compose.ui.o oVar) {
        boolean z10 = oVar.f11766m;
        if (z10) {
            if (!z10) {
                throw new IllegalStateException("autoInvalidateRemovedNode called on unattached node");
            }
            E.h(oVar, -1, 2);
            oVar.K0();
            oVar.E0();
        }
        androidx.compose.ui.o oVar2 = oVar.f11761f;
        androidx.compose.ui.o oVar3 = oVar.f11760e;
        if (oVar2 != null) {
            oVar2.f11760e = oVar3;
            oVar.f11761f = null;
        }
        if (oVar3 != null) {
            oVar3.f11761f = oVar2;
            oVar.f11760e = null;
        }
        kotlin.jvm.internal.h.d(oVar3);
        return oVar3;
    }

    public static void l(androidx.compose.ui.n nVar, androidx.compose.ui.n nVar2, androidx.compose.ui.o oVar) {
        if ((nVar instanceof S) && (nVar2 instanceof S)) {
            V v3 = W.f11673a;
            kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((S) nVar2).b(oVar);
            if (oVar.f11766m) {
                E.j(oVar);
                return;
            } else {
                oVar.j = true;
                return;
            }
        }
        if (!(oVar instanceof C0771c)) {
            throw new IllegalStateException("Unknown Modifier.Node type");
        }
        C0771c c0771c = (C0771c) oVar;
        if (c0771c.f11766m) {
            c0771c.O0();
        }
        c0771c.f11708n = nVar2;
        c0771c.c = E.k(nVar2);
        if (c0771c.f11766m) {
            c0771c.M0(false);
        }
        if (oVar.f11766m) {
            E.j(oVar);
        } else {
            oVar.j = true;
        }
    }

    @Override // p272wb.e
    public void c(Canvas canvas) {
        RectF rectF = (RectF) this.f11667d;
        List<p272wb.f> list = (List) this.f11668e;
        p283xb.d dVar = (p283xb.d) this.f11670g;
        RectF rectF2 = (RectF) this.c;
        p272wb.d dVar2 = (p272wb.d) this.f11666b;
        List<p272wb.f> list2 = (List) this.f11669f;
        for (p272wb.f fVar : list2) {
            float fA = dVar2.f38248b.a(Float.valueOf(fVar.f38249a));
            if (fVar.f38252e) {
                canvas.drawLine(rectF2.left + dVar.f38476f, fA, rectF2.right, fA, fVar.c ? dVar.f38473b : dVar.f38472a);
            }
        }
        for (p272wb.f fVar2 : list) {
            float fA2 = dVar2.f38247a.a(Float.valueOf(fVar2.f38249a));
            if (fVar2.f38252e) {
                canvas.drawLine(fA2, rectF2.top + io.mimi.sdk.ux.util.f.b(2), fA2, rectF.bottom, fVar2.c ? dVar.f38473b : dVar.f38472a);
            }
        }
        Paint.FontMetrics fontMetrics = (Paint.FontMetrics) this.f11672i;
        Rect rect = (Rect) this.f11671h;
        for (p272wb.f fVar3 : list2) {
            float f10 = fVar3.f38249a;
            String str = fVar3.f38250b;
            float fA3 = dVar2.f38248b.a(Float.valueOf(f10));
            Rect rect2 = new Rect();
            dVar.f38472a.getTextBounds(str, 0, str.length(), rect2);
            if (fVar3.f38251d) {
                dVar.c.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(str, rectF2.left + io.mimi.sdk.ux.util.f.b(24), fA3 + rect2.height(), dVar.c);
            }
        }
        for (p272wb.f fVar4 : list) {
            float f11 = fVar4.f38249a;
            String str2 = fVar4.f38250b;
            float fA4 = dVar2.f38247a.a(Float.valueOf(f11));
            float f12 = fVar4.f38249a;
            if (f12 == 250.0f) {
                fA4 += io.mimi.sdk.ux.util.f.b(24);
            } else if (f12 == 1500.0f) {
                kotlin.jvm.internal.h.g(rect, "<this>");
                fA4 += (rect.width() + 2.0f) / 2.0f;
            }
            Paint paint = dVar.c;
            paint.getTextBounds(str2, 0, str2.length(), rect);
            paint.getFontMetrics(fontMetrics);
            float f13 = rectF.bottom + dVar.f38475e;
            kotlin.jvm.internal.h.g(fontMetrics, "<this>");
            canvas.drawText(str2, fA4, (-fontMetrics.top) + f13, paint);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x006b  */
    public b3.e e() {
        b3.t tVar = (b3.t) this.f11666b;
        b3.s sVar = tVar.f13831b;
        w2.c cVar = tVar.f13832d;
        if (((b3.e) this.f11667d) == null) {
            String str = tVar.f13837i;
            switch (str.hashCode()) {
                case -1868884870:
                    if (!str.equals("legacy_default_params")) {
                        this.f11667d = new b3.h(cVar, tVar.f13830a, sVar);
                    } else {
                        this.f11667d = new b3.h(cVar, b3.j.a(), sVar);
                    }
                    break;
                case -1106578487:
                    str.equals("legacy");
                    this.f11667d = new b3.h(cVar, tVar.f13830a, sVar);
                    break;
                case -404562712:
                    if (!str.equals("experimental")) {
                        this.f11667d = new b3.h(cVar, tVar.f13830a, sVar);
                    } else {
                        this.f11667d = new C4.D(tVar.j, b3.s.o());
                    }
                    break;
                case -402149703:
                    if (!str.equals("dummy_with_tracking")) {
                        this.f11667d = new b3.h(cVar, tVar.f13830a, sVar);
                    } else {
                        this.f11667d = new p056e1.h(18);
                    }
                    break;
                case 95945896:
                    if (!str.equals("dummy")) {
                        this.f11667d = new b3.h(cVar, tVar.f13830a, sVar);
                    } else {
                        this.f11667d = new b3.l();
                    }
                    break;
                default:
                    this.f11667d = new b3.h(cVar, tVar.f13830a, sVar);
                    break;
            }
        }
        return (b3.e) this.f11667d;
    }

    public X1.b f(int i3) {
        b3.p pVar;
        if (((X1.b) this.f11670g) == null) {
            b3.t tVar = (b3.t) this.f11666b;
            b3.s sVar = tVar.f13834f;
            b3.u uVar = tVar.f13833e;
            w2.c cVar = tVar.f13832d;
            if (i3 == 0) {
                if (((b3.p) this.f11669f) == null) {
                    try {
                        this.f11669f = (b3.p) NativeMemoryChunkPool.class.getConstructor(w2.b.class, b3.u.class, b3.v.class).newInstance(cVar, uVar, sVar);
                    } catch (ClassNotFoundException e10) {
                        p252u2.a.g("PoolFactory", "", e10);
                        this.f11669f = null;
                    } catch (IllegalAccessException e11) {
                        p252u2.a.g("PoolFactory", "", e11);
                        this.f11669f = null;
                    } catch (InstantiationException e12) {
                        p252u2.a.g("PoolFactory", "", e12);
                        this.f11669f = null;
                    } catch (NoSuchMethodException e13) {
                        p252u2.a.g("PoolFactory", "", e13);
                        this.f11669f = null;
                    } catch (InvocationTargetException e14) {
                        p252u2.a.g("PoolFactory", "", e14);
                        this.f11669f = null;
                    }
                }
                pVar = (b3.p) this.f11669f;
            } else if (i3 == 1) {
                if (((b3.p) this.f11668e) == null) {
                    try {
                        this.f11668e = (b3.p) BufferMemoryChunkPool.class.getConstructor(w2.b.class, b3.u.class, b3.v.class).newInstance(cVar, uVar, sVar);
                    } catch (ClassNotFoundException unused) {
                        this.f11668e = null;
                    } catch (IllegalAccessException unused2) {
                        this.f11668e = null;
                    } catch (InstantiationException unused3) {
                        this.f11668e = null;
                    } catch (NoSuchMethodException unused4) {
                        this.f11668e = null;
                    } catch (InvocationTargetException unused5) {
                        this.f11668e = null;
                    }
                }
                pVar = (b3.p) this.f11668e;
            } else {
                if (i3 != 2) {
                    throw new IllegalArgumentException("Invalid MemoryChunkType");
                }
                if (((b3.p) this.c) == null) {
                    try {
                        this.c = (b3.p) AshmemMemoryChunkPool.class.getConstructor(w2.b.class, b3.u.class, b3.v.class).newInstance(cVar, uVar, sVar);
                    } catch (ClassNotFoundException unused6) {
                        this.c = null;
                    } catch (IllegalAccessException unused7) {
                        this.c = null;
                    } catch (InstantiationException unused8) {
                        this.c = null;
                    } catch (NoSuchMethodException unused9) {
                        this.c = null;
                    } catch (InvocationTargetException unused10) {
                        this.c = null;
                    }
                }
                pVar = (b3.p) this.c;
            }
            p242t2.g.d(pVar, "failed to get pool for chunk type: " + i3);
            this.f11670g = new X1.b(pVar, g());
        }
        return (X1.b) this.f11670g;
    }

    public A.n g() {
        if (((A.n) this.f11671h) == null) {
            if (((b3.n) this.f11672i) == null) {
                b3.t tVar = (b3.t) this.f11666b;
                this.f11672i = new b3.n(tVar.f13832d, tVar.f13835g, tVar.f13836h);
            }
            this.f11671h = new A.n((b3.n) this.f11672i);
        }
        return (A.n) this.f11671h;
    }

    public boolean h(int i3) {
        return (i3 & ((androidx.compose.ui.o) this.f11669f).f11759d) != 0;
    }

    public void i() {
        for (androidx.compose.ui.o oVar = (androidx.compose.ui.o) this.f11669f; oVar != null; oVar = oVar.f11761f) {
            oVar.J0();
            if (oVar.f11764i) {
                E.g(oVar);
            }
            if (oVar.j) {
                E.j(oVar);
            }
            oVar.f11764i = false;
            oVar.j = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:158:0x0137 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:39:0x0100 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x0113  */
    /* JADX WARN: Code duplicated, block: B:47:0x011d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0135  */
    /* JADX WARN: Code duplicated, block: B:74:0x0185  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:76:0x018d
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public void j(int r32, androidx.compose.runtime.collection.d r33, androidx.compose.runtime.collection.d r34, androidx.compose.ui.o r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 843
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.U.j(int, androidx.compose.runtime.collection.d, androidx.compose.runtime.collection.d, androidx.compose.ui.o, boolean):void");
    }

    public void k() {
        C0790w c0790w;
        d0 d0Var;
        B b10 = (B) this.f11666b;
        Y y6 = (r) this.c;
        for (androidx.compose.ui.o oVar = ((m0) this.f11668e).f11760e; oVar != null; oVar = oVar.f11760e) {
            InterfaceC0788u interfaceC0788uF = E.f(oVar);
            if (interfaceC0788uF != null) {
                Y y10 = oVar.f11763h;
                if (y10 != null) {
                    c0790w = (C0790w) y10;
                    InterfaceC0788u interfaceC0788u = c0790w.f11754I;
                    c0790w.f11754I = interfaceC0788uF;
                    if (interfaceC0788u != oVar && (d0Var = c0790w.f11681A) != null) {
                        d0Var.invalidate();
                    }
                } else {
                    c0790w = new C0790w(b10, interfaceC0788uF);
                    oVar.L0(c0790w);
                }
                y6.k = c0790w;
                c0790w.j = y6;
                y6 = c0790w;
            } else {
                oVar.L0(y6);
            }
        }
        B bP = b10.p();
        y6.k = bP != null ? (r) bP.f11577z.c : null;
        this.f11667d = y6;
    }

    public String toString() {
        switch (this.f11665a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("[");
                androidx.compose.ui.o oVar = (androidx.compose.ui.o) this.f11669f;
                m0 m0Var = (m0) this.f11668e;
                if (oVar == m0Var) {
                    sb2.append("]");
                } else {
                    while (oVar != null && oVar != m0Var) {
                        sb2.append(String.valueOf(oVar));
                        if (oVar.f11761f == m0Var) {
                            sb2.append("]");
                        } else {
                            sb2.append(",");
                            oVar = oVar.f11761f;
                        }
                    }
                }
                String string = sb2.toString();
                kotlin.jvm.internal.h.f(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            default:
                return super.toString();
        }
    }

    public U(B b10) {
        this.f11666b = b10;
        r rVar = new r(b10);
        this.c = rVar;
        this.f11667d = rVar;
        m0 m0Var = rVar.f11745I;
        this.f11668e = m0Var;
        this.f11669f = m0Var;
    }

    public U(b3.t tVar) {
        this.f11666b = tVar;
    }
}
