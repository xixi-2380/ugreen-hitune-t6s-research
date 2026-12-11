package androidx.compose.runtime;

import B4.C0165e;
import android.os.Trace;
import android.util.SparseArray;
import androidx.compose.runtime.changelist.C0665a;
import androidx.compose.runtime.changelist.C0666b;
import androidx.compose.runtime.changelist.C0667c;
import androidx.compose.runtime.changelist.C0669e;
import androidx.compose.runtime.changelist.C0670f;
import com.google.android.exoplayer2.AbstractC1141j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: renamed from: androidx.compose.runtime.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0691n implements InterfaceC0683j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f10783A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f10784B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final C0689m f10785C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final P0 f10786D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f10787E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public y0 f10788F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public z0 f10789G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public B0 f10790H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f10791I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public InterfaceC0688l0 f10792J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public C0665a f10793K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final C0666b f10794L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C0661b f10795M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public C0667c f10796N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f10797O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f10798P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.node.o0 f10799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0695p f10800b;
    public final z0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.collection.v f10801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0665a f10802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0665a f10803f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0700s f10804g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0686k0 f10806i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10807l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f10809n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.collection.n f10810o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f10811p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f10812q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public org.bouncycastle.jcajce.util.a f10816u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f10817v;
    public boolean x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f10819z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final P0 f10805h = new P0(0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.internal.k f10808m = new androidx.compose.foundation.text2.input.internal.k();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f10813r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.internal.k f10814s = new androidx.compose.foundation.text2.input.internal.k();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public InterfaceC0688l0 f10815t = androidx.compose.runtime.internal.f.f10763f;
    public final androidx.compose.foundation.text2.input.internal.k w = new androidx.compose.foundation.text2.input.internal.k();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f10818y = -1;

    public C0691n(androidx.compose.ui.node.o0 o0Var, AbstractC0695p abstractC0695p, z0 z0Var, androidx.collection.v vVar, C0665a c0665a, C0665a c0665a2, C0700s c0700s) {
        this.f10799a = o0Var;
        this.f10800b = abstractC0695p;
        this.c = z0Var;
        this.f10801d = vVar;
        this.f10802e = c0665a;
        this.f10803f = c0665a2;
        this.f10804g = c0700s;
        this.f10784B = abstractC0695p.e() || abstractC0695p.c();
        this.f10785C = new C0689m(this, 0);
        this.f10786D = new P0(0);
        y0 y0VarD = z0Var.d();
        y0VarD.c();
        this.f10788F = y0VarD;
        z0 z0Var2 = new z0();
        if (abstractC0695p.e()) {
            z0Var2.b();
        }
        if (abstractC0695p.c()) {
            z0Var2.j = new androidx.collection.p();
        }
        this.f10789G = z0Var2;
        B0 b0E = z0Var2.e();
        b0E.e(true);
        this.f10790H = b0E;
        this.f10794L = new C0666b(this, c0665a);
        y0 y0VarD2 = this.f10789G.d();
        try {
            C0661b c0661bA = y0VarD2.a(0);
            y0VarD2.c();
            this.f10795M = c0661bA;
            this.f10796N = new C0667c();
        } catch (Throwable th) {
            y0VarD2.c();
            throw th;
        }
    }

    public static final int K(C0691n c0691n, int i3, boolean z10, int i10) {
        y0 y0Var = c0691n.f10788F;
        C0666b c0666b = c0691n.f10794L;
        int[] iArr = y0Var.f10995b;
        int i11 = i3 * 5;
        if ((iArr[i11 + 1] & 134217728) != 0) {
            int i12 = iArr[i11];
            Object objJ = y0Var.j(i3, iArr);
            if (i12 == 206 && kotlin.jvm.internal.h.b(objJ, C0663c.f10680e)) {
                Object objG = y0Var.g(i3, 0);
                C0685k c0685k = objG instanceof C0685k ? (C0685k) objG : null;
                if (c0685k != null) {
                    for (C0691n c0691n2 : c0685k.f10768a.f10777e) {
                        C0666b c0666b2 = c0691n2.f10794L;
                        z0 z0Var = c0691n2.c;
                        if (z0Var.f11006b > 0 && C0663c.h(0, z0Var.f11005a)) {
                            C0665a c0665a = new C0665a();
                            c0691n2.f10793K = c0665a;
                            y0 y0VarD = z0Var.d();
                            try {
                                c0691n2.f10788F = y0VarD;
                                C0665a c0665a2 = c0666b2.f10700b;
                                try {
                                    c0666b2.f10700b = c0665a;
                                    K(c0691n2, 0, false, 0);
                                    c0666b2.c();
                                    c0666b2.b();
                                    if (c0666b2.c) {
                                        c0666b2.f10700b.f10698a.i(androidx.compose.runtime.changelist.w.c);
                                        if (c0666b2.c) {
                                            c0666b2.d(false);
                                            c0666b2.d(false);
                                            c0666b2.f10700b.f10698a.i(androidx.compose.runtime.changelist.i.c);
                                            c0666b2.c = false;
                                        }
                                    }
                                    c0666b2.f10700b = c0665a2;
                                    y0VarD.c();
                                } catch (Throwable th) {
                                    c0666b2.f10700b = c0665a2;
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                y0VarD.c();
                                throw th2;
                            }
                        }
                        c0691n.f10800b.m(c0691n2.f10804g);
                    }
                }
                return C0663c.o(i3, iArr);
            }
            if (!C0663c.m(i3, iArr)) {
                return C0663c.o(i3, iArr);
            }
        } else if (C0663c.h(i3, iArr)) {
            int i13 = iArr[i11 + 3] + i3;
            int iK = 0;
            for (int i14 = i3 + 1; i14 < i13; i14 += iArr[(i14 * 5) + 3]) {
                boolean zM = C0663c.m(i14, iArr);
                if (zM) {
                    c0666b.c();
                    Object objI = y0Var.i(i14);
                    c0666b.c();
                    c0666b.f10705h.f10663b.add(objI);
                }
                iK += K(c0691n, i14, zM || z10, zM ? 0 : i10 + iK);
                if (zM) {
                    c0666b.c();
                    c0666b.a();
                }
            }
            if (!C0663c.m(i3, iArr)) {
                return iK;
            }
        } else if (!C0663c.m(i3, iArr)) {
            return C0663c.o(i3, iArr);
        }
        return 1;
    }

    public final void A() {
        kotlin.jvm.internal.h.e(null, "null cannot be cast to non-null type androidx.compose.runtime.MovableContent<kotlin.Any?>");
        throw null;
    }

    public final void B(ArrayList arrayList) {
        C0665a c0665a = this.f10803f;
        C0666b c0666b = this.f10794L;
        C0665a c0665a2 = c0666b.f10700b;
        try {
            c0666b.f10700b = c0665a;
            c0665a.f10698a.i(androidx.compose.runtime.changelist.u.c);
            if (arrayList.size() <= 0) {
                c0666b.f10700b.f10698a.i(androidx.compose.runtime.changelist.j.c);
                c0666b.f10703f = 0;
                c0666b.f10700b = c0665a2;
            } else {
                Pair pair = (Pair) arrayList.get(0);
                X x = (X) pair.component1();
                x.getClass();
                throw null;
            }
        } catch (Throwable th) {
            c0666b.f10700b = c0665a2;
            throw th;
        }
    }

    public final Object C() {
        if (!this.f10797O) {
            Object objH = this.f10788F.h();
            if (!this.x || (objH instanceof C0685k)) {
                return objH;
            }
        } else if (this.f10812q) {
            C0663c.u("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        return C0681i.f10754a;
    }

    public final int D(int i3) {
        int iP = C0663c.p(i3, this.f10788F.f10995b) + 1;
        int i10 = 0;
        while (iP < i3) {
            if (!C0663c.l(iP, this.f10788F.f10995b)) {
                i10++;
            }
            iP += C0663c.j(iP, this.f10788F.f10995b);
        }
        return i10;
    }

    public final boolean E(C0165e c0165e) {
        androidx.compose.runtime.changelist.E e10 = this.f10802e.f10698a;
        if (!e10.f()) {
            C0663c.u("Expected applyChanges() to have been called");
            throw null;
        }
        if (((androidx.collection.t) c0165e.f234b).f8096e <= 0 && this.f10813r.isEmpty()) {
            return false;
        }
        o(c0165e, null);
        return e10.g();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:164:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f4 A[LOOP:6: B:34:0x00ae->B:50:0x00f4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:54:0x0108  */
    /* JADX WARN: Code duplicated, block: B:61:0x013f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0141  */
    /* JADX WARN: Code duplicated, block: B:65:0x0146  */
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
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:66:0x0154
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
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void F() {
        /*
            Method dump skipped, instruction units count: 739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.C0691n.F():void");
    }

    public final void G() {
        K(this, this.f10788F.f10999g, false, 0);
        C0666b c0666b = this.f10794L;
        c0666b.c();
        c0666b.d(false);
        androidx.compose.foundation.text2.input.internal.k kVar = c0666b.f10701d;
        C0691n c0691n = c0666b.f10699a;
        y0 y0Var = c0691n.f10788F;
        if (y0Var.c > 0) {
            int i3 = y0Var.f11001i;
            int i10 = kVar.f9604b;
            if ((i10 > 0 ? kVar.f9603a[i10 - 1] : -2) != i3) {
                if (!c0666b.c && c0666b.f10702e) {
                    c0666b.d(false);
                    c0666b.f10700b.f10698a.i(androidx.compose.runtime.changelist.l.c);
                    c0666b.c = true;
                }
                if (i3 > 0) {
                    C0661b c0661bA = y0Var.a(i3);
                    kVar.d(i3);
                    c0666b.d(false);
                    androidx.compose.runtime.changelist.E e10 = c0666b.f10700b.f10698a;
                    androidx.compose.runtime.changelist.k kVar2 = androidx.compose.runtime.changelist.k.c;
                    int i11 = kVar2.f10687b;
                    e10.j(kVar2);
                    p058e3.a.C(e10, 0, c0661bA);
                    int i12 = e10.f10696g;
                    int i13 = kVar2.f10686a;
                    if (i12 != androidx.compose.runtime.changelist.E.b(e10, i13) || e10.f10697h != androidx.compose.runtime.changelist.E.b(e10, i11)) {
                        StringBuilder sb2 = new StringBuilder();
                        int i14 = 0;
                        for (int i15 = 0; i15 < i13; i15++) {
                            if (((1 << i15) & e10.f10696g) != 0) {
                                if (i14 > 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(kVar2.b(i15));
                                i14++;
                            }
                        }
                        String string = sb2.toString();
                        StringBuilder sbX = androidx.compose.foundation.text.o.x(string, "StringBuilder().apply(builderAction).toString()");
                        int i16 = 0;
                        for (int i17 = 0; i17 < i11; i17++) {
                            if (((1 << i17) & e10.f10697h) != 0) {
                                if (i14 > 0) {
                                    sbX.append(", ");
                                }
                                sbX.append(kVar2.c(i17));
                                i16++;
                            }
                        }
                        String string2 = sbX.toString();
                        kotlin.jvm.internal.h.f(string2, "StringBuilder().apply(builderAction).toString()");
                        StringBuilder sb3 = new StringBuilder("Error while pushing ");
                        sb3.append(kVar2);
                        sb3.append(". Not all arguments were provided. Missing ");
                        androidx.compose.foundation.text.o.z(i14, " int arguments (", string, ") and ", sb3);
                        androidx.compose.foundation.text.o.D(i16, " object arguments (", string2, ").", sb3);
                        throw null;
                    }
                    c0666b.c = true;
                }
            }
        }
        c0666b.f10700b.f10698a.i(androidx.compose.runtime.changelist.s.c);
        int i18 = c0666b.f10703f;
        y0 y0Var2 = c0691n.f10788F;
        c0666b.f10703f = y0Var2.f10995b[(y0Var2.f10999g * 5) + 3] + i18;
    }

    public final void H(InterfaceC0688l0 interfaceC0688l0) {
        org.bouncycastle.jcajce.util.a aVar = this.f10816u;
        if (aVar == null) {
            aVar = new org.bouncycastle.jcajce.util.a(19);
            this.f10816u = aVar;
        }
        ((SparseArray) aVar.f36565b).put(this.f10788F.f10999g, interfaceC0688l0);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    public final void I(int i3, int i10, int i11) {
        y0 y0Var = this.f10788F;
        if (i3 == i10) {
            i11 = i3;
        } else if (i3 != i11 && i10 != i11) {
            int[] iArr = y0Var.f10995b;
            int[] iArr2 = y0Var.f10995b;
            int i12 = iArr[(i3 * 5) + 2];
            if (i12 == i10) {
                i11 = i10;
            } else {
                int i13 = iArr[(i10 * 5) + 2];
                if (i13 == i3) {
                    i11 = i3;
                } else if (i12 == i13) {
                    i11 = i12;
                } else {
                    int iP = i3;
                    int i14 = 0;
                    while (iP > 0 && iP != i11) {
                        iP = C0663c.p(iP, iArr2);
                        i14++;
                    }
                    int iP2 = i10;
                    int i15 = 0;
                    while (iP2 > 0 && iP2 != i11) {
                        iP2 = C0663c.p(iP2, iArr2);
                        i15++;
                    }
                    int i16 = i14 - i15;
                    int i17 = i3;
                    for (int i18 = 0; i18 < i16; i18++) {
                        i17 = iArr[(i17 * 5) + 2];
                    }
                    int i19 = i15 - i14;
                    int i20 = i10;
                    for (int i21 = 0; i21 < i19; i21++) {
                        i20 = iArr[(i20 * 5) + 2];
                    }
                    i11 = i17;
                    for (int i22 = i20; i11 != i22; i22 = iArr[(i22 * 5) + 2]) {
                        i11 = iArr[(i11 * 5) + 2];
                    }
                }
            }
        }
        while (i3 > 0 && i3 != i11) {
            if (C0663c.m(i3, y0Var.f10995b)) {
                this.f10794L.a();
            }
            i3 = y0Var.f10995b[(i3 * 5) + 2];
        }
        p(i10, i11);
    }

    public final Object J() {
        if (!this.f10797O) {
            Object objH = this.f10788F.h();
            if (!this.x || (objH instanceof C0685k)) {
                return objH instanceof v0 ? ((v0) objH).f10988a : objH;
            }
        } else if (this.f10812q) {
            C0663c.u("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        return C0681i.f10754a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00df  */
    public final void L() {
        int iRotateLeft;
        if (this.f10813r.isEmpty()) {
            this.k = this.f10788F.l() + this.k;
            return;
        }
        y0 y0Var = this.f10788F;
        int iF = y0Var.f();
        int[] iArr = y0Var.f10995b;
        int i3 = y0Var.f10999g;
        Object objJ = i3 < y0Var.f11000h ? y0Var.j(i3, iArr) : null;
        Object objE = y0Var.e();
        int i10 = this.f10807l;
        T t3 = C0681i.f10754a;
        if (objJ == null) {
            if (objE == null || iF != 207 || objE.equals(t3)) {
                iRotateLeft = Integer.rotateLeft(Integer.rotateLeft(this.f10798P, 3) ^ iF, 3) ^ i10;
            } else {
                this.f10798P = Integer.rotateLeft(objE.hashCode() ^ Integer.rotateLeft(this.f10798P, 3), 3) ^ i10;
            }
            S(null, C0663c.m(y0Var.f10999g, iArr));
            F();
            y0Var.d();
            if (objJ != null) {
                if (objJ instanceof Enum) {
                    this.f10798P = Integer.rotateRight(Integer.hashCode(((Enum) objJ).ordinal()) ^ Integer.rotateRight(this.f10798P, 3), 3);
                } else {
                    this.f10798P = Integer.rotateRight(Integer.hashCode(objJ.hashCode()) ^ Integer.rotateRight(this.f10798P, 3), 3);
                }
            }
            if (objE != null || iF != 207 || objE.equals(t3)) {
                this.f10798P = Integer.rotateRight(Integer.rotateRight(this.f10798P ^ i10, 3) ^ Integer.hashCode(iF), 3);
            } else {
                this.f10798P = Integer.rotateRight(Integer.hashCode(objE.hashCode()) ^ Integer.rotateRight(this.f10798P ^ i10, 3), 3);
                return;
            }
        }
        iRotateLeft = Integer.rotateLeft((objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode()) ^ Integer.rotateLeft(this.f10798P, 3), 3);
        this.f10798P = iRotateLeft;
        S(null, C0663c.m(y0Var.f10999g, iArr));
        F();
        y0Var.d();
        if (objJ != null) {
            if (objE != null) {
            }
            this.f10798P = Integer.rotateRight(Integer.rotateRight(this.f10798P ^ i10, 3) ^ Integer.hashCode(iF), 3);
        } else if (objJ instanceof Enum) {
            this.f10798P = Integer.rotateRight(Integer.hashCode(((Enum) objJ).ordinal()) ^ Integer.rotateRight(this.f10798P, 3), 3);
        } else {
            this.f10798P = Integer.rotateRight(Integer.hashCode(objJ.hashCode()) ^ Integer.rotateRight(this.f10798P, 3), 3);
        }
    }

    public final void M() {
        y0 y0Var = this.f10788F;
        int i3 = y0Var.f11001i;
        this.k = i3 >= 0 ? C0663c.o(i3, y0Var.f10995b) : 0;
        this.f10788F.m();
    }

    public final void N() {
        if (this.k != 0) {
            C0663c.u("No nodes can be emitted before calling skipAndEndGroup");
            throw null;
        }
        C0699r0 c0699r0X = x();
        if (c0699r0X != null) {
            c0699r0X.f10837a |= 16;
        }
        if (this.f10813r.isEmpty()) {
            M();
        } else {
            F();
        }
    }

    /* JADX WARN: Code duplicated, block: B:197:0x03af  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:226:0x0461  */
    /* JADX WARN: Code duplicated, block: B:229:0x047c  */
    /* JADX WARN: Code duplicated, block: B:230:0x0482 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:231:0x0484 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x0486  */
    /* JADX WARN: Code duplicated, block: B:234:0x048c  */
    /* JADX WARN: Code duplicated, block: B:236:0x048f  */
    /* JADX WARN: Code duplicated, block: B:241:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:243:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x008d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Code duplicated, block: B:40:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:64:0x0105  */
    /* JADX WARN: Code duplicated, block: B:66:0x010c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0114  */
    /* JADX WARN: Code duplicated, block: B:71:0x0126  */
    /* JADX WARN: Code duplicated, block: B:72:0x012b  */
    /* JADX WARN: Code duplicated, block: B:77:0x014f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0157  */
    /* JADX WARN: Code duplicated, block: B:80:0x0161  */
    /* JADX WARN: Code duplicated, block: B:83:0x0175  */
    /* JADX WARN: Code duplicated, block: B:93:0x0195  */
    /* JADX WARN: Code duplicated, block: B:95:0x019e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [int] */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.runtime.l0] */
    public final void O(int i3, int i10, Object obj, Object obj2) throws Throwable {
        int iRotateLeft;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        C0686k0 c0686k0;
        C0686k0 c0686k1;
        ArrayList arrayList;
        androidx.collection.p pVar;
        int i11;
        Object objValueOf;
        androidx.collection.t tVar;
        Object objB;
        ?? r3;
        B0 b10;
        int i12;
        int i13;
        Object[] objArr;
        int i14;
        Object[] objArr2;
        Object[] objArr3;
        Object[] objArr4;
        int i15;
        y0 y0Var;
        int[] iArr;
        ArrayList arrayList2;
        int i16;
        boolean z15;
        ?? O5;
        y0 y0Var2;
        int i17;
        Object objJ;
        B0 b11;
        int i18;
        C0686k0 c0686k2;
        C0691n c0691n = this;
        Object obj3 = obj;
        Throwable th = null;
        if (c0691n.f10812q) {
            C0663c.u("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        int i19 = c0691n.f10807l;
        T t3 = C0681i.f10754a;
        if (obj3 == null) {
            if (obj2 == null || i3 != 207 || obj2.equals(t3)) {
                iRotateLeft = i19 ^ Integer.rotateLeft(Integer.rotateLeft(c0691n.f10798P, 3) ^ i3, 3);
            } else {
                c0691n.f10798P = i19 ^ Integer.rotateLeft(obj2.hashCode() ^ Integer.rotateLeft(c0691n.f10798P, 3), 3);
            }
            z10 = true;
            if (obj3 == null) {
                c0691n.f10807l++;
            }
            if (i10 != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c0691n.f10797O) {
                c0691n.f10788F.k++;
                b11 = c0691n.f10790H;
                i18 = b11.f10620s;
                if (z11) {
                    b11.G(t3, i3, t3, true);
                } else if (obj2 != null) {
                    if (obj3 == null) {
                        obj3 = t3;
                    }
                    b11.G(obj3, i3, obj2, false);
                } else {
                    if (obj3 == null) {
                        obj3 = t3;
                    }
                    b11.G(obj3, i3, t3, false);
                }
                c0686k2 = c0691n.f10806i;
                if (c0686k2 != null) {
                    int i20 = (-2) - i18;
                    O o3 = new O(i3, -1, i20, -1);
                    c0686k2.f10772e.d(i20, new J(-1, c0691n.j - c0686k2.f10770b, 0));
                    c0686k2.f10771d.add(o3);
                }
                c0691n.v(z11, null);
                return;
            }
            if (i10 != 1 && c0691n.x) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c0691n.f10806i == null) {
                int iF = c0691n.f10788F.f();
                if (!z12 && iF == i3) {
                    y0Var2 = c0691n.f10788F;
                    i17 = y0Var2.f10999g;
                    if (i17 < y0Var2.f11000h) {
                        objJ = y0Var2.j(i17, y0Var2.f10995b);
                    } else {
                        objJ = null;
                    }
                    if (kotlin.jvm.internal.h.b(obj3, objJ)) {
                        c0691n.S(obj2, z11);
                        z13 = z12;
                        z14 = true;
                        th = null;
                    }
                }
                y0Var = c0691n.f10788F;
                iArr = y0Var.f10995b;
                arrayList2 = new ArrayList();
                if (y0Var.k > 0) {
                    i16 = y0Var.f10999g;
                    while (i16 < y0Var.f11000h) {
                        int i21 = i16 * 5;
                        z15 = z10;
                        int i22 = iArr[i21];
                        Object objJ2 = y0Var.j(i16, iArr);
                        if (C0663c.m(i16, iArr)) {
                            O5 = z15;
                        } else {
                            O5 = C0663c.o(i16, iArr);
                        }
                        arrayList2.add(new O(i22, objJ2, i16, O5));
                        i16 += iArr[i21 + 3];
                        z12 = z12;
                        z10 = z15;
                    }
                }
                z13 = z12;
                z14 = z10;
                c0691n.f10806i = new C0686k0(c0691n.j, arrayList2);
            } else {
                z13 = z12;
                z14 = true;
                th = null;
            }
            c0686k0 = c0691n.f10806i;
            if (c0686k0 != null) {
                arrayList = c0686k0.f10771d;
                pVar = c0686k0.f10772e;
                i11 = c0686k0.f10770b;
                if (obj3 != null) {
                    objValueOf = new N(Integer.valueOf(i3), obj3);
                } else {
                    objValueOf = Integer.valueOf(i3);
                }
                tVar = ((C0660a0) c0686k0.f10773f.getValue()).f10675a;
                objB = tVar.b(objValueOf);
                if (objB != null) {
                    if ((objB instanceof List) || ((objB instanceof p065ec.a) && !(objB instanceof p065ec.c))) {
                        tVar.g(objValueOf);
                    } else {
                        List listB = kotlin.jvm.internal.n.b(objB);
                        Object objRemove = listB.remove(0);
                        if (listB.isEmpty()) {
                            tVar.g(objValueOf);
                        }
                        objB = objRemove;
                    }
                    kotlin.jvm.internal.h.e(objB, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
                } else {
                    objB = th;
                }
                O o5 = (O) objB;
                if (!z13 || o5 == null) {
                    z11 = z11;
                    c0691n.f10788F.k++;
                    c0691n.f10797O = true;
                    r3 = th;
                    c0691n.f10792J = r3;
                    if (c0691n.f10790H.f10623v) {
                        B0 b0E = c0691n.f10789G.e();
                        c0691n.f10790H = b0E;
                        b0E.C();
                        c0691n.f10791I = false;
                        c0691n.f10792J = r3;
                    }
                    c0691n.f10790H.d();
                    b10 = c0691n.f10790H;
                    int i23 = b10.f10620s;
                    if (z11) {
                        b10.G(t3, i3, t3, true);
                        i12 = 0;
                    } else if (obj2 != null) {
                        if (obj3 == null) {
                            obj3 = t3;
                        }
                        i12 = 0;
                        b10.G(obj3, i3, obj2, false);
                    } else {
                        i12 = 0;
                        if (obj3 == null) {
                            obj3 = t3;
                        }
                        b10.G(obj3, i3, t3, false);
                    }
                    c0691n.f10795M = c0691n.f10790H.b(i23);
                    int i24 = (-2) - i23;
                    O o8 = new O(i3, -1, i24, -1);
                    pVar.d(i24, new J(-1, c0691n.j - i11, i12));
                    arrayList.add(o8);
                    ArrayList arrayList3 = new ArrayList();
                    if (!z11) {
                        i12 = c0691n.j;
                    }
                    c0686k1 = new C0686k0(i12, arrayList3);
                } else {
                    int i25 = o5.c;
                    arrayList.add(o5);
                    J j = (J) pVar.b(i25);
                    c0691n.j = (j != null ? j.f10639b : -1) + i11;
                    J j2 = (J) pVar.b(i25);
                    int i26 = j2 != null ? j2.f10638a : -1;
                    int i27 = c0686k0.c;
                    int i28 = i26 - i27;
                    int i29 = 8;
                    if (i26 <= i27) {
                        if (i27 > i26) {
                            Object[] objArr5 = pVar.c;
                            long[] jArr = pVar.f8072a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i30 = 0;
                                while (true) {
                                    long j3 = jArr[i30];
                                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i31 = 8 - ((~(i30 - length)) >>> 31);
                                        int i32 = 0;
                                        while (i32 < i31) {
                                            if ((j3 & 255) < 128) {
                                                J j9 = (J) objArr5[(i30 << 3) + i32];
                                                objArr2 = objArr5;
                                                int i33 = j9.f10638a;
                                                if (i33 == i26) {
                                                    j9.f10638a = i27;
                                                    i14 = i26;
                                                } else {
                                                    i14 = i26;
                                                    if (i14 + 1 <= i33 && i33 < i27) {
                                                        j9.f10638a = i33 - 1;
                                                    }
                                                }
                                            } else {
                                                i14 = i26;
                                                objArr2 = objArr5;
                                            }
                                            j3 >>= 8;
                                            i32++;
                                            objArr5 = objArr2;
                                            i26 = i14;
                                        }
                                        i13 = i26;
                                        objArr = objArr5;
                                        if (i31 != 8) {
                                            break;
                                        }
                                    } else {
                                        i13 = i26;
                                        objArr = objArr5;
                                    }
                                    if (i30 == length) {
                                        break;
                                    }
                                    i30++;
                                    objArr5 = objArr;
                                    i26 = i13;
                                }
                            }
                        }
                    } else {
                        Object[] objArr6 = pVar.c;
                        long[] jArr2 = pVar.f8072a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i34 = 0;
                            while (true) {
                                long j10 = jArr2[i34];
                                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i35 = 8 - ((~(i34 - length2)) >>> 31);
                                    int i36 = 0;
                                    while (i36 < i35) {
                                        if ((j10 & 255) < 128) {
                                            i15 = i29;
                                            J j11 = (J) objArr6[(i34 << 3) + i36];
                                            objArr4 = objArr6;
                                            int i37 = j11.f10638a;
                                            if (i37 == i26) {
                                                j11.f10638a = i27;
                                            } else if (i27 <= i37 && i37 < i26) {
                                                j11.f10638a = i37 + 1;
                                            }
                                        } else {
                                            objArr4 = objArr6;
                                            i15 = i29;
                                        }
                                        j10 >>= i15;
                                        i36++;
                                        objArr6 = objArr4;
                                        i29 = i15;
                                    }
                                    objArr3 = objArr6;
                                    if (i35 != i29) {
                                        break;
                                    }
                                } else {
                                    objArr3 = objArr6;
                                }
                                if (i34 == length2) {
                                    break;
                                }
                                i34++;
                                objArr6 = objArr3;
                                i29 = 8;
                            }
                        }
                    }
                    C0666b c0666b = c0691n.f10794L;
                    int i38 = c0666b.f10703f;
                    C0691n c0691n2 = c0666b.f10699a;
                    c0666b.f10703f = (i25 - c0691n2.f10788F.f10999g) + i38;
                    c0691n.f10788F.k(i25);
                    if (i28 > 0) {
                        c0666b.d(false);
                        androidx.compose.foundation.text2.input.internal.k kVar = c0666b.f10701d;
                        y0 y0Var3 = c0691n2.f10788F;
                        if (y0Var3.c > 0) {
                            int i39 = y0Var3.f11001i;
                            int i40 = kVar.f9604b;
                            if ((i40 > 0 ? kVar.f9603a[i40 - 1] : -2) != i39) {
                                if (!c0666b.c && c0666b.f10702e) {
                                    c0666b.d(false);
                                    c0666b.f10700b.f10698a.i(androidx.compose.runtime.changelist.l.c);
                                    c0666b.c = z14;
                                }
                                if (i39 > 0) {
                                    C0661b c0661bA = y0Var3.a(i39);
                                    kVar.d(i39);
                                    c0666b.d(false);
                                    androidx.compose.runtime.changelist.E e10 = c0666b.f10700b.f10698a;
                                    androidx.compose.runtime.changelist.k kVar2 = androidx.compose.runtime.changelist.k.c;
                                    int i41 = kVar2.f10687b;
                                    e10.j(kVar2);
                                    p058e3.a.C(e10, 0, c0661bA);
                                    int i42 = e10.f10696g;
                                    int i43 = kVar2.f10686a;
                                    if (i42 != androidx.compose.runtime.changelist.E.b(e10, i43) || e10.f10697h != androidx.compose.runtime.changelist.E.b(e10, i41)) {
                                        int i44 = 1;
                                        StringBuilder sb2 = new StringBuilder();
                                        int i45 = 0;
                                        int i46 = 0;
                                        while (i45 < i43) {
                                            if (((i44 << i45) & e10.f10696g) != 0) {
                                                if (i46 > 0) {
                                                    sb2.append(", ");
                                                }
                                                sb2.append(kVar2.b(i45));
                                                i46++;
                                            }
                                            i45++;
                                            i44 = 1;
                                        }
                                        String string = sb2.toString();
                                        StringBuilder sbX = androidx.compose.foundation.text.o.x(string, "StringBuilder().apply(builderAction).toString()");
                                        int i47 = 0;
                                        int i48 = 0;
                                        while (i47 < i41) {
                                            int i49 = i41;
                                            if (((1 << i47) & e10.f10697h) != 0) {
                                                if (i46 > 0) {
                                                    sbX.append(", ");
                                                }
                                                sbX.append(kVar2.c(i47));
                                                i48++;
                                            }
                                            i47++;
                                            i41 = i49;
                                        }
                                        String string2 = sbX.toString();
                                        kotlin.jvm.internal.h.f(string2, "StringBuilder().apply(builderAction).toString()");
                                        StringBuilder sb3 = new StringBuilder("Error while pushing ");
                                        sb3.append(kVar2);
                                        sb3.append(". Not all arguments were provided. Missing ");
                                        androidx.compose.foundation.text.o.z(i46, " int arguments (", string, ") and ", sb3);
                                        androidx.compose.foundation.text.o.D(i48, " object arguments (", string2, ").", sb3);
                                        throw th;
                                    }
                                    c0666b.c = true;
                                }
                            }
                        }
                        androidx.compose.runtime.changelist.E e11 = c0666b.f10700b.f10698a;
                        androidx.compose.runtime.changelist.p pVar2 = androidx.compose.runtime.changelist.p.c;
                        int i50 = pVar2.f10687b;
                        e11.j(pVar2);
                        p058e3.a.B(e11, 0, i28);
                        int i51 = e11.f10696g;
                        int i52 = pVar2.f10686a;
                        if (i51 != androidx.compose.runtime.changelist.E.b(e11, i52) || e11.f10697h != androidx.compose.runtime.changelist.E.b(e11, i50)) {
                            StringBuilder sb4 = new StringBuilder();
                            int i53 = 0;
                            int i54 = 0;
                            while (i53 < i52) {
                                int i55 = i52;
                                if ((e11.f10696g & (1 << i53)) != 0) {
                                    if (i54 > 0) {
                                        sb4.append(", ");
                                    }
                                    sb4.append(pVar2.b(i53));
                                    i54++;
                                }
                                i53++;
                                i52 = i55;
                            }
                            String string3 = sb4.toString();
                            StringBuilder sbX2 = androidx.compose.foundation.text.o.x(string3, "StringBuilder().apply(builderAction).toString()");
                            int i56 = 0;
                            int i57 = 0;
                            while (i56 < i50) {
                                int i58 = i50;
                                if (((1 << i56) & e11.f10697h) != 0) {
                                    if (i54 > 0) {
                                        sbX2.append(", ");
                                    }
                                    sbX2.append(pVar2.c(i56));
                                    i57++;
                                }
                                i56++;
                                i50 = i58;
                            }
                            String string4 = sbX2.toString();
                            kotlin.jvm.internal.h.f(string4, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb5 = new StringBuilder("Error while pushing ");
                            sb5.append(pVar2);
                            sb5.append(". Not all arguments were provided. Missing ");
                            androidx.compose.foundation.text.o.z(i54, " int arguments (", string3, ") and ", sb5);
                            androidx.compose.foundation.text.o.D(i57, " object arguments (", string4, ").", sb5);
                            throw th;
                        }
                    }
                    c0691n = this;
                    c0691n.S(obj2, z11);
                }
                c0691n.v(z11, c0686k1);
            }
            z11 = z11;
            c0686k1 = null;
            c0691n.v(z11, c0686k1);
        }
        iRotateLeft = Integer.rotateLeft((obj3 instanceof Enum ? ((Enum) obj3).ordinal() : obj3.hashCode()) ^ Integer.rotateLeft(c0691n.f10798P, 3), 3);
        c0691n.f10798P = iRotateLeft;
        z10 = true;
        if (obj3 == null) {
            c0691n.f10807l++;
        }
        if (i10 != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (c0691n.f10797O) {
            c0691n.f10788F.k++;
            b11 = c0691n.f10790H;
            i18 = b11.f10620s;
            if (z11) {
                b11.G(t3, i3, t3, true);
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = t3;
                }
                b11.G(obj3, i3, obj2, false);
            } else {
                if (obj3 == null) {
                    obj3 = t3;
                }
                b11.G(obj3, i3, t3, false);
            }
            c0686k2 = c0691n.f10806i;
            if (c0686k2 != null) {
                int i210 = (-2) - i18;
                O o10 = new O(i3, -1, i210, -1);
                c0686k2.f10772e.d(i210, new J(-1, c0691n.j - c0686k2.f10770b, 0));
                c0686k2.f10771d.add(o10);
            }
            c0691n.v(z11, null);
            return;
        }
        if (i10 != 1) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (c0691n.f10806i == null) {
            int iF2 = c0691n.f10788F.f();
            if (!z12) {
                y0Var2 = c0691n.f10788F;
                i17 = y0Var2.f10999g;
                if (i17 < y0Var2.f11000h) {
                    objJ = y0Var2.j(i17, y0Var2.f10995b);
                } else {
                    objJ = null;
                }
                if (kotlin.jvm.internal.h.b(obj3, objJ)) {
                    c0691n.S(obj2, z11);
                    z13 = z12;
                    z14 = true;
                    th = null;
                }
            }
            y0Var = c0691n.f10788F;
            iArr = y0Var.f10995b;
            arrayList2 = new ArrayList();
            if (y0Var.k > 0) {
                i16 = y0Var.f10999g;
                while (i16 < y0Var.f11000h) {
                    int i211 = i16 * 5;
                    z15 = z10;
                    int i212 = iArr[i211];
                    Object objJ3 = y0Var.j(i16, iArr);
                    if (C0663c.m(i16, iArr)) {
                        O5 = z15;
                    } else {
                        O5 = C0663c.o(i16, iArr);
                    }
                    arrayList2.add(new O(i212, objJ3, i16, O5));
                    i16 += iArr[i211 + 3];
                    z12 = z12;
                    z10 = z15;
                }
            }
            z13 = z12;
            z14 = z10;
            c0691n.f10806i = new C0686k0(c0691n.j, arrayList2);
        } else {
            z13 = z12;
            z14 = true;
            th = null;
        }
        c0686k0 = c0691n.f10806i;
        if (c0686k0 != null) {
            arrayList = c0686k0.f10771d;
            pVar = c0686k0.f10772e;
            i11 = c0686k0.f10770b;
            if (obj3 != null) {
                objValueOf = new N(Integer.valueOf(i3), obj3);
            } else {
                objValueOf = Integer.valueOf(i3);
            }
            tVar = ((C0660a0) c0686k0.f10773f.getValue()).f10675a;
            objB = tVar.b(objValueOf);
            if (objB != null) {
                if (objB instanceof List) {
                    tVar.g(objValueOf);
                } else {
                    tVar.g(objValueOf);
                }
                kotlin.jvm.internal.h.e(objB, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
            } else {
                objB = th;
            }
            O o11 = (O) objB;
            if (z13) {
            }
            z11 = z11;
            c0691n.f10788F.k++;
            c0691n.f10797O = true;
            r3 = th;
            c0691n.f10792J = r3;
            if (c0691n.f10790H.f10623v) {
                B0 b0E2 = c0691n.f10789G.e();
                c0691n.f10790H = b0E2;
                b0E2.C();
                c0691n.f10791I = false;
                c0691n.f10792J = r3;
            }
            c0691n.f10790H.d();
            b10 = c0691n.f10790H;
            int i213 = b10.f10620s;
            if (z11) {
                b10.G(t3, i3, t3, true);
                i12 = 0;
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = t3;
                }
                i12 = 0;
                b10.G(obj3, i3, obj2, false);
            } else {
                i12 = 0;
                if (obj3 == null) {
                    obj3 = t3;
                }
                b10.G(obj3, i3, t3, false);
            }
            c0691n.f10795M = c0691n.f10790H.b(i213);
            int i214 = (-2) - i213;
            O o12 = new O(i3, -1, i214, -1);
            pVar.d(i214, new J(-1, c0691n.j - i11, i12));
            arrayList.add(o12);
            ArrayList arrayList4 = new ArrayList();
            if (!z11) {
                i12 = c0691n.j;
            }
            c0686k1 = new C0686k0(i12, arrayList4);
            c0691n.v(z11, c0686k1);
        }
        z11 = z11;
        c0686k1 = null;
        c0691n.v(z11, c0686k1);
    }

    public final void P() {
        O(-127, 0, null, null);
    }

    public final void Q(int i3, C0664c0 c0664c0) throws Throwable {
        O(i3, 0, c0664c0, null);
    }

    public final void R(int i3, Object obj) {
        O(i3, 0, obj, null);
    }

    public final void S(Object obj, boolean z10) {
        if (z10) {
            y0 y0Var = this.f10788F;
            if (y0Var.k <= 0) {
                if (C0663c.m(y0Var.f10999g, y0Var.f10995b)) {
                    y0Var.n();
                    return;
                } else {
                    C0663c.T("Expected a node group");
                    throw null;
                }
            }
            return;
        }
        if (obj != null && this.f10788F.e() != obj) {
            C0666b c0666b = this.f10794L;
            c0666b.getClass();
            c0666b.d(false);
            androidx.compose.runtime.changelist.E e10 = c0666b.f10700b.f10698a;
            androidx.compose.runtime.changelist.y yVar = androidx.compose.runtime.changelist.y.c;
            int i3 = yVar.f10687b;
            e10.j(yVar);
            p058e3.a.C(e10, 0, obj);
            int i10 = e10.f10696g;
            int i11 = yVar.f10686a;
            if (i10 != androidx.compose.runtime.changelist.E.b(e10, i11) || e10.f10697h != androidx.compose.runtime.changelist.E.b(e10, i3)) {
                StringBuilder sb2 = new StringBuilder();
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    if (((1 << i13) & e10.f10696g) != 0) {
                        if (i12 > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(yVar.b(i13));
                        i12++;
                    }
                }
                String string = sb2.toString();
                StringBuilder sbX = androidx.compose.foundation.text.o.x(string, "StringBuilder().apply(builderAction).toString()");
                int i14 = 0;
                for (int i15 = 0; i15 < i3; i15++) {
                    if (((1 << i15) & e10.f10697h) != 0) {
                        if (i12 > 0) {
                            sbX.append(", ");
                        }
                        sbX.append(yVar.c(i15));
                        i14++;
                    }
                }
                String string2 = sbX.toString();
                kotlin.jvm.internal.h.f(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb3 = new StringBuilder("Error while pushing ");
                sb3.append(yVar);
                sb3.append(". Not all arguments were provided. Missing ");
                androidx.compose.foundation.text.o.z(i12, " int arguments (", string, ") and ", sb3);
                androidx.compose.foundation.text.o.D(i14, " object arguments (", string2, ").", sb3);
                throw null;
            }
        }
        this.f10788F.n();
    }

    public final void T(int i3) throws Throwable {
        int i10;
        int i11;
        if (this.f10806i != null) {
            O(i3, 0, null, null);
            return;
        }
        if (this.f10812q) {
            C0663c.u("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        this.f10798P = this.f10807l ^ Integer.rotateLeft(Integer.rotateLeft(this.f10798P, 3) ^ i3, 3);
        this.f10807l++;
        y0 y0Var = this.f10788F;
        boolean z10 = this.f10797O;
        T t3 = C0681i.f10754a;
        if (z10) {
            y0Var.k++;
            this.f10790H.G(t3, i3, t3, false);
            v(false, null);
            return;
        }
        if (y0Var.f() == i3 && ((i11 = y0Var.f10999g) >= y0Var.f11000h || !C0663c.l(i11, y0Var.f10995b))) {
            y0Var.n();
            v(false, null);
            return;
        }
        if (y0Var.k <= 0 && (i10 = y0Var.f10999g) != y0Var.f11000h) {
            int i12 = this.j;
            G();
            this.f10794L.e(i12, y0Var.l());
            C0663c.q(this.f10813r, i10, y0Var.f10999g);
        }
        y0Var.k++;
        this.f10797O = true;
        this.f10792J = null;
        if (this.f10790H.f10623v) {
            B0 b0E = this.f10789G.e();
            this.f10790H = b0E;
            b0E.C();
            this.f10791I = false;
            this.f10792J = null;
        }
        B0 b10 = this.f10790H;
        b10.d();
        int i13 = b10.f10620s;
        b10.G(t3, i3, t3, false);
        this.f10795M = b10.b(i13);
        v(false, null);
    }

    public final void U(int i3) {
        O(i3, 0, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    public final C0691n V(int i3) {
        C0699r0 c0699r0;
        T(i3);
        boolean z10 = this.f10797O;
        P0 p3 = this.f10786D;
        C0700s c0700s = this.f10804g;
        if (z10) {
            C0699r0 c0699r1 = new C0699r0(c0700s);
            p3.f10663b.add(c0699r1);
            e0(c0699r1);
            c0699r1.f10840e = this.f10783A;
            c0699r1.f10837a &= -17;
            return this;
        }
        int i10 = this.f10788F.f11001i;
        ArrayList arrayList = this.f10813r;
        int iB = C0663c.B(i10, arrayList);
        M m2 = iB >= 0 ? (M) arrayList.remove(iB) : null;
        Object objH = this.f10788F.h();
        if (kotlin.jvm.internal.h.b(objH, C0681i.f10754a)) {
            c0699r0 = new C0699r0(c0700s);
            e0(c0699r0);
        } else {
            kotlin.jvm.internal.h.e(objH, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            c0699r0 = (C0699r0) objH;
        }
        if (m2 == null) {
            int i11 = c0699r0.f10837a;
            boolean z11 = (i11 & 64) != 0;
            if (z11) {
                c0699r0.f10837a = i11 & (-65);
            }
            if (z11) {
                c0699r0.f10837a |= 8;
            } else {
                c0699r0.f10837a &= -9;
            }
        } else {
            c0699r0.f10837a |= 8;
        }
        p3.f10663b.add(c0699r0);
        c0699r0.f10840e = this.f10783A;
        c0699r0.f10837a &= -17;
        return this;
    }

    public final void W(Object obj) throws Throwable {
        if (!this.f10797O && this.f10788F.f() == 207 && !kotlin.jvm.internal.h.b(this.f10788F.e(), obj) && this.f10818y < 0) {
            this.f10818y = this.f10788F.f10999g;
            this.x = true;
        }
        O(HttpStatusCodesKt.HTTP_MULTI_STATUS, 0, null, obj);
    }

    public final void X() {
        O(125, 2, null, null);
        this.f10812q = true;
    }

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
    public final void Y() throws Throwable {
        this.f10807l = 0;
        z0 z0Var = this.c;
        this.f10788F = z0Var.d();
        O(100, 0, null, null);
        AbstractC0695p abstractC0695p = this.f10800b;
        abstractC0695p.n();
        this.f10815t = abstractC0695p.f();
        this.w.d(this.f10817v ? 1 : 0);
        this.f10817v = f(this.f10815t);
        this.f10792J = null;
        if (!this.f10811p) {
            this.f10811p = abstractC0695p.d();
        }
        if (!this.f10784B) {
            this.f10784B = abstractC0695p.e();
        }
        Set set = (Set) C0663c.L(this.f10815t, androidx.compose.runtime.tooling.a.f10985a);
        if (set != null) {
            set.add(z0Var);
            abstractC0695p.k(set);
        }
        O(abstractC0695p.g(), 0, null, null);
    }

    public final boolean Z(C0699r0 c0699r0, Object obj) {
        C0661b c0661b = c0699r0.c;
        if (c0661b == null) {
            return false;
        }
        int iA = this.f10788F.f10994a.a(c0661b);
        if (!this.f10787E || iA < this.f10788F.f10999g) {
            return false;
        }
        ArrayList arrayList = this.f10813r;
        int iB = C0663c.B(iA, arrayList);
        if (iB < 0) {
            int i3 = -(iB + 1);
            if (!(obj instanceof D)) {
                obj = null;
            }
            arrayList.add(i3, new M(c0699r0, iA, obj));
            return true;
        }
        M m2 = (M) arrayList.get(iB);
        if (!(obj instanceof D)) {
            m2.c = null;
            return true;
        }
        Object obj2 = m2.c;
        if (obj2 == null) {
            m2.c = obj;
            return true;
        }
        if (obj2 instanceof androidx.collection.w) {
            ((androidx.collection.w) obj2).d(obj);
            return true;
        }
        int i10 = androidx.collection.C.f8030a;
        androidx.collection.w wVar = new androidx.collection.w(2);
        wVar.f8028b[wVar.f(obj2)] = obj2;
        wVar.f8028b[wVar.f(obj)] = obj;
        m2.c = wVar;
        return true;
    }

    public final void a() {
        i();
        this.f10805h.f10663b.clear();
        this.f10808m.f9604b = 0;
        this.f10814s.f9604b = 0;
        this.w.f9604b = 0;
        this.f10816u = null;
        C0667c c0667c = this.f10796N;
        c0667c.f10709b.c();
        c0667c.f10708a.c();
        this.f10798P = 0;
        this.f10819z = 0;
        this.f10812q = false;
        this.f10797O = false;
        this.x = false;
        this.f10787E = false;
        this.f10818y = -1;
        y0 y0Var = this.f10788F;
        if (!y0Var.f10998f) {
            y0Var.c();
        }
        if (this.f10790H.f10623v) {
            return;
        }
        w();
    }

    public final void a0(int i3, int i10) {
        long j;
        long j2;
        int i11;
        int[] iArr;
        long j3;
        int i12 = i3;
        if (f0(i3) != i10) {
            char c = 6;
            if (i12 >= 0) {
                int[] iArr2 = this.f10809n;
                if (iArr2 == null) {
                    iArr2 = new int[this.f10788F.c];
                    kotlin.collections.p.q0(iArr2, -1, 0, 6);
                    this.f10809n = iArr2;
                }
                iArr2[i3] = i10;
                return;
            }
            androidx.collection.n nVar = this.f10810o;
            if (nVar == null) {
                nVar = new androidx.collection.n();
                nVar.f8065a = androidx.collection.A.f8026a;
                int[] iArr3 = androidx.collection.i.f8052a;
                nVar.f8066b = iArr3;
                nVar.c = iArr3;
                nVar.d(androidx.collection.A.d(6));
                this.f10810o = nVar;
            }
            int i13 = -862048943;
            int iHashCode = Integer.hashCode(i12) * (-862048943);
            int i14 = iHashCode ^ (iHashCode << 16);
            int i15 = i14 >>> 7;
            int i16 = i14 & 127;
            int i17 = nVar.f8067d;
            int i18 = i15 & i17;
            int i19 = 0;
            loop0: while (true) {
                long[] jArr = nVar.f8065a;
                int i20 = i18 >> 3;
                int i21 = (i18 & 7) << 3;
                char c10 = c;
                long j9 = (((-i21) >> 63) & (jArr[i20 + 1] << (64 - i21))) | (jArr[i20] >>> i21);
                long j10 = i16;
                long j11 = j9 ^ (j10 * 72340172838076673L);
                long j12 = (j11 - 72340172838076673L) & (~j11) & (-9187201950435737472L);
                while (j12 != 0) {
                    int iNumberOfTrailingZeros = (i18 + (Long.numberOfTrailingZeros(j12) >> 3)) & i17;
                    int i22 = i13;
                    if (nVar.f8066b[iNumberOfTrailingZeros] == i12) {
                        i11 = iNumberOfTrailingZeros;
                        break loop0;
                    } else {
                        j12 &= j12 - 1;
                        i13 = i22;
                    }
                }
                int i23 = i13;
                if ((j9 & ((~j9) << c10) & (-9187201950435737472L)) != 0) {
                    int iA = nVar.a(i15);
                    long j13 = 255;
                    if (nVar.f8069f != 0 || ((nVar.f8065a[iA >> 3] >> ((iA & 7) << 3)) & 255) == 254) {
                        j = 255;
                        j2 = 128;
                    } else {
                        int i24 = nVar.f8067d;
                        if (i24 <= 8 || Long.compare((((long) nVar.f8068e) * 32) ^ Long.MIN_VALUE, (((long) i24) * 25) ^ Long.MIN_VALUE) > 0) {
                            j = 255;
                            j2 = 128;
                            int iB = androidx.collection.A.b(nVar.f8067d);
                            long[] jArr2 = nVar.f8065a;
                            int[] iArr4 = nVar.f8066b;
                            int[] iArr5 = nVar.c;
                            int i25 = nVar.f8067d;
                            nVar.d(iB);
                            int[] iArr6 = nVar.f8066b;
                            int[] iArr7 = nVar.c;
                            int i26 = 0;
                            while (i26 < i25) {
                                if (((jArr2[i26 >> 3] >> ((i26 & 7) << 3)) & 255) < 128) {
                                    int i27 = iArr4[i26];
                                    int iHashCode2 = Integer.hashCode(i27) * i23;
                                    int i28 = iHashCode2 ^ (iHashCode2 << 16);
                                    int iA2 = nVar.a(i28 >>> 7);
                                    iArr = iArr6;
                                    long j14 = i28 & 127;
                                    long[] jArr3 = nVar.f8065a;
                                    int i29 = iA2 >> 3;
                                    int i30 = (iA2 & 7) << 3;
                                    jArr3[i29] = (jArr3[i29] & (~(255 << i30))) | (j14 << i30);
                                    int i31 = nVar.f8067d;
                                    int i32 = ((iA2 - 7) & i31) + (i31 & 7);
                                    int i33 = i32 >> 3;
                                    int i34 = (i32 & 7) << 3;
                                    jArr3[i33] = (jArr3[i33] & (~(255 << i34))) | (j14 << i34);
                                    iArr[iA2] = i27;
                                    iArr7[iA2] = iArr5[i26];
                                } else {
                                    iArr = iArr6;
                                }
                                i26++;
                                jArr2 = jArr2;
                                iArr6 = iArr;
                            }
                        } else {
                            long[] jArr4 = nVar.f8065a;
                            int i35 = nVar.f8067d;
                            int i36 = 0;
                            int i37 = 0;
                            while (i36 < i35) {
                                int i38 = i36 >> 3;
                                int i39 = (i36 & 7) << 3;
                                if (((jArr4[i38] >> i39) & j13) == 254) {
                                    long[] jArr5 = nVar.f8065a;
                                    j3 = j13;
                                    jArr5[i38] = (jArr5[i38] & (~(j3 << i39))) | (128 << i39);
                                    int i40 = nVar.f8067d;
                                    int i41 = ((i36 - 7) & i40) + (i40 & 7);
                                    int i42 = i41 >> 3;
                                    int i43 = (i41 & 7) << 3;
                                    jArr5[i42] = ((~(j3 << i43)) & jArr5[i42]) | (128 << i43);
                                    i37++;
                                } else {
                                    j3 = j13;
                                }
                                i36++;
                                j13 = j3;
                            }
                            j = j13;
                            j2 = 128;
                            nVar.f8069f += i37;
                        }
                        iA = nVar.a(i15);
                    }
                    nVar.f8068e++;
                    int i44 = nVar.f8069f;
                    long[] jArr6 = nVar.f8065a;
                    int i45 = iA >> 3;
                    long j15 = jArr6[i45];
                    int i46 = (iA & 7) << 3;
                    nVar.f8069f = i44 - (((j15 >> i46) & j) != j2 ? 0 : 1);
                    jArr6[i45] = (j15 & (~(j << i46))) | (j10 << i46);
                    int i47 = nVar.f8067d;
                    int i48 = ((iA - 7) & i47) + (i47 & 7);
                    int i49 = i48 >> 3;
                    int i50 = (i48 & 7) << 3;
                    jArr6[i49] = (jArr6[i49] & (~(j << i50))) | (j10 << i50);
                    i11 = ~iA;
                    break;
                }
                i19 += 8;
                i18 = (i18 + i19) & i17;
                i12 = i3;
                c = c10;
                i13 = i23;
            }
            if (i11 < 0) {
                i11 = ~i11;
            }
            nVar.f8066b[i11] = i3;
            nVar.c[i11] = i10;
        }
    }

    public final void b(Object obj, Function2 function2) {
        int i3 = 0;
        if (this.f10797O) {
            androidx.compose.runtime.changelist.E e10 = this.f10796N.f10708a;
            androidx.compose.runtime.changelist.z zVar = androidx.compose.runtime.changelist.z.c;
            int i10 = zVar.f10687b;
            e10.j(zVar);
            p058e3.a.C(e10, 0, obj);
            kotlin.jvm.internal.h.e(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
            kotlin.jvm.internal.n.e(2, function2);
            p058e3.a.C(e10, 1, function2);
            int i11 = e10.f10696g;
            int i12 = zVar.f10686a;
            if (i11 == androidx.compose.runtime.changelist.E.b(e10, i12) && e10.f10697h == androidx.compose.runtime.changelist.E.b(e10, i10)) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            int i13 = 0;
            while (i13 < i12) {
                int i14 = i12;
                if (((1 << i13) & e10.f10696g) != 0) {
                    if (i3 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(zVar.b(i13));
                    i3++;
                }
                i13++;
                i12 = i14;
            }
            String string = sb2.toString();
            StringBuilder sbX = androidx.compose.foundation.text.o.x(string, "StringBuilder().apply(builderAction).toString()");
            int i15 = 0;
            int i16 = 0;
            while (i16 < i10) {
                int i17 = i10;
                if (((1 << i16) & e10.f10697h) != 0) {
                    if (i3 > 0) {
                        sbX.append(", ");
                    }
                    sbX.append(zVar.c(i16));
                    i15++;
                }
                i16++;
                i10 = i17;
            }
            String string2 = sbX.toString();
            kotlin.jvm.internal.h.f(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(zVar);
            sb3.append(". Not all arguments were provided. Missing ");
            androidx.compose.foundation.text.o.z(i3, " int arguments (", string, ") and ", sb3);
            androidx.compose.foundation.text.o.D(i15, " object arguments (", string2, ").", sb3);
            throw null;
        }
        C0666b c0666b = this.f10794L;
        c0666b.b();
        androidx.compose.runtime.changelist.E e11 = c0666b.f10700b.f10698a;
        androidx.compose.runtime.changelist.z zVar2 = androidx.compose.runtime.changelist.z.c;
        int i18 = zVar2.f10687b;
        e11.j(zVar2);
        int i19 = 0;
        p058e3.a.C(e11, 0, obj);
        kotlin.jvm.internal.h.e(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        kotlin.jvm.internal.n.e(2, function2);
        p058e3.a.C(e11, 1, function2);
        int i20 = e11.f10696g;
        int i21 = zVar2.f10686a;
        if (i20 == androidx.compose.runtime.changelist.E.b(e11, i21) && e11.f10697h == androidx.compose.runtime.changelist.E.b(e11, i18)) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        for (int i22 = 0; i22 < i21; i22++) {
            if (((1 << i22) & e11.f10696g) != 0) {
                if (i19 > 0) {
                    sb4.append(", ");
                }
                sb4.append(zVar2.b(i22));
                i19++;
            }
        }
        String string3 = sb4.toString();
        StringBuilder sbX2 = androidx.compose.foundation.text.o.x(string3, "StringBuilder().apply(builderAction).toString()");
        int i23 = 0;
        int i24 = 0;
        while (i23 < i18) {
            int i25 = i18;
            if (((1 << i23) & e11.f10697h) != 0) {
                if (i19 > 0) {
                    sbX2.append(", ");
                }
                sbX2.append(zVar2.c(i23));
                i24++;
            }
            i23++;
            i18 = i25;
        }
        String string4 = sbX2.toString();
        kotlin.jvm.internal.h.f(string4, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder("Error while pushing ");
        sb5.append(zVar2);
        sb5.append(". Not all arguments were provided. Missing ");
        androidx.compose.foundation.text.o.z(i19, " int arguments (", string3, ") and ", sb5);
        androidx.compose.foundation.text.o.D(i24, " object arguments (", string4, ").", sb5);
        throw null;
    }

    public final void b0(int i3, int i10) {
        int iF0 = f0(i3);
        if (iF0 != i10) {
            int i11 = i10 - iF0;
            P0 p3 = this.f10805h;
            int size = p3.f10663b.size() - 1;
            while (i3 != -1) {
                int iF1 = f0(i3) + i11;
                a0(i3, iF1);
                for (int i12 = size; -1 < i12; i12--) {
                    C0686k0 c0686k0 = (C0686k0) p3.f10663b.get(i12);
                    if (c0686k0 != null && c0686k0.a(i3, iF1)) {
                        size = i12 - 1;
                        break;
                    }
                }
                if (i3 < 0) {
                    i3 = this.f10788F.f11001i;
                } else if (C0663c.m(i3, this.f10788F.f10995b)) {
                    return;
                } else {
                    i3 = C0663c.p(i3, this.f10788F.f10995b);
                }
            }
        }
    }

    public final boolean c(float f10) {
        Object objC = C();
        if ((objC instanceof Float) && f10 == ((Number) objC).floatValue()) {
            return false;
        }
        e0(Float.valueOf(f10));
        return true;
    }

    public final androidx.compose.runtime.internal.f c0(InterfaceC0688l0 interfaceC0688l0, androidx.compose.runtime.internal.f fVar) throws Throwable {
        androidx.compose.runtime.internal.f fVar2 = (androidx.compose.runtime.internal.f) interfaceC0688l0;
        fVar2.getClass();
        androidx.compose.runtime.internal.e eVar = new androidx.compose.runtime.internal.e(fVar2);
        eVar.f10762g = fVar2;
        eVar.putAll(fVar);
        androidx.compose.runtime.internal.f fVarBuild = eVar.build();
        Q(204, C0663c.f10679d);
        C();
        e0(fVarBuild);
        C();
        e0(fVar);
        q(false);
        return fVarBuild;
    }

    public final boolean d(int i3) {
        Object objC = C();
        if ((objC instanceof Integer) && i3 == ((Number) objC).intValue()) {
            return false;
        }
        e0(Integer.valueOf(i3));
        return true;
    }

    public final void d0(Object obj) {
        int i3;
        y0 y0Var;
        int i10;
        B0 b10;
        if (obj instanceof InterfaceC0710u0) {
            C0661b c0661bA = null;
            if (this.f10797O) {
                androidx.compose.runtime.changelist.E e10 = this.f10794L.f10700b.f10698a;
                androidx.compose.runtime.changelist.r rVar = androidx.compose.runtime.changelist.r.c;
                int i11 = rVar.f10687b;
                e10.j(rVar);
                p058e3.a.C(e10, 0, (InterfaceC0710u0) obj);
                int i12 = e10.f10696g;
                int i13 = rVar.f10686a;
                if (i12 != androidx.compose.runtime.changelist.E.b(e10, i13) || e10.f10697h != androidx.compose.runtime.changelist.E.b(e10, i11)) {
                    StringBuilder sb2 = new StringBuilder();
                    int i14 = 0;
                    for (int i15 = 0; i15 < i13; i15++) {
                        if (((1 << i15) & e10.f10696g) != 0) {
                            if (i14 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(rVar.b(i15));
                            i14++;
                        }
                    }
                    String string = sb2.toString();
                    StringBuilder sbX = androidx.compose.foundation.text.o.x(string, "StringBuilder().apply(builderAction).toString()");
                    int i16 = 0;
                    for (int i17 = 0; i17 < i11; i17++) {
                        if (((1 << i17) & e10.f10697h) != 0) {
                            if (i14 > 0) {
                                sbX.append(", ");
                            }
                            sbX.append(rVar.c(i17));
                            i16++;
                        }
                    }
                    String string2 = sbX.toString();
                    kotlin.jvm.internal.h.f(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(rVar);
                    sb3.append(". Not all arguments were provided. Missing ");
                    androidx.compose.foundation.text.o.z(i14, " int arguments (", string, ") and ", sb3);
                    androidx.compose.foundation.text.o.D(i16, " object arguments (", string2, ").", sb3);
                    throw null;
                }
            }
            this.f10801d.add(obj);
            InterfaceC0710u0 interfaceC0710u0 = (InterfaceC0710u0) obj;
            if (this.f10797O) {
                B0 b11 = this.f10790H;
                int i18 = b11.f10620s;
                if (i18 > b11.f10622u + 1) {
                    int i19 = i18 - 1;
                    int iX = b11.x(i19, b11.f10606b);
                    while (true) {
                        i10 = i19;
                        i19 = iX;
                        b10 = this.f10790H;
                        if (i19 == b10.f10622u || i19 < 0) {
                            break;
                        } else {
                            iX = b10.x(i19, b10.f10606b);
                        }
                    }
                    c0661bA = b10.b(i10);
                }
            } else {
                y0 y0Var2 = this.f10788F;
                int i20 = y0Var2.f10999g;
                if (i20 > y0Var2.f11001i + 1) {
                    int i21 = i20 - 1;
                    int i22 = y0Var2.f10995b[(i21 * 5) + 2];
                    while (true) {
                        i3 = i21;
                        i21 = i22;
                        y0Var = this.f10788F;
                        if (i21 == y0Var.f11001i || i21 < 0) {
                            break;
                        } else {
                            i22 = y0Var.f10995b[(i21 * 5) + 2];
                        }
                    }
                    c0661bA = y0Var.a(i3);
                }
            }
            v0 v0Var = new v0();
            v0Var.f10988a = interfaceC0710u0;
            v0Var.f10989b = c0661bA;
            obj = v0Var;
        }
        e0(obj);
    }

    public final boolean e(long j) {
        Object objC = C();
        if ((objC instanceof Long) && j == ((Number) objC).longValue()) {
            return false;
        }
        e0(Long.valueOf(j));
        return true;
    }

    public final void e0(Object obj) {
        int i3;
        int i10;
        int i11;
        if (this.f10797O) {
            B0 b10 = this.f10790H;
            if (b10.f10615n > 0) {
                b10.s(1, b10.f10622u);
            }
            Object[] objArr = b10.c;
            int i12 = b10.f10612i;
            b10.f10612i = i12 + 1;
            Object obj2 = objArr[b10.g(i12)];
            int i13 = b10.f10612i;
            if (i13 <= b10.j) {
                b10.c[b10.g(i13 - 1)] = obj;
                return;
            } else {
                C0663c.u("Writing to an invalid slot");
                throw null;
            }
        }
        y0 y0Var = this.f10788F;
        boolean z10 = y0Var.f11004n;
        C0666b c0666b = this.f10794L;
        if (!z10) {
            C0661b c0661bA = y0Var.a(y0Var.f11001i);
            androidx.compose.runtime.changelist.E e10 = c0666b.f10700b.f10698a;
            C0669e c0669e = C0669e.c;
            int i14 = c0669e.f10687b;
            e10.j(c0669e);
            p058e3.a.C(e10, 0, c0661bA);
            p058e3.a.C(e10, 1, obj);
            int i15 = e10.f10696g;
            int i16 = c0669e.f10686a;
            if (i15 == androidx.compose.runtime.changelist.E.b(e10, i16) && e10.f10697h == androidx.compose.runtime.changelist.E.b(e10, i14)) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            int i17 = 0;
            for (int i18 = 0; i18 < i16; i18++) {
                if (((1 << i18) & e10.f10696g) != 0) {
                    if (i17 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(c0669e.b(i18));
                    i17++;
                }
            }
            String string = sb2.toString();
            StringBuilder sbX = androidx.compose.foundation.text.o.x(string, "StringBuilder().apply(builderAction).toString()");
            int i19 = 0;
            int i20 = 0;
            while (i19 < i14) {
                int i21 = i14;
                if (((1 << i19) & e10.f10697h) != 0) {
                    if (i17 > 0) {
                        sbX.append(", ");
                    }
                    sbX.append(c0669e.c(i19));
                    i20++;
                }
                i19++;
                i14 = i21;
            }
            String string2 = sbX.toString();
            kotlin.jvm.internal.h.f(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(c0669e);
            sb3.append(". Not all arguments were provided. Missing ");
            androidx.compose.foundation.text.o.z(i17, " int arguments (", string, ") and ", sb3);
            androidx.compose.foundation.text.o.D(i20, " object arguments (", string2, ").", sb3);
            throw null;
        }
        int iR = (y0Var.f11002l - C0663c.r(y0Var.f11001i, y0Var.f10995b)) - 1;
        if (c0666b.f10699a.f10788F.f11001i - c0666b.f10703f >= 0) {
            c0666b.d(true);
            androidx.compose.runtime.changelist.E e11 = c0666b.f10700b.f10698a;
            androidx.compose.runtime.changelist.m mVar = androidx.compose.runtime.changelist.m.f10713g;
            e11.j(mVar);
            p058e3.a.C(e11, 0, obj);
            p058e3.a.B(e11, 0, iR);
            if (e11.f10696g == androidx.compose.runtime.changelist.E.b(e11, 1) && e11.f10697h == androidx.compose.runtime.changelist.E.b(e11, 1)) {
                return;
            }
            StringBuilder sb4 = new StringBuilder();
            if ((e11.f10696g & 1) != 0) {
                sb4.append(mVar.b(0));
                i3 = 1;
            } else {
                i3 = 0;
            }
            String string3 = sb4.toString();
            StringBuilder sbX2 = androidx.compose.foundation.text.o.x(string3, "StringBuilder().apply(builderAction).toString()");
            if ((e11.f10697h & 1) != 0) {
                if (i3 > 0) {
                    sbX2.append(", ");
                }
                sbX2.append(mVar.c(0));
                i10 = 1;
            } else {
                i10 = 0;
            }
            String string4 = sbX2.toString();
            kotlin.jvm.internal.h.f(string4, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb5 = new StringBuilder("Error while pushing ");
            sb5.append(mVar);
            sb5.append(". Not all arguments were provided. Missing ");
            androidx.compose.foundation.text.o.z(i3, " int arguments (", string3, ") and ", sb5);
            androidx.compose.foundation.text.o.D(i10, " object arguments (", string4, ").", sb5);
            throw null;
        }
        y0 y0Var2 = this.f10788F;
        C0661b c0661bA2 = y0Var2.a(y0Var2.f11001i);
        androidx.compose.runtime.changelist.E e12 = c0666b.f10700b.f10698a;
        androidx.compose.runtime.changelist.m mVar2 = androidx.compose.runtime.changelist.m.f10712f;
        e12.j(mVar2);
        p058e3.a.C(e12, 0, obj);
        p058e3.a.C(e12, 1, c0661bA2);
        p058e3.a.B(e12, 0, iR);
        if (e12.f10696g == androidx.compose.runtime.changelist.E.b(e12, 1) && e12.f10697h == androidx.compose.runtime.changelist.E.b(e12, 2)) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        if ((e12.f10696g & 1) != 0) {
            sb6.append(mVar2.b(0));
            i11 = 1;
        } else {
            i11 = 0;
        }
        String string5 = sb6.toString();
        StringBuilder sbX3 = androidx.compose.foundation.text.o.x(string5, "StringBuilder().apply(builderAction).toString()");
        int i22 = 0;
        int i23 = 0;
        for (int i24 = 2; i23 < i24; i24 = 2) {
            if (((1 << i23) & e12.f10697h) != 0) {
                if (i11 > 0) {
                    sbX3.append(", ");
                }
                sbX3.append(mVar2.c(i23));
                i22++;
            }
            i23++;
        }
        String string6 = sbX3.toString();
        kotlin.jvm.internal.h.f(string6, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb7 = new StringBuilder("Error while pushing ");
        sb7.append(mVar2);
        sb7.append(". Not all arguments were provided. Missing ");
        androidx.compose.foundation.text.o.z(i11, " int arguments (", string5, ") and ", sb7);
        androidx.compose.foundation.text.o.D(i22, " object arguments (", string6, ").", sb7);
        throw null;
    }

    public final boolean f(Object obj) {
        if (kotlin.jvm.internal.h.b(C(), obj)) {
            return false;
        }
        e0(obj);
        return true;
    }

    public final int f0(int i3) {
        int i10;
        if (i3 >= 0) {
            int[] iArr = this.f10809n;
            return (iArr == null || (i10 = iArr[i3]) < 0) ? C0663c.o(i3, this.f10788F.f10995b) : i10;
        }
        androidx.collection.n nVar = this.f10810o;
        if (nVar == null || nVar.b(i3) < 0) {
            return 0;
        }
        return nVar.c(i3);
    }

    public final boolean g(boolean z10) {
        Object objC = C();
        if ((objC instanceof Boolean) && z10 == ((Boolean) objC).booleanValue()) {
            return false;
        }
        e0(Boolean.valueOf(z10));
        return true;
    }

    public final void g0() {
        if (!this.f10812q) {
            C0663c.u("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f10812q = false;
        if (this.f10797O) {
            C0663c.u("useNode() called while inserting");
            throw null;
        }
        y0 y0Var = this.f10788F;
        Object objI = y0Var.i(y0Var.f11001i);
        C0666b c0666b = this.f10794L;
        c0666b.c();
        c0666b.f10705h.f10663b.add(objI);
        if (this.x && (objI instanceof InterfaceC0679h)) {
            c0666b.b();
            c0666b.f10700b.f10698a.i(androidx.compose.runtime.changelist.B.c);
        }
    }

    public final boolean h(Object obj) {
        if (C() == obj) {
            return false;
        }
        e0(obj);
        return true;
    }

    public final void i() {
        this.f10806i = null;
        this.j = 0;
        this.k = 0;
        this.f10798P = 0;
        this.f10812q = false;
        C0666b c0666b = this.f10794L;
        c0666b.c = false;
        c0666b.f10701d.f9604b = 0;
        c0666b.f10703f = 0;
        this.f10786D.f10663b.clear();
        this.f10809n = null;
        this.f10810o = null;
    }

    public final int j(int i3, int i10, int i11, int i12) {
        int iHashCode;
        Object objB;
        if (i3 == i11) {
            return i12;
        }
        y0 y0Var = this.f10788F;
        int[] iArr = y0Var.f10995b;
        if (C0663c.l(i3, iArr)) {
            Object objJ = y0Var.j(i3, iArr);
            if (objJ != null) {
                iHashCode = objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode();
            } else {
                iHashCode = 0;
            }
        } else {
            int i13 = y0Var.f10995b[i3 * 5];
            iHashCode = (i13 != 207 || (objB = y0Var.b(i3, iArr)) == null || objB.equals(C0681i.f10754a)) ? i13 : objB.hashCode();
        }
        if (iHashCode == 126665345) {
            return iHashCode;
        }
        int i14 = this.f10788F.f10995b[(i3 * 5) + 2];
        if (i14 != i11) {
            i12 = j(i14, D(i14), i11, i12);
        }
        if (C0663c.l(i3, this.f10788F.f10995b)) {
            i10 = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(i12, 3) ^ iHashCode, 3) ^ i10;
    }

    public final Object k(AbstractC0696p0 abstractC0696p0) {
        return C0663c.L(m(), abstractC0696p0);
    }

    public final void l(p051dc.a aVar) {
        int i3;
        int i10;
        int i11;
        int i12;
        if (!this.f10812q) {
            C0663c.u("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f10812q = false;
        if (!this.f10797O) {
            C0663c.u("createNode() can only be called when inserting");
            throw null;
        }
        androidx.compose.foundation.text2.input.internal.k kVar = this.f10808m;
        int i13 = kVar.f9603a[kVar.f9604b - 1];
        B0 b10 = this.f10790H;
        C0661b c0661bB = b10.b(b10.f10622u);
        this.k++;
        C0667c c0667c = this.f10796N;
        androidx.compose.runtime.changelist.E e10 = c0667c.f10708a;
        androidx.compose.runtime.changelist.m mVar = androidx.compose.runtime.changelist.m.f10710d;
        e10.j(mVar);
        p058e3.a.C(e10, 0, aVar);
        p058e3.a.B(e10, 0, i13);
        p058e3.a.C(e10, 1, c0661bB);
        if (e10.f10696g != androidx.compose.runtime.changelist.E.b(e10, 1) || e10.f10697h != androidx.compose.runtime.changelist.E.b(e10, 2)) {
            StringBuilder sb2 = new StringBuilder();
            if ((1 & e10.f10696g) != 0) {
                i3 = 0;
                sb2.append(mVar.b(0));
                i10 = 1;
            } else {
                i3 = 0;
                i10 = 0;
            }
            String string = sb2.toString();
            StringBuilder sbX = androidx.compose.foundation.text.o.x(string, "StringBuilder().apply(builderAction).toString()");
            int i14 = i3;
            while (i3 < 2) {
                if (((1 << i3) & e10.f10697h) != 0) {
                    if (i10 > 0) {
                        sbX.append(", ");
                    }
                    sbX.append(mVar.c(i3));
                    i14++;
                }
                i3++;
            }
            String string2 = sbX.toString();
            kotlin.jvm.internal.h.f(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(mVar);
            sb3.append(". Not all arguments were provided. Missing ");
            androidx.compose.foundation.text.o.z(i10, " int arguments (", string, ") and ", sb3);
            androidx.compose.foundation.text.o.D(i14, " object arguments (", string2, ").", sb3);
            throw null;
        }
        androidx.compose.runtime.changelist.E e11 = c0667c.f10709b;
        androidx.compose.runtime.changelist.m mVar2 = androidx.compose.runtime.changelist.m.f10711e;
        e11.j(mVar2);
        p058e3.a.B(e11, 0, i13);
        p058e3.a.C(e11, 0, c0661bB);
        if (e11.f10696g == androidx.compose.runtime.changelist.E.b(e11, 1) && e11.f10697h == androidx.compose.runtime.changelist.E.b(e11, 1)) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        if ((e11.f10696g & 1) != 0) {
            sb4.append(mVar2.b(0));
            i11 = 1;
        } else {
            i11 = 0;
        }
        String string3 = sb4.toString();
        StringBuilder sbX2 = androidx.compose.foundation.text.o.x(string3, "StringBuilder().apply(builderAction).toString()");
        if ((e11.f10697h & 1) != 0) {
            if (i11 > 0) {
                sbX2.append(", ");
            }
            sbX2.append(mVar2.c(0));
            i12 = 1;
        } else {
            i12 = 0;
        }
        String string4 = sbX2.toString();
        kotlin.jvm.internal.h.f(string4, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder("Error while pushing ");
        sb5.append(mVar2);
        sb5.append(". Not all arguments were provided. Missing ");
        androidx.compose.foundation.text.o.z(i11, " int arguments (", string3, ") and ", sb5);
        androidx.compose.foundation.text.o.D(i12, " object arguments (", string4, ").", sb5);
        throw null;
    }

    public final InterfaceC0688l0 m() {
        InterfaceC0688l0 interfaceC0688l0;
        Object obj;
        Object obj2;
        int i3;
        InterfaceC0688l0 interfaceC0688l1 = this.f10792J;
        if (interfaceC0688l1 != null) {
            return interfaceC0688l1;
        }
        int i10 = this.f10788F.f11001i;
        C0664c0 c0664c0 = C0663c.c;
        if (this.f10797O && this.f10791I) {
            int iX = this.f10790H.f10622u;
            while (iX > 0) {
                B0 b10 = this.f10790H;
                if (b10.f10606b[b10.p(iX) * 5] == 202) {
                    B0 b11 = this.f10790H;
                    int iP = b11.p(iX);
                    int i11 = 0;
                    if (C0663c.l(iP, b11.f10606b)) {
                        Object[] objArr = b11.c;
                        int[] iArr = b11.f10606b;
                        int i12 = iP * 5;
                        int i13 = iArr[i12 + 4];
                        switch (iArr[i12 + 1] >> 30) {
                            case 0:
                                i3 = 0;
                                break;
                            case 1:
                            case 2:
                            case 4:
                                i3 = 1;
                                break;
                            case 3:
                            case 5:
                            case 6:
                                i3 = 2;
                                break;
                            default:
                                i3 = 3;
                                break;
                        }
                        obj = objArr[i3 + i13];
                    } else {
                        obj = null;
                    }
                    if (kotlin.jvm.internal.h.b(obj, c0664c0)) {
                        B0 b12 = this.f10790H;
                        int iP2 = b12.p(iX);
                        if (C0663c.k(iP2, b12.f10606b)) {
                            Object[] objArr2 = b12.c;
                            int[] iArr2 = b12.f10606b;
                            int iF = b12.f(iP2, iArr2);
                            switch (iArr2[(iP2 * 5) + 1] >> 29) {
                                case 0:
                                    break;
                                case 1:
                                case 2:
                                case 4:
                                    i11 = 1;
                                    break;
                                case 3:
                                case 5:
                                case 6:
                                    i11 = 2;
                                    break;
                                default:
                                    i11 = 3;
                                    break;
                            }
                            obj2 = objArr2[i11 + iF];
                        } else {
                            obj2 = C0681i.f10754a;
                        }
                        kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        InterfaceC0688l0 interfaceC0688l2 = (InterfaceC0688l0) obj2;
                        this.f10792J = interfaceC0688l2;
                        return interfaceC0688l2;
                    }
                }
                B0 b13 = this.f10790H;
                iX = b13.x(iX, b13.f10606b);
            }
        }
        if (this.f10788F.c > 0) {
            while (i10 > 0) {
                y0 y0Var = this.f10788F;
                int[] iArr3 = y0Var.f10995b;
                int i14 = i10 * 5;
                if (iArr3[i14] == 202 && kotlin.jvm.internal.h.b(y0Var.j(i10, iArr3), c0664c0)) {
                    org.bouncycastle.jcajce.util.a aVar = this.f10816u;
                    if (aVar == null || (interfaceC0688l0 = (InterfaceC0688l0) ((SparseArray) aVar.f36565b).get(i10)) == null) {
                        y0 y0Var2 = this.f10788F;
                        Object objB = y0Var2.b(i10, y0Var2.f10995b);
                        kotlin.jvm.internal.h.e(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        interfaceC0688l0 = (InterfaceC0688l0) objB;
                    }
                    this.f10792J = interfaceC0688l0;
                    return interfaceC0688l0;
                }
                i10 = this.f10788F.f10995b[i14 + 2];
            }
        }
        InterfaceC0688l0 interfaceC0688l3 = this.f10815t;
        this.f10792J = interfaceC0688l3;
        return interfaceC0688l3;
    }

    public final void n(boolean z10) {
        if (this.k != 0) {
            C0663c.u("No nodes can be emitted before calling dactivateToEndGroup");
            throw null;
        }
        if (this.f10797O) {
            return;
        }
        if (!z10) {
            M();
            return;
        }
        y0 y0Var = this.f10788F;
        int i3 = y0Var.f10999g;
        int i10 = y0Var.f11000h;
        C0666b c0666b = this.f10794L;
        c0666b.getClass();
        c0666b.d(false);
        c0666b.f10700b.f10698a.i(C0670f.c);
        C0663c.q(this.f10813r, i3, i10);
        this.f10788F.m();
    }

    public final void o(C0165e c0165e, androidx.compose.runtime.internal.a aVar) {
        long[] jArr;
        Object obj;
        int i3;
        C0664c0 c0664c0 = C0663c.f10677a;
        Object obj2 = null;
        if (this.f10787E) {
            C0663c.u("Reentrant composition is not supported");
            throw null;
        }
        Trace.beginSection("Compose:recompose");
        try {
            this.f10783A = androidx.compose.runtime.snapshots.l.k().d();
            this.f10816u = null;
            androidx.collection.t tVar = (androidx.collection.t) c0165e.f234b;
            Object[] objArr = tVar.f8094b;
            Object[] objArr2 = tVar.c;
            long[] jArr2 = tVar.f8093a;
            int length = jArr2.length - 2;
            ArrayList arrayList = this.f10813r;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j = jArr2[i10];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8;
                        int i12 = 8 - ((~(i10 - length)) >>> 31);
                        obj = obj2;
                        int i13 = 0;
                        while (i13 < i12) {
                            if ((j & 255) < 128) {
                                int i14 = (i10 << 3) + i13;
                                Object obj3 = objArr[i14];
                                Object obj4 = objArr2[i14];
                                i3 = i11;
                                kotlin.jvm.internal.h.e(obj3, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                                C0661b c0661b = ((C0699r0) obj3).c;
                                if (c0661b != null) {
                                    int i15 = c0661b.f10676a;
                                    C0699r0 c0699r0 = (C0699r0) obj3;
                                    if (obj4 == T.f10670e) {
                                        obj4 = obj;
                                    }
                                    arrayList.add(new M(c0699r0, i15, obj4));
                                }
                            } else {
                                i3 = i11;
                            }
                            j >>= i3;
                            i13++;
                            i11 = i3;
                            jArr2 = jArr2;
                        }
                        jArr = jArr2;
                        if (i12 != i11) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                        obj = obj2;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                    obj2 = obj;
                    jArr2 = jArr;
                }
            }
            kotlin.collections.x.k0(arrayList, C0663c.f10681f);
            this.j = 0;
            this.f10787E = true;
            try {
                Y();
                Object objC = C();
                if (objC != aVar && aVar != null) {
                    e0(aVar);
                }
                C0689m c0689m = this.f10785C;
                androidx.compose.runtime.collection.d dVarY = C0663c.y();
                try {
                    dVarY.b(c0689m);
                    if (aVar != null) {
                        Q(200, c0664c0);
                        C0663c.F(this, aVar);
                        q(false);
                    } else if (!this.f10817v || objC == null || objC.equals(C0681i.f10754a)) {
                        L();
                    } else {
                        Q(200, c0664c0);
                        kotlin.jvm.internal.n.e(2, objC);
                        C0663c.F(this, (Function2) objC);
                        q(false);
                    }
                    dVarY.m(dVarY.c - 1);
                    u();
                    this.f10787E = false;
                    arrayList.clear();
                    C0663c.P(this.f10790H.f10623v);
                    w();
                    Trace.endSection();
                } catch (Throwable th) {
                    dVarY.m(dVarY.c - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                this.f10787E = false;
                arrayList.clear();
                a();
                C0663c.P(this.f10790H.f10623v);
                w();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    public final void p(int i3, int i10) {
        if (i3 <= 0 || i3 == i10) {
            return;
        }
        p(this.f10788F.f10995b[(i3 * 5) + 2], i10);
        if (C0663c.m(i3, this.f10788F.f10995b)) {
            Object objI = this.f10788F.i(i3);
            C0666b c0666b = this.f10794L;
            c0666b.c();
            c0666b.f10705h.f10663b.add(objI);
        }
    }

    /* JADX WARN: Code duplicated, block: B:168:0x03de  */
    /* JADX WARN: Code duplicated, block: B:247:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:249:0x05f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:250:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:255:0x0618  */
    /* JADX WARN: Code duplicated, block: B:257:0x0624 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:258:0x0626  */
    /* JADX WARN: Code duplicated, block: B:301:0x073a  */
    /* JADX WARN: Code duplicated, block: B:375:0x08f5  */
    /* JADX WARN: Code duplicated, block: B:453:0x0607 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:456:0x0632 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void q(boolean z10) {
        int iHashCode;
        androidx.compose.foundation.text2.input.internal.k kVar;
        int i3;
        int i10;
        Throwable th;
        C0691n c0691n;
        int i11;
        int i12;
        C0691n c0691n2;
        androidx.compose.runtime.changelist.E e10;
        androidx.compose.runtime.changelist.n nVar;
        int i13;
        int i14;
        int i15;
        StringBuilder sb2;
        int i16;
        int i17;
        StringBuilder sbX;
        int i18;
        int i19;
        int i20;
        androidx.compose.foundation.text2.input.internal.k kVar2;
        int i21;
        C0686k0 c0686k0;
        HashSet hashSet;
        int i22;
        int i23;
        int i24;
        ArrayList arrayList;
        int i25;
        int i26;
        int i27;
        Object[] objArr;
        int i28;
        int i29;
        Object[] objArr2;
        long[] jArr;
        long j;
        long[] jArr2;
        Object obj;
        Object obj2;
        int iHashCode2;
        int i30;
        int i31;
        androidx.compose.foundation.text2.input.internal.k kVar3 = this.f10808m;
        int i32 = 2;
        int i33 = kVar3.f9603a[kVar3.f9604b - 2] - 1;
        boolean z11 = this.f10797O;
        T t3 = C0681i.f10754a;
        if (z11) {
            B0 b10 = this.f10790H;
            int i34 = b10.f10622u;
            int i35 = b10.f10606b[b10.p(i34) * 5];
            B0 b11 = this.f10790H;
            int iP = b11.p(i34);
            if (C0663c.l(iP, b11.f10606b)) {
                Object[] objArr3 = b11.c;
                int[] iArr = b11.f10606b;
                int i36 = iP * 5;
                int i37 = iArr[i36 + 4];
                switch (iArr[i36 + 1] >> 30) {
                    case 0:
                        i31 = 0;
                        break;
                    case 1:
                    case 2:
                    case 4:
                        i31 = 1;
                        break;
                    case 3:
                    case 5:
                    case 6:
                        i31 = 2;
                        break;
                    default:
                        i31 = 3;
                        break;
                }
                obj = objArr3[i31 + i37];
            } else {
                obj = null;
            }
            B0 b12 = this.f10790H;
            int iP2 = b12.p(i34);
            if (C0663c.k(iP2, b12.f10606b)) {
                Object[] objArr4 = b12.c;
                int[] iArr2 = b12.f10606b;
                int iF = b12.f(iP2, iArr2);
                switch (iArr2[(iP2 * 5) + 1] >> 29) {
                    case 0:
                        i30 = 0;
                        break;
                    case 1:
                    case 2:
                    case 4:
                        i30 = 1;
                        break;
                    case 3:
                    case 5:
                    case 6:
                        i30 = 2;
                        break;
                    default:
                        i30 = 3;
                        break;
                }
                obj2 = objArr4[i30 + iF];
            } else {
                obj2 = t3;
            }
            if (obj != null) {
                iHashCode2 = Integer.hashCode(obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode()) ^ Integer.rotateRight(this.f10798P, 3);
            } else if (obj2 == null || i35 != 207 || obj2.equals(t3)) {
                iHashCode2 = Integer.rotateRight(i33 ^ this.f10798P, 3) ^ Integer.hashCode(i35);
            } else {
                this.f10798P = Integer.rotateRight(Integer.rotateRight(i33 ^ this.f10798P, 3) ^ Integer.hashCode(obj2.hashCode()), 3);
            }
            this.f10798P = Integer.rotateRight(iHashCode2, 3);
        } else {
            y0 y0Var = this.f10788F;
            int i38 = y0Var.f11001i;
            int[] iArr3 = y0Var.f10995b;
            int i39 = iArr3[i38 * 5];
            Object objJ = y0Var.j(i38, iArr3);
            y0 y0Var2 = this.f10788F;
            Object objB = y0Var2.b(i38, y0Var2.f10995b);
            if (objJ != null) {
                iHashCode = Integer.hashCode(objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode()) ^ Integer.rotateRight(this.f10798P, 3);
            } else if (objB == null || i39 != 207 || objB.equals(t3)) {
                iHashCode = Integer.rotateRight(i33 ^ this.f10798P, 3) ^ Integer.hashCode(i39);
            } else {
                this.f10798P = Integer.rotateRight(Integer.rotateRight(i33 ^ this.f10798P, 3) ^ Integer.hashCode(objB.hashCode()), 3);
            }
            this.f10798P = Integer.rotateRight(iHashCode, 3);
        }
        int i40 = this.k;
        C0686k0 c0686k1 = this.f10806i;
        ArrayList arrayList2 = this.f10813r;
        C0666b c0666b = this.f10794L;
        if (c0686k1 != null) {
            androidx.collection.p pVar = c0686k1.f10772e;
            int i41 = c0686k1.f10770b;
            ArrayList arrayList3 = c0686k1.f10769a;
            if (arrayList3.size() > 0) {
                ArrayList arrayList4 = c0686k1.f10771d;
                i10 = -1;
                th = null;
                HashSet hashSet2 = new HashSet(arrayList4.size());
                int size = arrayList4.size();
                int i42 = 0;
                while (i42 < size) {
                    hashSet2.add(arrayList4.get(i42));
                    i42++;
                    i32 = i32;
                }
                i3 = i32;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size2 = arrayList4.size();
                int size3 = arrayList3.size();
                int i43 = 0;
                int i44 = 0;
                int i45 = 0;
                while (i43 < size3) {
                    O o3 = (O) arrayList3.get(i43);
                    if (hashSet2.contains(o3)) {
                        kVar2 = kVar3;
                        i21 = i43;
                        if (!linkedHashSet.contains(o3)) {
                            int i46 = i44;
                            if (i46 < size2) {
                                O o5 = (O) arrayList4.get(i46);
                                if (o5 != o3) {
                                    J j2 = (J) pVar.b(o5.c);
                                    int i47 = j2 != null ? j2.f10639b : -1;
                                    linkedHashSet.add(o5);
                                    i25 = i45;
                                    if (i47 != i25) {
                                        J j3 = (J) pVar.b(o5.c);
                                        int i48 = j3 != null ? j3.c : o5.f10656d;
                                        c0686k0 = c0686k1;
                                        int i49 = i47 + i41;
                                        hashSet = hashSet2;
                                        int i50 = i25 + i41;
                                        if (i48 > 0) {
                                            i22 = size2;
                                            int i51 = c0666b.f10707l;
                                            if (i51 > 0) {
                                                i23 = size3;
                                                if (c0666b.j == i49 - i51 && c0666b.k == i50 - i51) {
                                                    c0666b.f10707l = i51 + i48;
                                                }
                                            } else {
                                                i23 = size3;
                                            }
                                            c0666b.c();
                                            c0666b.j = i49;
                                            c0666b.k = i50;
                                            c0666b.f10707l = i48;
                                        } else {
                                            i22 = size2;
                                            i23 = size3;
                                            c0666b.getClass();
                                        }
                                        if (i47 > i25) {
                                            Object[] objArr5 = pVar.c;
                                            long[] jArr3 = pVar.f8072a;
                                            int length = jArr3.length - 2;
                                            if (length >= 0) {
                                                int i52 = i48;
                                                int i53 = 0;
                                                while (true) {
                                                    long j9 = jArr3[i53];
                                                    i24 = i41;
                                                    arrayList = arrayList3;
                                                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i54 = 8 - ((~(i53 - length)) >>> 31);
                                                        int i55 = 0;
                                                        while (i55 < i54) {
                                                            if ((j9 & 255) < 128) {
                                                                j = j9;
                                                                J j10 = (J) objArr5[(i53 << 3) + i55];
                                                                int i56 = j10.f10639b;
                                                                jArr2 = jArr3;
                                                                if (i47 <= i56 && i56 < i47 + i52) {
                                                                    j10.f10639b = (i56 - i47) + i25;
                                                                } else if (i25 <= i56 && i56 < i47) {
                                                                    j10.f10639b = i56 + i52;
                                                                }
                                                            } else {
                                                                j = j9;
                                                                jArr2 = jArr3;
                                                            }
                                                            j9 = j >> 8;
                                                            i55++;
                                                            jArr3 = jArr2;
                                                        }
                                                        jArr = jArr3;
                                                        if (i54 == 8) {
                                                        }
                                                    } else {
                                                        jArr = jArr3;
                                                    }
                                                    if (i53 != length) {
                                                        i53++;
                                                        i41 = i24;
                                                        arrayList3 = arrayList;
                                                        jArr3 = jArr;
                                                    }
                                                }
                                            }
                                        } else {
                                            int i57 = i48;
                                            i24 = i41;
                                            arrayList = arrayList3;
                                            if (i25 > i47) {
                                                Object[] objArr6 = pVar.c;
                                                long[] jArr4 = pVar.f8072a;
                                                int length2 = jArr4.length - 2;
                                                if (length2 >= 0) {
                                                    int i58 = 0;
                                                    while (true) {
                                                        long j11 = jArr4[i58];
                                                        Object[] objArr7 = objArr6;
                                                        long[] jArr5 = jArr4;
                                                        if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i59 = 8 - ((~(i58 - length2)) >>> 31);
                                                            int i60 = 0;
                                                            while (i60 < i59) {
                                                                if ((j11 & 255) < 128) {
                                                                    i28 = i60;
                                                                    J j12 = (J) objArr7[(i58 << 3) + i60];
                                                                    objArr2 = objArr7;
                                                                    int i61 = j12.f10639b;
                                                                    i29 = i47;
                                                                    if (i47 <= i61 && i61 < i29 + i57) {
                                                                        j12.f10639b = (i61 - i29) + i25;
                                                                    } else if (i29 + 1 <= i61 && i61 < i25) {
                                                                        j12.f10639b = i61 - i57;
                                                                    }
                                                                } else {
                                                                    i28 = i60;
                                                                    i29 = i47;
                                                                    objArr2 = objArr7;
                                                                }
                                                                j11 >>= 8;
                                                                i60 = i28 + 1;
                                                                objArr7 = objArr2;
                                                                i47 = i29;
                                                            }
                                                            i27 = i47;
                                                            objArr = objArr7;
                                                            if (i59 == 8) {
                                                            }
                                                        } else {
                                                            i27 = i47;
                                                            objArr = objArr7;
                                                        }
                                                        if (i58 != length2) {
                                                            i58++;
                                                            jArr4 = jArr5;
                                                            objArr6 = objArr;
                                                            i47 = i27;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        i26 = i21;
                                    } else {
                                        c0686k0 = c0686k1;
                                        hashSet = hashSet2;
                                        i22 = size2;
                                        i23 = size3;
                                    }
                                    i24 = i41;
                                    arrayList = arrayList3;
                                    i26 = i21;
                                } else {
                                    c0686k0 = c0686k1;
                                    hashSet = hashSet2;
                                    i22 = size2;
                                    i23 = size3;
                                    i24 = i41;
                                    arrayList = arrayList3;
                                    i25 = i45;
                                    i26 = i21 + 1;
                                }
                                i44 = i46 + 1;
                                J j13 = (J) pVar.b(o5.c);
                                int i62 = i25 + (j13 != null ? j13.c : o5.f10656d);
                                i43 = i26;
                                linkedHashSet = linkedHashSet;
                                c0686k1 = c0686k0;
                                hashSet2 = hashSet;
                                size2 = i22;
                                size3 = i23;
                                i41 = i24;
                                arrayList3 = arrayList;
                                i45 = i62;
                                kVar3 = kVar2;
                            } else {
                                i44 = i46;
                                kVar3 = kVar2;
                                i43 = i21;
                            }
                        }
                    } else {
                        kVar2 = kVar3;
                        J j14 = (J) pVar.b(o3.c);
                        int i63 = j14 != null ? j14.f10639b : -1;
                        int i64 = o3.c;
                        i21 = i43;
                        c0666b.e(i63 + i41, o3.f10656d);
                        c0686k1.a(i64, 0);
                        c0666b.f10703f = (i64 - c0666b.f10699a.f10788F.f10999g) + c0666b.f10703f;
                        this.f10788F.k(i64);
                        G();
                        this.f10788F.l();
                        C0663c.q(arrayList2, i64, this.f10788F.f10995b[(i64 * 5) + 3] + i64);
                    }
                    i43 = i21 + 1;
                    kVar3 = kVar2;
                }
                kVar = kVar3;
                c0666b.c();
                if (arrayList3.size() > 0) {
                    y0 y0Var3 = this.f10788F;
                    c0666b.f10703f = (y0Var3.f11000h - c0666b.f10699a.f10788F.f10999g) + c0666b.f10703f;
                    y0Var3.m();
                }
            } else {
                kVar = kVar3;
                i3 = 2;
                i10 = -1;
                th = null;
            }
        } else {
            kVar = kVar3;
            i3 = 2;
            i10 = -1;
            th = null;
        }
        int i65 = this.j;
        while (true) {
            y0 y0Var4 = this.f10788F;
            if (y0Var4.k <= 0 && (i20 = y0Var4.f10999g) != y0Var4.f11000h) {
                G();
                c0666b.e(i65, this.f10788F.l());
                C0663c.q(arrayList2, i20, this.f10788F.f10999g);
                i40 = i40;
            }
        }
        boolean z12 = this.f10797O;
        if (z12) {
            if (z10) {
                C0667c c0667c = this.f10796N;
                androidx.compose.runtime.changelist.E e11 = c0667c.f10709b;
                if (!e11.g()) {
                    C0663c.u("Cannot end node insertion, there are no pending operations that can be realized.");
                    throw th;
                }
                androidx.compose.runtime.changelist.E e12 = c0667c.f10708a;
                if (e11.f()) {
                    throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
                }
                androidx.compose.runtime.changelist.C[] cArr = e11.f10691a;
                int i66 = e11.f10692b - 1;
                e11.f10692b = i66;
                androidx.compose.runtime.changelist.C c = cArr[i66];
                kotlin.jvm.internal.h.d(c);
                int i67 = c.f10686a;
                i11 = -2;
                int i68 = c.f10687b;
                e11.f10691a[e11.f10692b] = th;
                e12.j(c);
                int i69 = e11.f10695f;
                int i70 = e12.f10695f;
                int i71 = i69;
                int i72 = 0;
                while (i72 < i68) {
                    i70--;
                    int i73 = i71 - 1;
                    int i74 = i72;
                    Object[] objArr8 = e12.f10694e;
                    Object[] objArr9 = e11.f10694e;
                    objArr8[i70] = objArr9[i73];
                    objArr9[i73] = th;
                    i72 = i74 + 1;
                    i71 = i73;
                }
                int i75 = e11.f10693d;
                int i76 = e12.f10693d;
                int i77 = i75;
                int i78 = 0;
                while (i78 < i67) {
                    i76--;
                    int i79 = i77 - 1;
                    int i80 = i78;
                    int[] iArr4 = e12.c;
                    int[] iArr5 = e11.c;
                    iArr4[i76] = iArr5[i79];
                    iArr5[i79] = 0;
                    i78 = i80 + 1;
                    i77 = i79;
                }
                e11.f10695f -= i68;
                e11.f10693d -= i67;
                i40 = 1;
            } else {
                i11 = -2;
            }
            y0 y0Var5 = this.f10788F;
            int i81 = y0Var5.k;
            if (i81 <= 0) {
                C0663c.T("Unbalanced begin/end empty");
                throw th;
            }
            y0Var5.k = i81 - 1;
            B0 b13 = this.f10790H;
            int i82 = b13.f10622u;
            b13.i();
            if (this.f10788F.k > 0) {
                c0691n2 = this;
            } else {
                int i83 = (-2) - i82;
                this.f10790H.j();
                this.f10790H.e(true);
                C0661b c0661b = this.f10795M;
                if (this.f10796N.f10708a.f()) {
                    z0 z0Var = this.f10789G;
                    c0666b.b();
                    c0666b.d(false);
                    androidx.compose.foundation.text2.input.internal.k kVar4 = c0666b.f10701d;
                    y0 y0Var6 = c0666b.f10699a.f10788F;
                    if (y0Var6.c > 0) {
                        int i84 = y0Var6.f11001i;
                        i12 = i83;
                        int i85 = kVar4.f9604b;
                        if ((i85 > 0 ? kVar4.f9603a[i85 - 1] : i11) != i84) {
                            if (!c0666b.c && c0666b.f10702e) {
                                c0666b.d(false);
                                c0666b.f10700b.f10698a.i(androidx.compose.runtime.changelist.l.c);
                                c0666b.c = true;
                            }
                            if (i84 > 0) {
                                C0661b c0661bA = y0Var6.a(i84);
                                kVar4.d(i84);
                                c0666b.d(false);
                                androidx.compose.runtime.changelist.E e13 = c0666b.f10700b.f10698a;
                                androidx.compose.runtime.changelist.k kVar5 = androidx.compose.runtime.changelist.k.c;
                                int i86 = kVar5.f10687b;
                                e13.j(kVar5);
                                p058e3.a.C(e13, 0, c0661bA);
                                int i87 = e13.f10696g;
                                int i88 = kVar5.f10686a;
                                if (i87 != androidx.compose.runtime.changelist.E.b(e13, i88) || e13.f10697h != androidx.compose.runtime.changelist.E.b(e13, i86)) {
                                    int i89 = 1;
                                    StringBuilder sb3 = new StringBuilder();
                                    int i90 = 0;
                                    int i91 = 0;
                                    while (i90 < i88) {
                                        if (((i89 << i90) & e13.f10696g) != 0) {
                                            if (i91 > 0) {
                                                sb3.append(", ");
                                            }
                                            sb3.append(kVar5.b(i90));
                                            i91++;
                                        }
                                        i90++;
                                        i89 = 1;
                                    }
                                    String string = sb3.toString();
                                    StringBuilder sbX2 = androidx.compose.foundation.text.o.x(string, "StringBuilder().apply(builderAction).toString()");
                                    int i92 = 0;
                                    int i93 = 0;
                                    while (i92 < i86) {
                                        int i94 = i86;
                                        if (((1 << i92) & e13.f10697h) != 0) {
                                            if (i91 > 0) {
                                                sbX2.append(", ");
                                            }
                                            sbX2.append(kVar5.c(i92));
                                            i93++;
                                        }
                                        i92++;
                                        i86 = i94;
                                    }
                                    String string2 = sbX2.toString();
                                    kotlin.jvm.internal.h.f(string2, "StringBuilder().apply(builderAction).toString()");
                                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                                    sb4.append(kVar5);
                                    sb4.append(". Not all arguments were provided. Missing ");
                                    androidx.compose.foundation.text.o.z(i91, " int arguments (", string, ") and ", sb4);
                                    androidx.compose.foundation.text.o.D(i93, " object arguments (", string2, ").", sb4);
                                    throw th;
                                }
                                c0666b.c = true;
                            }
                        }
                        c0666b.c();
                        e10 = c0666b.f10700b.f10698a;
                        nVar = androidx.compose.runtime.changelist.n.c;
                        i13 = nVar.f10687b;
                        e10.j(nVar);
                        p058e3.a.C(e10, 0, c0661b);
                        p058e3.a.C(e10, 1, z0Var);
                        i14 = e10.f10696g;
                        i15 = nVar.f10686a;
                        if (i14 == androidx.compose.runtime.changelist.E.b(e10, i15) || e10.f10697h != androidx.compose.runtime.changelist.E.b(e10, i13)) {
                            sb2 = new StringBuilder();
                            i16 = 0;
                            i17 = 0;
                            while (i16 < i15) {
                                int i95 = i15;
                                if ((e10.f10696g & (1 << i16)) == 0) {
                                    if (i17 > 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(nVar.b(i16));
                                    i17++;
                                }
                                i16++;
                                i15 = i95;
                            }
                            String string3 = sb2.toString();
                            sbX = androidx.compose.foundation.text.o.x(string3, "StringBuilder().apply(builderAction).toString()");
                            i18 = 0;
                            i19 = 0;
                            while (i18 < i13) {
                                int i96 = i13;
                                if (((1 << i18) & e10.f10697h) == 0) {
                                    if (i17 > 0) {
                                        sbX.append(", ");
                                    }
                                    sbX.append(nVar.c(i18));
                                    i19++;
                                }
                                i18++;
                                i13 = i96;
                            }
                            String string4 = sbX.toString();
                            kotlin.jvm.internal.h.f(string4, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb5 = new StringBuilder("Error while pushing ");
                            sb5.append(nVar);
                            sb5.append(". Not all arguments were provided. Missing ");
                            androidx.compose.foundation.text.o.z(i17, " int arguments (", string3, ") and ", sb5);
                            androidx.compose.foundation.text.o.D(i19, " object arguments (", string4, ").", sb5);
                            throw th;
                        }
                        c0691n2 = this;
                    } else {
                        i12 = i83;
                    }
                    c0666b.c();
                    e10 = c0666b.f10700b.f10698a;
                    nVar = androidx.compose.runtime.changelist.n.c;
                    i13 = nVar.f10687b;
                    e10.j(nVar);
                    p058e3.a.C(e10, 0, c0661b);
                    p058e3.a.C(e10, 1, z0Var);
                    i14 = e10.f10696g;
                    i15 = nVar.f10686a;
                    if (i14 == androidx.compose.runtime.changelist.E.b(e10, i15)) {
                    }
                    sb2 = new StringBuilder();
                    i16 = 0;
                    i17 = 0;
                    while (i16 < i15) {
                        int i97 = i15;
                        if ((e10.f10696g & (1 << i16)) == 0) {
                            if (i17 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(nVar.b(i16));
                            i17++;
                        }
                        i16++;
                        i15 = i97;
                    }
                    String string5 = sb2.toString();
                    sbX = androidx.compose.foundation.text.o.x(string5, "StringBuilder().apply(builderAction).toString()");
                    i18 = 0;
                    i19 = 0;
                    while (i18 < i13) {
                        int i98 = i13;
                        if (((1 << i18) & e10.f10697h) == 0) {
                            if (i17 > 0) {
                                sbX.append(", ");
                            }
                            sbX.append(nVar.c(i18));
                            i19++;
                        }
                        i18++;
                        i13 = i98;
                    }
                    String string6 = sbX.toString();
                    kotlin.jvm.internal.h.f(string6, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb6 = new StringBuilder("Error while pushing ");
                    sb6.append(nVar);
                    sb6.append(". Not all arguments were provided. Missing ");
                    androidx.compose.foundation.text.o.z(i17, " int arguments (", string5, ") and ", sb6);
                    androidx.compose.foundation.text.o.D(i19, " object arguments (", string6, ").", sb6);
                    throw th;
                }
                i12 = i83;
                z0 z0Var2 = this.f10789G;
                C0667c c0667c2 = this.f10796N;
                c0666b.b();
                c0666b.d(false);
                androidx.compose.foundation.text2.input.internal.k kVar6 = c0666b.f10701d;
                y0 y0Var7 = c0666b.f10699a.f10788F;
                if (y0Var7.c > 0) {
                    int i99 = y0Var7.f11001i;
                    int i100 = kVar6.f9604b;
                    if ((i100 > 0 ? kVar6.f9603a[i100 - 1] : i11) != i99) {
                        if (!c0666b.c && c0666b.f10702e) {
                            c0666b.d(false);
                            c0666b.f10700b.f10698a.i(androidx.compose.runtime.changelist.l.c);
                            c0666b.c = true;
                        }
                        if (i99 > 0) {
                            C0661b c0661bA2 = y0Var7.a(i99);
                            kVar6.d(i99);
                            c0666b.d(false);
                            androidx.compose.runtime.changelist.E e14 = c0666b.f10700b.f10698a;
                            androidx.compose.runtime.changelist.k kVar7 = androidx.compose.runtime.changelist.k.c;
                            int i101 = kVar7.f10687b;
                            e14.j(kVar7);
                            p058e3.a.C(e14, 0, c0661bA2);
                            int i102 = e14.f10696g;
                            int i103 = kVar7.f10686a;
                            if (i102 != androidx.compose.runtime.changelist.E.b(e14, i103) || e14.f10697h != androidx.compose.runtime.changelist.E.b(e14, i101)) {
                                int i104 = 1;
                                StringBuilder sb7 = new StringBuilder();
                                int i105 = 0;
                                int i106 = 0;
                                while (i105 < i103) {
                                    if (((i104 << i105) & e14.f10696g) != 0) {
                                        if (i106 > 0) {
                                            sb7.append(", ");
                                        }
                                        sb7.append(kVar7.b(i105));
                                        i106++;
                                    }
                                    i105++;
                                    i104 = 1;
                                }
                                String string7 = sb7.toString();
                                StringBuilder sbX3 = androidx.compose.foundation.text.o.x(string7, "StringBuilder().apply(builderAction).toString()");
                                int i107 = 0;
                                int i108 = 0;
                                while (i107 < i101) {
                                    int i109 = i101;
                                    if (((1 << i107) & e14.f10697h) != 0) {
                                        if (i106 > 0) {
                                            sbX3.append(", ");
                                        }
                                        sbX3.append(kVar7.c(i107));
                                        i108++;
                                    }
                                    i107++;
                                    i101 = i109;
                                }
                                String string8 = sbX3.toString();
                                kotlin.jvm.internal.h.f(string8, "StringBuilder().apply(builderAction).toString()");
                                StringBuilder sb8 = new StringBuilder("Error while pushing ");
                                sb8.append(kVar7);
                                sb8.append(". Not all arguments were provided. Missing ");
                                androidx.compose.foundation.text.o.z(i106, " int arguments (", string7, ") and ", sb8);
                                androidx.compose.foundation.text.o.D(i108, " object arguments (", string8, ").", sb8);
                                throw th;
                            }
                            c0666b.c = true;
                        }
                    } else {
                        c0667c2 = c0667c2;
                    }
                } else {
                    c0667c2 = c0667c2;
                }
                c0666b.c();
                androidx.compose.runtime.changelist.E e15 = c0666b.f10700b.f10698a;
                androidx.compose.runtime.changelist.o oVar = androidx.compose.runtime.changelist.o.c;
                int i110 = oVar.f10687b;
                e15.j(oVar);
                p058e3.a.C(e15, 0, c0661b);
                p058e3.a.C(e15, 1, z0Var2);
                p058e3.a.C(e15, i3, c0667c2);
                int i111 = e15.f10696g;
                int i112 = oVar.f10686a;
                if (i111 != androidx.compose.runtime.changelist.E.b(e15, i112) || e15.f10697h != androidx.compose.runtime.changelist.E.b(e15, i110)) {
                    StringBuilder sb9 = new StringBuilder();
                    int i113 = 0;
                    int i114 = 0;
                    while (i113 < i112) {
                        int i115 = i112;
                        if (((1 << i113) & e15.f10696g) != 0) {
                            if (i114 > 0) {
                                sb9.append(", ");
                            }
                            sb9.append(oVar.b(i113));
                            i114++;
                        }
                        i113++;
                        i112 = i115;
                    }
                    String string9 = sb9.toString();
                    StringBuilder sbX4 = androidx.compose.foundation.text.o.x(string9, "StringBuilder().apply(builderAction).toString()");
                    int i116 = 0;
                    int i117 = 0;
                    while (i116 < i110) {
                        int i118 = i110;
                        if (((1 << i116) & e15.f10697h) != 0) {
                            if (i114 > 0) {
                                sbX4.append(", ");
                            }
                            sbX4.append(oVar.c(i116));
                            i117++;
                        }
                        i116++;
                        i110 = i118;
                    }
                    String string10 = sbX4.toString();
                    kotlin.jvm.internal.h.f(string10, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb10 = new StringBuilder("Error while pushing ");
                    sb10.append(oVar);
                    sb10.append(". Not all arguments were provided. Missing ");
                    androidx.compose.foundation.text.o.z(i114, " int arguments (", string9, ") and ", sb10);
                    androidx.compose.foundation.text.o.D(i117, " object arguments (", string10, ").", sb10);
                    throw th;
                }
                c0691n2 = this;
                c0691n2.f10796N = new C0667c();
                c0691n2.f10797O = false;
                if (c0691n2.c.f11006b == 0) {
                    i40 = i40;
                } else {
                    int i119 = i12;
                    c0691n2.a0(i119, 0);
                    i40 = i40;
                    c0691n2.b0(i119, i40);
                }
            }
            c0691n = c0691n2;
        } else {
            z12 = z12;
            if (z10) {
                c0666b.a();
            }
            y0 y0Var8 = this.f10788F;
            int i120 = y0Var8.f11003m - y0Var8.f11002l;
            if (i120 <= 0) {
                i40 = i40;
            } else if (i120 > 0) {
                c0666b.d(false);
                androidx.compose.foundation.text2.input.internal.k kVar8 = c0666b.f10701d;
                y0 y0Var9 = c0666b.f10699a.f10788F;
                if (y0Var9.c > 0) {
                    int i121 = y0Var9.f11001i;
                    int i122 = kVar8.f9604b;
                    if ((i122 > 0 ? kVar8.f9603a[i122 - 1] : -2) != i121) {
                        if (!c0666b.c && c0666b.f10702e) {
                            c0666b.d(false);
                            c0666b.f10700b.f10698a.i(androidx.compose.runtime.changelist.l.c);
                            c0666b.c = true;
                        }
                        if (i121 > 0) {
                            C0661b c0661bA3 = y0Var9.a(i121);
                            kVar8.d(i121);
                            c0666b.d(false);
                            androidx.compose.runtime.changelist.E e16 = c0666b.f10700b.f10698a;
                            androidx.compose.runtime.changelist.k kVar9 = androidx.compose.runtime.changelist.k.c;
                            int i123 = kVar9.f10687b;
                            e16.j(kVar9);
                            p058e3.a.C(e16, 0, c0661bA3);
                            int i124 = e16.f10696g;
                            int i125 = kVar9.f10686a;
                            if (i124 != androidx.compose.runtime.changelist.E.b(e16, i125) || e16.f10697h != androidx.compose.runtime.changelist.E.b(e16, i123)) {
                                int i126 = 1;
                                StringBuilder sb11 = new StringBuilder();
                                int i127 = 0;
                                int i128 = 0;
                                while (i127 < i125) {
                                    if (((i126 << i127) & e16.f10696g) != 0) {
                                        if (i128 > 0) {
                                            sb11.append(", ");
                                        }
                                        sb11.append(kVar9.b(i127));
                                        i128++;
                                    }
                                    i127++;
                                    i126 = 1;
                                }
                                String string11 = sb11.toString();
                                StringBuilder sbX5 = androidx.compose.foundation.text.o.x(string11, "StringBuilder().apply(builderAction).toString()");
                                int i129 = 0;
                                int i130 = 0;
                                while (i129 < i123) {
                                    int i131 = i123;
                                    if (((1 << i129) & e16.f10697h) != 0) {
                                        if (i128 > 0) {
                                            sbX5.append(", ");
                                        }
                                        sbX5.append(kVar9.c(i129));
                                        i130++;
                                    }
                                    i129++;
                                    i123 = i131;
                                }
                                String string12 = sbX5.toString();
                                kotlin.jvm.internal.h.f(string12, "StringBuilder().apply(builderAction).toString()");
                                StringBuilder sb12 = new StringBuilder("Error while pushing ");
                                sb12.append(kVar9);
                                sb12.append(". Not all arguments were provided. Missing ");
                                androidx.compose.foundation.text.o.z(i128, " int arguments (", string11, ") and ", sb12);
                                androidx.compose.foundation.text.o.D(i130, " object arguments (", string12, ").", sb12);
                                throw th;
                            }
                            c0666b.c = true;
                        }
                    } else {
                        i40 = i40;
                    }
                } else {
                    i40 = i40;
                }
                androidx.compose.runtime.changelist.E e17 = c0666b.f10700b.f10698a;
                androidx.compose.runtime.changelist.x xVar = androidx.compose.runtime.changelist.x.c;
                int i132 = xVar.f10687b;
                e17.j(xVar);
                p058e3.a.B(e17, 0, i120);
                int i133 = e17.f10696g;
                int i134 = xVar.f10686a;
                if (i133 != androidx.compose.runtime.changelist.E.b(e17, i134) || e17.f10697h != androidx.compose.runtime.changelist.E.b(e17, i132)) {
                    StringBuilder sb13 = new StringBuilder();
                    int i135 = 0;
                    int i136 = 0;
                    while (i135 < i134) {
                        int i137 = i134;
                        if ((e17.f10696g & (1 << i135)) != 0) {
                            if (i136 > 0) {
                                sb13.append(", ");
                            }
                            sb13.append(xVar.b(i135));
                            i136++;
                        }
                        i135++;
                        i134 = i137;
                    }
                    String string13 = sb13.toString();
                    StringBuilder sbX6 = androidx.compose.foundation.text.o.x(string13, "StringBuilder().apply(builderAction).toString()");
                    int i138 = 0;
                    int i139 = 0;
                    while (i138 < i132) {
                        int i140 = i132;
                        if (((1 << i138) & e17.f10697h) != 0) {
                            if (i136 > 0) {
                                sbX6.append(", ");
                            }
                            sbX6.append(xVar.c(i138));
                            i139++;
                        }
                        i138++;
                        i132 = i140;
                    }
                    String string14 = sbX6.toString();
                    kotlin.jvm.internal.h.f(string14, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb14 = new StringBuilder("Error while pushing ");
                    sb14.append(xVar);
                    sb14.append(". Not all arguments were provided. Missing ");
                    androidx.compose.foundation.text.o.z(i136, " int arguments (", string13, ") and ", sb14);
                    androidx.compose.foundation.text.o.D(i139, " object arguments (", string14, ").", sb14);
                    throw th;
                }
            } else {
                i40 = i40;
                c0666b.getClass();
            }
            int i141 = c0666b.f10699a.f10788F.f11001i;
            androidx.compose.foundation.text2.input.internal.k kVar10 = c0666b.f10701d;
            int i142 = kVar10.f9604b;
            if ((i142 > 0 ? kVar10.f9603a[i142 - 1] : i10) > i141) {
                C0663c.u("Missed recording an endGroup");
                throw th;
            }
            if ((i142 > 0 ? kVar10.f9603a[i142 - 1] : i10) == i141) {
                c0666b.d(false);
                kVar10.c();
                c0666b.f10700b.f10698a.i(androidx.compose.runtime.changelist.i.c);
            }
            c0691n = this;
            int i143 = c0691n.f10788F.f11001i;
            int i144 = i40;
            if (i144 != c0691n.f0(i143)) {
                c0691n.b0(i143, i144);
            }
            i40 = z10 ? 1 : i144;
            c0691n.f10788F.d();
            c0666b.c();
        }
        ArrayList arrayList5 = c0691n.f10805h.f10663b;
        C0686k0 c0686k2 = (C0686k0) arrayList5.remove(arrayList5.size() - 1);
        if (c0686k2 != null && !z12) {
            c0686k2.c++;
        }
        c0691n.f10806i = c0686k2;
        c0691n.j = kVar.c() + i40;
        c0691n.f10807l = kVar.c();
        c0691n.k = kVar.c() + i40;
    }

    public final void r() {
        q(false);
        C0699r0 c0699r0X = x();
        if (c0699r0X != null) {
            int i3 = c0699r0X.f10837a;
            if ((i3 & 1) != 0) {
                c0699r0X.f10837a = i3 | 2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0168  */
    /* JADX WARN: Multi-variable type inference failed */
    public final C0699r0 s() {
        final C0699r0 c0699r0;
        Throwable th;
        C0699r0 c0699r1;
        C0661b c0661bA;
        Object obj;
        P0 p3 = this.f10786D;
        if (p3.f10663b.isEmpty()) {
            c0699r0 = null;
        } else {
            ArrayList arrayList = p3.f10663b;
            c0699r0 = (C0699r0) arrayList.remove(arrayList.size() - 1);
        }
        if (c0699r0 != null) {
            c0699r0.f10837a &= -9;
        }
        if (c0699r0 != null) {
            final int i3 = this.f10783A;
            final androidx.collection.r rVar = c0699r0.f10841f;
            if (rVar == null || (c0699r0.f10837a & 16) != 0) {
                th = null;
                obj = th;
                break;
            }
            Object[] objArr = rVar.f8082b;
            int[] iArr = rVar.c;
            long[] jArr = rVar.f8081a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                loop0: while (true) {
                    long j = jArr[i10];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        th = null;
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((j & 255) < 128) {
                                int i13 = (i10 << 3) + i12;
                                Object obj2 = objArr[i13];
                                if (iArr[i13] != i3) {
                                    obj = new Function1() { // from class: androidx.compose.runtime.RecomposeScopeImpl$end$1$2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                            invoke((InterfaceC0693o) obj3);
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(InterfaceC0693o interfaceC0693o) {
                                            int i14;
                                            InterfaceC0693o interfaceC0693o2 = interfaceC0693o;
                                            C0699r0 c0699r2 = c0699r0;
                                            if (c0699r2.f10840e != i3 || !kotlin.jvm.internal.h.b(rVar, c0699r2.f10841f) || !(interfaceC0693o2 instanceof C0700s)) {
                                                return;
                                            }
                                            androidx.collection.r rVar2 = rVar;
                                            int i15 = i3;
                                            C0699r0 c0699r3 = c0699r0;
                                            long[] jArr2 = rVar2.f8081a;
                                            int length2 = jArr2.length - 2;
                                            if (length2 < 0) {
                                                return;
                                            }
                                            int i16 = 0;
                                            while (true) {
                                                long j2 = jArr2[i16];
                                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i17 = 8;
                                                    int i18 = 8 - ((~(i16 - length2)) >>> 31);
                                                    int i19 = 0;
                                                    while (i19 < i18) {
                                                        if ((255 & j2) < 128) {
                                                            int i20 = (i16 << 3) + i19;
                                                            Object obj3 = rVar2.f8082b[i20];
                                                            boolean z10 = rVar2.c[i20] != i15;
                                                            i14 = i17;
                                                            if (z10) {
                                                                C0700s c0700s = (C0700s) interfaceC0693o2;
                                                                C0165e c0165e = c0700s.f10848g;
                                                                c0165e.P(obj3, c0699r3);
                                                                if (obj3 instanceof D) {
                                                                    D d10 = (D) obj3;
                                                                    if (!((androidx.collection.t) c0165e.f234b).a(d10)) {
                                                                        c0700s.j.Q(d10);
                                                                    }
                                                                    androidx.collection.t tVar = c0699r3.f10842g;
                                                                    if (tVar != null) {
                                                                        tVar.g(obj3);
                                                                    }
                                                                }
                                                            }
                                                            if (z10) {
                                                                rVar2.e(i20);
                                                            }
                                                        } else {
                                                            i14 = i17;
                                                        }
                                                        j2 >>= i14;
                                                        i19++;
                                                        interfaceC0693o2 = interfaceC0693o;
                                                        i17 = i14;
                                                    }
                                                    if (i18 != i17) {
                                                        return;
                                                    }
                                                }
                                                if (i16 == length2) {
                                                    return;
                                                }
                                                i16++;
                                                interfaceC0693o2 = interfaceC0693o;
                                            }
                                        }
                                    };
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i11 == 8) {
                        }
                    } else {
                        th = null;
                    }
                    if (i10 != length) {
                        i10++;
                    }
                }
            } else {
                th = null;
            }
            obj = th;
            break;
            if (obj != null) {
                androidx.compose.runtime.changelist.E e10 = this.f10794L.f10700b.f10698a;
                androidx.compose.runtime.changelist.h hVar = androidx.compose.runtime.changelist.h.c;
                int i14 = hVar.f10687b;
                e10.j(hVar);
                p058e3.a.C(e10, 0, obj);
                p058e3.a.C(e10, 1, this.f10804g);
                int i15 = e10.f10696g;
                int i16 = hVar.f10686a;
                if (i15 != androidx.compose.runtime.changelist.E.b(e10, i16) || e10.f10697h != androidx.compose.runtime.changelist.E.b(e10, i14)) {
                    StringBuilder sb2 = new StringBuilder();
                    int i17 = 0;
                    for (int i18 = 0; i18 < i16; i18++) {
                        if (((1 << i18) & e10.f10696g) != 0) {
                            if (i17 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(hVar.b(i18));
                            i17++;
                        }
                    }
                    String string = sb2.toString();
                    StringBuilder sbX = androidx.compose.foundation.text.o.x(string, "StringBuilder().apply(builderAction).toString()");
                    int i19 = 0;
                    for (int i20 = 0; i20 < i14; i20++) {
                        if (((1 << i20) & e10.f10697h) != 0) {
                            if (i17 > 0) {
                                sbX.append(", ");
                            }
                            sbX.append(hVar.c(i20));
                            i19++;
                        }
                    }
                    String string2 = sbX.toString();
                    kotlin.jvm.internal.h.f(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(hVar);
                    sb3.append(". Not all arguments were provided. Missing ");
                    androidx.compose.foundation.text.o.z(i17, " int arguments (", string, ") and ", sb3);
                    androidx.compose.foundation.text.o.D(i19, " object arguments (", string2, ").", sb3);
                    throw th;
                }
            }
        } else {
            th = null;
        }
        if (c0699r0 != null) {
            int i21 = c0699r0.f10837a;
            if ((i21 & 16) == 0 && ((i21 & 1) != 0 || this.f10811p)) {
                if (c0699r0.c == null) {
                    if (this.f10797O) {
                        B0 b10 = this.f10790H;
                        c0661bA = b10.b(b10.f10622u);
                    } else {
                        y0 y0Var = this.f10788F;
                        c0661bA = y0Var.a(y0Var.f11001i);
                    }
                    c0699r0.c = c0661bA;
                }
                c0699r0.f10837a &= -5;
                c0699r1 = c0699r0;
            } else {
                c0699r1 = th;
            }
        } else {
            c0699r1 = th;
        }
        q(false);
        return c0699r1;
    }

    public final void t() {
        if (this.x && this.f10788F.f11001i == this.f10818y) {
            this.f10818y = -1;
            this.x = false;
        }
        q(false);
    }

    public final void u() {
        q(false);
        this.f10800b.b();
        q(false);
        C0666b c0666b = this.f10794L;
        if (c0666b.c) {
            c0666b.d(false);
            c0666b.d(false);
            c0666b.f10700b.f10698a.i(androidx.compose.runtime.changelist.i.c);
            c0666b.c = false;
        }
        c0666b.b();
        if (c0666b.f10701d.f9604b != 0) {
            C0663c.u("Missed recording an endGroup()");
            throw null;
        }
        if (!this.f10805h.f10663b.isEmpty()) {
            C0663c.u("Start/end imbalance");
            throw null;
        }
        i();
        this.f10788F.c();
        this.f10817v = this.w.c() != 0;
    }

    public final void v(boolean z10, C0686k0 c0686k0) {
        this.f10805h.f10663b.add(this.f10806i);
        this.f10806i = c0686k0;
        int i3 = this.k;
        androidx.compose.foundation.text2.input.internal.k kVar = this.f10808m;
        kVar.d(i3);
        kVar.d(this.f10807l);
        kVar.d(this.j);
        if (z10) {
            this.j = 0;
        }
        this.k = 0;
        this.f10807l = 0;
    }

    public final void w() {
        z0 z0Var = new z0();
        if (this.f10784B) {
            z0Var.b();
        }
        if (this.f10800b.c()) {
            z0Var.j = new androidx.collection.p();
        }
        this.f10789G = z0Var;
        B0 b0E = z0Var.e();
        b0E.e(true);
        this.f10790H = b0E;
    }

    public final C0699r0 x() {
        if (this.f10819z != 0) {
            return null;
        }
        P0 p3 = this.f10786D;
        if (p3.f10663b.isEmpty()) {
            return null;
        }
        return (C0699r0) AbstractC1141j.k(1, p3.f10663b);
    }

    public final boolean y() {
        if (!z() || this.f10817v) {
            return true;
        }
        C0699r0 c0699r0X = x();
        return (c0699r0X == null || (c0699r0X.f10837a & 4) == 0) ? false : true;
    }

    public final boolean z() {
        C0699r0 c0699r0X;
        return (this.f10797O || this.x || this.f10817v || (c0699r0X = x()) == null || (c0699r0X.f10837a & 8) != 0) ? false : true;
    }
}
