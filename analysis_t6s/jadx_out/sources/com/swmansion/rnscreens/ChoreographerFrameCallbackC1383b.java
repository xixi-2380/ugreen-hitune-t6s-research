package com.swmansion.rnscreens;

import Y0.C0292s;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.View;
import androidx.fragment.app.RunnableC0927m;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.swmansion.rnscreens.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ChoreographerFrameCallbackC1383b implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26135b;

    public /* synthetic */ ChoreographerFrameCallbackC1383b(Object obj, int i3) {
        this.f26134a = i3;
        this.f26135b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:23:0x006d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:38:0x0138  */
    /* JADX WARN: Code duplicated, block: B:40:0x0145  */
    /* JADX WARN: Code duplicated, block: B:43:0x0161  */
    /* JADX WARN: Code duplicated, block: B:47:0x0175  */
    /* JADX WARN: Code duplicated, block: B:49:0x017b  */
    /* JADX WARN: Code duplicated, block: B:51:0x018f  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:56:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:57:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:58:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        long j2;
        long j3;
        int i3;
        float f10;
        p259v0.e eVar;
        boolean z10;
        long j9;
        long j10;
        ArrayList arrayList;
        ThreadLocal threadLocal;
        p259v0.a aVar;
        ArrayList arrayList2;
        int iIndexOf;
        Object obj;
        int i10;
        int size;
        long j11;
        long j12;
        int i11;
        p259v0.d dVar;
        Object obj2;
        float f11;
        Y0.t tVar;
        Y0.D d10;
        Y0.w wVar;
        Y0.x xVar;
        RunnableC0927m runnableC0927m;
        float f12;
        switch (this.f26134a) {
            case 0:
                C1384c c1384c = (C1384c) this.f26135b;
                c1384c.f26140c0 = false;
                c1384c.measure(View.MeasureSpec.makeMeasureSpec(c1384c.getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(c1384c.getHeight(), Integer.MIN_VALUE));
                c1384c.layout(c1384c.getLeft(), c1384c.getTop(), c1384c.getRight(), c1384c.getBottom());
                break;
            case 1:
                C1396o c1396o = (C1396o) this.f26135b;
                c1396o.f26197e = false;
                c1396o.measure(View.MeasureSpec.makeMeasureSpec(c1396o.getWidth(), Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(c1396o.getHeight(), Pow2.MAX_POW2));
                c1396o.layout(c1396o.getLeft(), c1396o.getTop(), c1396o.getRight(), c1396o.getBottom());
                break;
            default:
                p259v0.a aVar2 = (p259v0.a) ((com.ugreen.unisdk.h6magic.utlis.g) ((p082g1.c) this.f26135b).f30464a).f29948b;
                long jUptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList3 = aVar2.f37901b;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                boolean z11 = false;
                int i12 = 0;
                while (i12 < arrayList3.size()) {
                    p259v0.d dVar2 = (p259v0.d) arrayList3.get(i12);
                    if (dVar2 == null) {
                        j9 = jUptimeMillis;
                        j10 = jUptimeMillis2;
                        i3 = i12;
                    } else {
                        androidx.collection.D d11 = aVar2.f37900a;
                        Long l3 = (Long) d11.get(dVar2);
                        if (l3 == null) {
                            j2 = dVar2.f37917i;
                            if (j2 == 0) {
                                dVar2.f37917i = jUptimeMillis;
                                dVar2.b(dVar2.f37911b);
                                j9 = jUptimeMillis;
                                j10 = jUptimeMillis2;
                                i3 = i12;
                            } else {
                                j3 = jUptimeMillis - j2;
                                dVar2.f37917i = jUptimeMillis;
                                if (dVar2.f37921o) {
                                    f12 = dVar2.f37920n;
                                    if (f12 != Float.MAX_VALUE) {
                                        dVar2.f37919m.f37929i = f12;
                                        dVar2.f37920n = Float.MAX_VALUE;
                                    }
                                    dVar2.f37911b = (float) dVar2.f37919m.f37929i;
                                    dVar2.f37910a = CropImageView.DEFAULT_ASPECT_RATIO;
                                    dVar2.f37921o = z11;
                                    i3 = i12;
                                } else {
                                    if (dVar2.f37920n != Float.MAX_VALUE) {
                                        p259v0.e eVar2 = dVar2.f37919m;
                                        double d12 = eVar2.f37929i;
                                        i3 = i12;
                                        long j13 = j3 / 2;
                                        O4.f fVarB = eVar2.b(dVar2.f37911b, dVar2.f37910a, j13);
                                        p259v0.e eVar3 = dVar2.f37919m;
                                        eVar3.f37929i = dVar2.f37920n;
                                        dVar2.f37920n = Float.MAX_VALUE;
                                        O4.f fVarB2 = eVar3.b(fVarB.f3889a, fVarB.f3890b, j13);
                                        dVar2.f37911b = fVarB2.f3889a;
                                        dVar2.f37910a = fVarB2.f3890b;
                                    } else {
                                        i3 = i12;
                                        O4.f fVarB3 = dVar2.f37919m.b(dVar2.f37911b, dVar2.f37910a, j3);
                                        dVar2.f37911b = fVarB3.f3889a;
                                        dVar2.f37910a = fVarB3.f3890b;
                                    }
                                    float fMax = Math.max(dVar2.f37911b, dVar2.f37916h);
                                    dVar2.f37911b = fMax;
                                    float fMin = Math.min(fMax, dVar2.f37915g);
                                    dVar2.f37911b = fMin;
                                    f10 = dVar2.f37910a;
                                    eVar = dVar2.f37919m;
                                    eVar.getClass();
                                    if (Math.abs(f10) < eVar.f37925e) {
                                    }
                                    z10 = false;
                                    float fMin2 = Math.min(dVar2.f37911b, dVar2.f37915g);
                                    dVar2.f37911b = fMin2;
                                    float fMax2 = Math.max(fMin2, dVar2.f37916h);
                                    dVar2.f37911b = fMax2;
                                    dVar2.b(fMax2);
                                    if (z10) {
                                        arrayList = dVar2.k;
                                        dVar2.f37914f = false;
                                        threadLocal = p259v0.a.f37899f;
                                        if (threadLocal.get() == null) {
                                            threadLocal.set(new p259v0.a());
                                        }
                                        aVar = (p259v0.a) threadLocal.get();
                                        aVar.f37900a.remove(dVar2);
                                        arrayList2 = aVar.f37901b;
                                        iIndexOf = arrayList2.indexOf(dVar2);
                                        obj = null;
                                        if (iIndexOf >= 0) {
                                            arrayList2.set(iIndexOf, null);
                                            aVar.f37903e = true;
                                        }
                                        dVar2.f37917i = 0L;
                                        dVar2.c = false;
                                        i10 = 0;
                                        while (i10 < arrayList.size()) {
                                            if (arrayList.get(i10) != null) {
                                                C0292s c0292s = (C0292s) arrayList.get(i10);
                                                f11 = dVar2.f37911b;
                                                tVar = c0292s.f6013a;
                                                d10 = tVar.f6019g;
                                                wVar = Y0.w.f6022e1;
                                                if (f11 < 1.0f) {
                                                    long j14 = d10.x;
                                                    j11 = jUptimeMillis;
                                                    Y0.x xVarP = d10.P(0);
                                                    xVar = xVarP.f6045s;
                                                    obj2 = null;
                                                    xVarP.f6045s = null;
                                                    j12 = jUptimeMillis2;
                                                    i11 = i10;
                                                    dVar = dVar2;
                                                    d10.F(-1L, tVar.f6014a);
                                                    d10.F(j14, -1L);
                                                    tVar.f6014a = j14;
                                                    runnableC0927m = tVar.f6018f;
                                                    if (runnableC0927m != null) {
                                                        runnableC0927m.run();
                                                    }
                                                    d10.f6047u.clear();
                                                    if (xVar != null) {
                                                        xVar.y(xVar, wVar, true);
                                                    }
                                                } else {
                                                    j11 = jUptimeMillis;
                                                    j12 = jUptimeMillis2;
                                                    i11 = i10;
                                                    dVar = dVar2;
                                                    obj2 = obj;
                                                    d10.y(d10, wVar, false);
                                                }
                                                i10 = i11 + 1;
                                                dVar2 = dVar;
                                                obj = obj2;
                                                jUptimeMillis = j11;
                                                jUptimeMillis2 = j12;
                                            } else {
                                                j11 = jUptimeMillis;
                                                j12 = jUptimeMillis2;
                                                i11 = i10;
                                                dVar = dVar2;
                                                obj2 = obj;
                                            }
                                            i10 = i11 + 1;
                                            dVar2 = dVar;
                                            obj = obj2;
                                            jUptimeMillis = j11;
                                            jUptimeMillis2 = j12;
                                        }
                                        j9 = jUptimeMillis;
                                        j10 = jUptimeMillis2;
                                        for (size = arrayList.size() - 1; size >= 0; size--) {
                                            if (arrayList.get(size) == null) {
                                                arrayList.remove(size);
                                            }
                                        }
                                    } else {
                                        j9 = jUptimeMillis;
                                        j10 = jUptimeMillis2;
                                    }
                                }
                                z10 = true;
                                float fMin3 = Math.min(dVar2.f37911b, dVar2.f37915g);
                                dVar2.f37911b = fMin3;
                                float fMax3 = Math.max(fMin3, dVar2.f37916h);
                                dVar2.f37911b = fMax3;
                                dVar2.b(fMax3);
                                if (z10) {
                                    arrayList = dVar2.k;
                                    dVar2.f37914f = false;
                                    threadLocal = p259v0.a.f37899f;
                                    if (threadLocal.get() == null) {
                                        threadLocal.set(new p259v0.a());
                                    }
                                    aVar = (p259v0.a) threadLocal.get();
                                    aVar.f37900a.remove(dVar2);
                                    arrayList2 = aVar.f37901b;
                                    iIndexOf = arrayList2.indexOf(dVar2);
                                    obj = null;
                                    if (iIndexOf >= 0) {
                                        arrayList2.set(iIndexOf, null);
                                        aVar.f37903e = true;
                                    }
                                    dVar2.f37917i = 0L;
                                    dVar2.c = false;
                                    i10 = 0;
                                    while (i10 < arrayList.size()) {
                                        if (arrayList.get(i10) != null) {
                                            C0292s c0292s2 = (C0292s) arrayList.get(i10);
                                            f11 = dVar2.f37911b;
                                            tVar = c0292s2.f6013a;
                                            d10 = tVar.f6019g;
                                            wVar = Y0.w.f6022e1;
                                            if (f11 < 1.0f) {
                                                long j15 = d10.x;
                                                j11 = jUptimeMillis;
                                                Y0.x xVarP2 = d10.P(0);
                                                xVar = xVarP2.f6045s;
                                                obj2 = null;
                                                xVarP2.f6045s = null;
                                                j12 = jUptimeMillis2;
                                                i11 = i10;
                                                dVar = dVar2;
                                                d10.F(-1L, tVar.f6014a);
                                                d10.F(j15, -1L);
                                                tVar.f6014a = j15;
                                                runnableC0927m = tVar.f6018f;
                                                if (runnableC0927m != null) {
                                                    runnableC0927m.run();
                                                }
                                                d10.f6047u.clear();
                                                if (xVar != null) {
                                                    xVar.y(xVar, wVar, true);
                                                }
                                            } else {
                                                j11 = jUptimeMillis;
                                                j12 = jUptimeMillis2;
                                                i11 = i10;
                                                dVar = dVar2;
                                                obj2 = obj;
                                                d10.y(d10, wVar, false);
                                            }
                                            i10 = i11 + 1;
                                            dVar2 = dVar;
                                            obj = obj2;
                                            jUptimeMillis = j11;
                                            jUptimeMillis2 = j12;
                                        } else {
                                            j11 = jUptimeMillis;
                                            j12 = jUptimeMillis2;
                                            i11 = i10;
                                            dVar = dVar2;
                                            obj2 = obj;
                                        }
                                        i10 = i11 + 1;
                                        dVar2 = dVar;
                                        obj = obj2;
                                        jUptimeMillis = j11;
                                        jUptimeMillis2 = j12;
                                    }
                                    j9 = jUptimeMillis;
                                    j10 = jUptimeMillis2;
                                    while (size >= 0) {
                                        if (arrayList.get(size) == null) {
                                            arrayList.remove(size);
                                        }
                                    }
                                } else {
                                    j9 = jUptimeMillis;
                                    j10 = jUptimeMillis2;
                                }
                            }
                        } else if (l3.longValue() < jUptimeMillis2) {
                            d11.remove(dVar2);
                            j2 = dVar2.f37917i;
                            if (j2 == 0) {
                                dVar2.f37917i = jUptimeMillis;
                                dVar2.b(dVar2.f37911b);
                                j9 = jUptimeMillis;
                                j10 = jUptimeMillis2;
                                i3 = i12;
                            } else {
                                j3 = jUptimeMillis - j2;
                                dVar2.f37917i = jUptimeMillis;
                                if (dVar2.f37921o) {
                                    f12 = dVar2.f37920n;
                                    if (f12 != Float.MAX_VALUE) {
                                        dVar2.f37919m.f37929i = f12;
                                        dVar2.f37920n = Float.MAX_VALUE;
                                    }
                                    dVar2.f37911b = (float) dVar2.f37919m.f37929i;
                                    dVar2.f37910a = CropImageView.DEFAULT_ASPECT_RATIO;
                                    dVar2.f37921o = z11;
                                    i3 = i12;
                                } else {
                                    if (dVar2.f37920n != Float.MAX_VALUE) {
                                        p259v0.e eVar4 = dVar2.f37919m;
                                        double d13 = eVar4.f37929i;
                                        i3 = i12;
                                        long j16 = j3 / 2;
                                        O4.f fVarB4 = eVar4.b(dVar2.f37911b, dVar2.f37910a, j16);
                                        p259v0.e eVar5 = dVar2.f37919m;
                                        eVar5.f37929i = dVar2.f37920n;
                                        dVar2.f37920n = Float.MAX_VALUE;
                                        O4.f fVarB5 = eVar5.b(fVarB4.f3889a, fVarB4.f3890b, j16);
                                        dVar2.f37911b = fVarB5.f3889a;
                                        dVar2.f37910a = fVarB5.f3890b;
                                    } else {
                                        i3 = i12;
                                        O4.f fVarB6 = dVar2.f37919m.b(dVar2.f37911b, dVar2.f37910a, j3);
                                        dVar2.f37911b = fVarB6.f3889a;
                                        dVar2.f37910a = fVarB6.f3890b;
                                    }
                                    float fMax4 = Math.max(dVar2.f37911b, dVar2.f37916h);
                                    dVar2.f37911b = fMax4;
                                    float fMin4 = Math.min(fMax4, dVar2.f37915g);
                                    dVar2.f37911b = fMin4;
                                    f10 = dVar2.f37910a;
                                    eVar = dVar2.f37919m;
                                    eVar.getClass();
                                    if (Math.abs(f10) < eVar.f37925e || Math.abs(fMin4 - ((float) eVar.f37929i)) >= eVar.f37924d) {
                                        z10 = false;
                                    } else {
                                        dVar2.f37911b = (float) dVar2.f37919m.f37929i;
                                        dVar2.f37910a = CropImageView.DEFAULT_ASPECT_RATIO;
                                    }
                                    float fMin5 = Math.min(dVar2.f37911b, dVar2.f37915g);
                                    dVar2.f37911b = fMin5;
                                    float fMax5 = Math.max(fMin5, dVar2.f37916h);
                                    dVar2.f37911b = fMax5;
                                    dVar2.b(fMax5);
                                    if (z10) {
                                        arrayList = dVar2.k;
                                        dVar2.f37914f = false;
                                        threadLocal = p259v0.a.f37899f;
                                        if (threadLocal.get() == null) {
                                            threadLocal.set(new p259v0.a());
                                        }
                                        aVar = (p259v0.a) threadLocal.get();
                                        aVar.f37900a.remove(dVar2);
                                        arrayList2 = aVar.f37901b;
                                        iIndexOf = arrayList2.indexOf(dVar2);
                                        obj = null;
                                        if (iIndexOf >= 0) {
                                            arrayList2.set(iIndexOf, null);
                                            aVar.f37903e = true;
                                        }
                                        dVar2.f37917i = 0L;
                                        dVar2.c = false;
                                        i10 = 0;
                                        while (i10 < arrayList.size()) {
                                            if (arrayList.get(i10) != null) {
                                                C0292s c0292s3 = (C0292s) arrayList.get(i10);
                                                f11 = dVar2.f37911b;
                                                tVar = c0292s3.f6013a;
                                                d10 = tVar.f6019g;
                                                wVar = Y0.w.f6022e1;
                                                if (f11 < 1.0f) {
                                                    long j17 = d10.x;
                                                    j11 = jUptimeMillis;
                                                    Y0.x xVarP3 = d10.P(0);
                                                    xVar = xVarP3.f6045s;
                                                    obj2 = null;
                                                    xVarP3.f6045s = null;
                                                    j12 = jUptimeMillis2;
                                                    i11 = i10;
                                                    dVar = dVar2;
                                                    d10.F(-1L, tVar.f6014a);
                                                    d10.F(j17, -1L);
                                                    tVar.f6014a = j17;
                                                    runnableC0927m = tVar.f6018f;
                                                    if (runnableC0927m != null) {
                                                        runnableC0927m.run();
                                                    }
                                                    d10.f6047u.clear();
                                                    if (xVar != null) {
                                                        xVar.y(xVar, wVar, true);
                                                    }
                                                } else {
                                                    j11 = jUptimeMillis;
                                                    j12 = jUptimeMillis2;
                                                    i11 = i10;
                                                    dVar = dVar2;
                                                    obj2 = obj;
                                                    d10.y(d10, wVar, false);
                                                }
                                                i10 = i11 + 1;
                                                dVar2 = dVar;
                                                obj = obj2;
                                                jUptimeMillis = j11;
                                                jUptimeMillis2 = j12;
                                            } else {
                                                j11 = jUptimeMillis;
                                                j12 = jUptimeMillis2;
                                                i11 = i10;
                                                dVar = dVar2;
                                                obj2 = obj;
                                            }
                                            i10 = i11 + 1;
                                            dVar2 = dVar;
                                            obj = obj2;
                                            jUptimeMillis = j11;
                                            jUptimeMillis2 = j12;
                                        }
                                        j9 = jUptimeMillis;
                                        j10 = jUptimeMillis2;
                                        while (size >= 0) {
                                            if (arrayList.get(size) == null) {
                                                arrayList.remove(size);
                                            }
                                        }
                                    } else {
                                        j9 = jUptimeMillis;
                                        j10 = jUptimeMillis2;
                                    }
                                }
                                z10 = true;
                                float fMin6 = Math.min(dVar2.f37911b, dVar2.f37915g);
                                dVar2.f37911b = fMin6;
                                float fMax6 = Math.max(fMin6, dVar2.f37916h);
                                dVar2.f37911b = fMax6;
                                dVar2.b(fMax6);
                                if (z10) {
                                    arrayList = dVar2.k;
                                    dVar2.f37914f = false;
                                    threadLocal = p259v0.a.f37899f;
                                    if (threadLocal.get() == null) {
                                        threadLocal.set(new p259v0.a());
                                    }
                                    aVar = (p259v0.a) threadLocal.get();
                                    aVar.f37900a.remove(dVar2);
                                    arrayList2 = aVar.f37901b;
                                    iIndexOf = arrayList2.indexOf(dVar2);
                                    obj = null;
                                    if (iIndexOf >= 0) {
                                        arrayList2.set(iIndexOf, null);
                                        aVar.f37903e = true;
                                    }
                                    dVar2.f37917i = 0L;
                                    dVar2.c = false;
                                    i10 = 0;
                                    while (i10 < arrayList.size()) {
                                        if (arrayList.get(i10) != null) {
                                            C0292s c0292s4 = (C0292s) arrayList.get(i10);
                                            f11 = dVar2.f37911b;
                                            tVar = c0292s4.f6013a;
                                            d10 = tVar.f6019g;
                                            wVar = Y0.w.f6022e1;
                                            if (f11 < 1.0f) {
                                                long j18 = d10.x;
                                                j11 = jUptimeMillis;
                                                Y0.x xVarP4 = d10.P(0);
                                                xVar = xVarP4.f6045s;
                                                obj2 = null;
                                                xVarP4.f6045s = null;
                                                j12 = jUptimeMillis2;
                                                i11 = i10;
                                                dVar = dVar2;
                                                d10.F(-1L, tVar.f6014a);
                                                d10.F(j18, -1L);
                                                tVar.f6014a = j18;
                                                runnableC0927m = tVar.f6018f;
                                                if (runnableC0927m != null) {
                                                    runnableC0927m.run();
                                                }
                                                d10.f6047u.clear();
                                                if (xVar != null) {
                                                    xVar.y(xVar, wVar, true);
                                                }
                                            } else {
                                                j11 = jUptimeMillis;
                                                j12 = jUptimeMillis2;
                                                i11 = i10;
                                                dVar = dVar2;
                                                obj2 = obj;
                                                d10.y(d10, wVar, false);
                                            }
                                            i10 = i11 + 1;
                                            dVar2 = dVar;
                                            obj = obj2;
                                            jUptimeMillis = j11;
                                            jUptimeMillis2 = j12;
                                        } else {
                                            j11 = jUptimeMillis;
                                            j12 = jUptimeMillis2;
                                            i11 = i10;
                                            dVar = dVar2;
                                            obj2 = obj;
                                        }
                                        i10 = i11 + 1;
                                        dVar2 = dVar;
                                        obj = obj2;
                                        jUptimeMillis = j11;
                                        jUptimeMillis2 = j12;
                                    }
                                    j9 = jUptimeMillis;
                                    j10 = jUptimeMillis2;
                                    while (size >= 0) {
                                        if (arrayList.get(size) == null) {
                                            arrayList.remove(size);
                                        }
                                    }
                                } else {
                                    j9 = jUptimeMillis;
                                    j10 = jUptimeMillis2;
                                }
                            }
                        } else {
                            j9 = jUptimeMillis;
                            j10 = jUptimeMillis2;
                            i3 = i12;
                        }
                    }
                    i12 = i3 + 1;
                    jUptimeMillis = j9;
                    jUptimeMillis2 = j10;
                    z11 = false;
                }
                if (aVar2.f37903e) {
                    for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                        if (arrayList3.get(size2) == null) {
                            arrayList3.remove(size2);
                        }
                    }
                    aVar2.f37903e = false;
                }
                if (arrayList3.size() > 0) {
                    if (aVar2.f37902d == null) {
                        aVar2.f37902d = new p082g1.c(aVar2.c);
                    }
                    p082g1.c cVar = aVar2.f37902d;
                    ((Choreographer) cVar.f30465b).postFrameCallback((ChoreographerFrameCallbackC1383b) cVar.c);
                }
                break;
        }
    }
}
