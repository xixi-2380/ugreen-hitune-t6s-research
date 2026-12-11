package androidx.compose.animation;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.C0382j;
import androidx.compose.animation.core.InterfaceC0394w;
import androidx.compose.animation.core.W;
import androidx.compose.animation.core.Y;
import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.b0;
import androidx.compose.animation.core.h0;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.T;
import androidx.compose.ui.graphics.c0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f8307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.compose.animation.core.O f8308b;
    public static final androidx.compose.animation.core.O c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.animation.core.O f8309d;

    static {
        EnterExitTransitionKt$TransformOriginVectorConverter$1 enterExitTransitionKt$TransformOriginVectorConverter$1 = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$TransformOriginVectorConverter$1
            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return m18invoke__ExYCQ(((c0) obj).f11163a);
            }

            /* JADX INFO: renamed from: invoke-__ExYCQ, reason: not valid java name */
            public final C0382j m18invoke__ExYCQ(long j) {
                int i3 = c0.c;
                return new C0382j(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            }
        };
        EnterExitTransitionKt$TransformOriginVectorConverter$2 enterExitTransitionKt$TransformOriginVectorConverter$2 = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$TransformOriginVectorConverter$2
            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new c0(m19invokeLIALnN8((C0382j) obj));
            }

            /* JADX INFO: renamed from: invoke-LIALnN8, reason: not valid java name */
            public final long m19invokeLIALnN8(C0382j c0382j) {
                return androidx.compose.ui.graphics.C.h(c0382j.f8253a, c0382j.f8254b);
            }
        };
        a0 a0Var = b0.f8220a;
        f8307a = new a0(enterExitTransitionKt$TransformOriginVectorConverter$1, enterExitTransitionKt$TransformOriginVectorConverter$2);
        f8308b = AbstractC0374b.w(5, null);
        int i3 = T.i.c;
        F.d dVar = h0.f8250a;
        c = AbstractC0374b.w(1, new T.i(ve.a.k(1, 1)));
        f8309d = AbstractC0374b.w(1, new T.k(F0.a.a(1, 1)));
    }

    public static final androidx.compose.ui.p a(W w, A a2, C c10, String str, InterfaceC0683j interfaceC0683j, int i3) {
        androidx.compose.animation.core.S sP;
        androidx.compose.animation.core.S sP2;
        boolean z10;
        androidx.compose.animation.core.S sP3;
        androidx.compose.animation.core.S sP4;
        androidx.compose.animation.core.S sP5;
        T t3 = T.f10671f;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(914000546);
        c0691n.U(21614502);
        c0691n.U(1157296644);
        boolean zF = c0691n.f(w);
        Object objJ = c0691n.J();
        T t8 = C0681i.f10754a;
        if (zF || objJ == t8) {
            objJ = C0663c.J(a2, t3);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objJ;
        Object objB = w.b();
        C0682i0 c0682i0 = w.c;
        if (objB == c0682i0.getValue() && w.b() == EnterExitState.Visible) {
            if (w.d()) {
                interfaceC0662b0.setValue(a2);
            } else {
                interfaceC0662b0.setValue(A.f8097a);
            }
        } else if (c0682i0.getValue() == EnterExitState.Visible) {
            interfaceC0662b0.setValue(((A) interfaceC0662b0.getValue()).a(a2));
        }
        A a10 = (A) interfaceC0662b0.getValue();
        c0691n.q(false);
        c0691n.U(-1363864804);
        c0691n.U(1157296644);
        boolean zF2 = c0691n.f(w);
        Object objJ2 = c0691n.J();
        if (zF2 || objJ2 == t8) {
            objJ2 = C0663c.J(c10, t3);
            c0691n.d0(objJ2);
        }
        c0691n.q(false);
        InterfaceC0662b0 interfaceC0662b1 = (InterfaceC0662b0) objJ2;
        if (w.b() == c0682i0.getValue() && w.b() == EnterExitState.Visible) {
            if (w.d()) {
                interfaceC0662b1.setValue(c10);
            } else {
                interfaceC0662b1.setValue(C.f8099a);
            }
        } else if (c0682i0.getValue() != EnterExitState.Visible) {
            interfaceC0662b1.setValue(((C) interfaceC0662b1.getValue()).a(c10));
        }
        C c11 = (C) interfaceC0662b1.getValue();
        c0691n.q(false);
        S s10 = ((B) a10).f8098b;
        boolean z11 = (s10.f8120b == null && ((D) c11).c.f8120b == null) ? false : true;
        boolean z12 = (s10.c == null && ((D) c11).c.c == null) ? false : true;
        c0691n.U(1657242209);
        if (z11) {
            int i10 = T.i.c;
            a0 a0Var = b0.f8225g;
            c0691n.U(-492369756);
            Object objJ3 = c0691n.J();
            if (objJ3 == t8) {
                objJ3 = str + " slide";
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            sP = AbstractC0374b.p(w, a0Var, (String) objJ3, c0691n, 0);
        } else {
            sP = null;
        }
        c0691n.q(false);
        c0691n.U(1657242379);
        if (z12) {
            a0 a0Var2 = b0.f8226h;
            c0691n.U(-492369756);
            Object objJ4 = c0691n.J();
            if (objJ4 == t8) {
                objJ4 = str + " shrink/expand";
                c0691n.d0(objJ4);
            }
            c0691n.q(false);
            sP2 = AbstractC0374b.p(w, a0Var2, (String) objJ4, c0691n, 0);
        } else {
            sP2 = null;
        }
        c0691n.q(false);
        c0691n.U(1657242547);
        if (z12) {
            int i11 = T.i.c;
            a0 a0Var3 = b0.f8225g;
            c0691n.U(-492369756);
            Object objJ5 = c0691n.J();
            if (objJ5 == t8) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                z10 = true;
                sb2.append(" InterruptionHandlingOffset");
                objJ5 = sb2.toString();
                c0691n.d0(objJ5);
            } else {
                z10 = true;
            }
            c0691n.q(false);
            sP3 = AbstractC0374b.p(w, a0Var3, (String) objJ5, c0691n, 0);
        } else {
            z10 = true;
            sP3 = null;
        }
        c0691n.q(false);
        S s11 = ((D) c11).c;
        boolean z13 = !z12;
        c0691n.U(642253525);
        boolean z14 = (s10.f8119a == null && ((D) c11).c.f8119a == null) ? false : z10;
        boolean z15 = (s10.f8121d == null && ((D) c11).c.f8121d == null) ? false : z10;
        c0691n.U(-1158245383);
        if (z14) {
            a0 a0Var4 = b0.f8220a;
            c0691n.U(-492369756);
            Object objJ6 = c0691n.J();
            if (objJ6 == t8) {
                objJ6 = str + " alpha";
                c0691n.d0(objJ6);
            }
            c0691n.q(false);
            sP4 = AbstractC0374b.p(w, a0Var4, (String) objJ6, c0691n, 0);
        } else {
            sP4 = null;
        }
        c0691n.q(false);
        c0691n.U(-1158245186);
        if (z15) {
            a0 a0Var5 = b0.f8220a;
            c0691n.U(-492369756);
            Object objJ7 = c0691n.J();
            if (objJ7 == t8) {
                objJ7 = str + " scale";
                c0691n.d0(objJ7);
            }
            c0691n.q(false);
            sP5 = AbstractC0374b.p(w, a0Var5, (String) objJ7, c0691n, 0);
        } else {
            sP5 = null;
        }
        c0691n.q(false);
        t tVar = new t(sP4, sP5, w, a10, c11, z15 ? AbstractC0374b.p(w, f8307a, "TransformOriginInterruptionHandling", c0691n, 0) : null);
        c0691n.q(false);
        androidx.compose.ui.p pVarF0 = androidx.compose.ui.graphics.C.m(androidx.compose.ui.m.f11532a, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, !z13, 126975).f0(new EnterExitTransitionElement(w, sP2, sP3, sP, a10, c11, tVar));
        c0691n.q(false);
        return pVarF0;
    }

    public static B b(Y y6, int i3) {
        androidx.compose.ui.i iVar;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f11027n;
        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f11025l;
        InterfaceC0394w interfaceC0394wW = y6;
        if ((i3 & 1) != 0) {
            F.d dVar = h0.f8250a;
            interfaceC0394wW = AbstractC0374b.w(1, new T.k(F0.a.a(1, 1)));
        }
        androidx.compose.ui.g gVar3 = (i3 & 2) != 0 ? gVar : gVar2;
        final EnterExitTransitionKt$expandHorizontally$1 enterExitTransitionKt$expandHorizontally$1 = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandHorizontally$1
            public final Integer invoke(int i10) {
                return 0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        };
        if (kotlin.jvm.internal.h.b(gVar3, gVar2)) {
            iVar = androidx.compose.ui.b.c;
        } else {
            iVar = kotlin.jvm.internal.h.b(gVar3, gVar) ? androidx.compose.ui.b.f11020e : androidx.compose.ui.b.f11019d;
        }
        return c(interfaceC0394wW, iVar, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandHorizontally$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new T.k(m21invokemzRDjE0(((T.k) obj).f4796a));
            }

            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
            public final long m21invokemzRDjE0(long j) {
                return F0.a.a(((Number) enterExitTransitionKt$expandHorizontally$1.invoke(Integer.valueOf((int) (j >> 32)))).intValue(), (int) (j & 4294967295L));
            }
        });
    }

    public static final B c(InterfaceC0394w interfaceC0394w, androidx.compose.ui.i iVar, Function1 function1) {
        return new B(new S((E) null, (O) null, new C0411q(interfaceC0394w, iVar, function1), (J) null, (LinkedHashMap) null, 59));
    }

    public static B d() {
        F.d dVar = h0.f8250a;
        return c(AbstractC0374b.w(1, new T.k(F0.a.a(1, 1))), androidx.compose.ui.b.f11023h, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new T.k(m22invokemzRDjE0(((T.k) obj).f4796a));
            }

            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
            public final long m22invokemzRDjE0(long j) {
                return F0.a.a(0, 0);
            }
        });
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
    public static B e(Y y6, int i3) {
        androidx.compose.ui.i iVar;
        InterfaceC0394w interfaceC0394wW = y6;
        if ((i3 & 1) != 0) {
            F.d dVar = h0.f8250a;
            interfaceC0394wW = AbstractC0374b.w(1, new T.k(F0.a.a(1, 1)));
        }
        final EnterExitTransitionKt$expandVertically$1 enterExitTransitionKt$expandVertically$1 = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandVertically$1
            public final Integer invoke(int i10) {
                return 0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        };
        androidx.compose.ui.h hVar = androidx.compose.ui.b.k;
        if (hVar.equals(androidx.compose.ui.b.f11024i)) {
            iVar = androidx.compose.ui.b.f11018b;
        } else {
            iVar = hVar.equals(hVar) ? androidx.compose.ui.b.f11022g : androidx.compose.ui.b.f11019d;
        }
        return c(interfaceC0394wW, iVar, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandVertically$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new T.k(m23invokemzRDjE0(((T.k) obj).f4796a));
            }

            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
            public final long m23invokemzRDjE0(long j) {
                return F0.a.a((int) (j >> 32), ((Number) enterExitTransitionKt$expandVertically$1.invoke(Integer.valueOf((int) (j & 4294967295L)))).intValue());
            }
        });
    }

    public static B f(Y y6, int i3) {
        InterfaceC0394w interfaceC0394wW = y6;
        if ((i3 & 1) != 0) {
            interfaceC0394wW = AbstractC0374b.w(5, null);
        }
        return new B(new S(new E((i3 & 2) != 0 ? CropImageView.DEFAULT_ASPECT_RATIO : 0.6f, interfaceC0394wW), (O) null, (C0411q) null, (J) null, (LinkedHashMap) null, 62));
    }

    public static D g(Y y6, int i3) {
        InterfaceC0394w interfaceC0394wW = y6;
        if ((i3 & 1) != 0) {
            interfaceC0394wW = AbstractC0374b.w(5, null);
        }
        return new D(new S(new E(CropImageView.DEFAULT_ASPECT_RATIO, interfaceC0394wW), (O) null, (C0411q) null, (J) null, (LinkedHashMap) null, 62));
    }

    public static B h(Y y6) {
        return new B(new S((E) null, (O) null, (C0411q) null, new J(0.92f, c0.f11162b, y6), (LinkedHashMap) null, 55));
    }

    public static D i(Y y6, int i3) {
        androidx.compose.ui.i iVar;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f11027n;
        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f11025l;
        InterfaceC0394w interfaceC0394wW = y6;
        if ((i3 & 1) != 0) {
            F.d dVar = h0.f8250a;
            interfaceC0394wW = AbstractC0374b.w(1, new T.k(F0.a.a(1, 1)));
        }
        androidx.compose.ui.g gVar3 = (i3 & 2) != 0 ? gVar : gVar2;
        final EnterExitTransitionKt$shrinkHorizontally$1 enterExitTransitionKt$shrinkHorizontally$1 = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkHorizontally$1
            public final Integer invoke(int i10) {
                return 0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        };
        if (kotlin.jvm.internal.h.b(gVar3, gVar2)) {
            iVar = androidx.compose.ui.b.c;
        } else {
            iVar = kotlin.jvm.internal.h.b(gVar3, gVar) ? androidx.compose.ui.b.f11020e : androidx.compose.ui.b.f11019d;
        }
        return j(interfaceC0394wW, iVar, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkHorizontally$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new T.k(m24invokemzRDjE0(((T.k) obj).f4796a));
            }

            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
            public final long m24invokemzRDjE0(long j) {
                return F0.a.a(((Number) enterExitTransitionKt$shrinkHorizontally$1.invoke(Integer.valueOf((int) (j >> 32)))).intValue(), (int) (j & 4294967295L));
            }
        });
    }

    public static final D j(InterfaceC0394w interfaceC0394w, androidx.compose.ui.i iVar, Function1 function1) {
        return new D(new S((E) null, (O) null, new C0411q(interfaceC0394w, iVar, function1), (J) null, (LinkedHashMap) null, 59));
    }

    public static D k() {
        F.d dVar = h0.f8250a;
        return j(AbstractC0374b.w(1, new T.k(F0.a.a(1, 1))), androidx.compose.ui.b.f11023h, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new T.k(m25invokemzRDjE0(((T.k) obj).f4796a));
            }

            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
            public final long m25invokemzRDjE0(long j) {
                return F0.a.a(0, 0);
            }
        });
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
    public static D l(Y y6, int i3) {
        androidx.compose.ui.i iVar;
        InterfaceC0394w interfaceC0394wW = y6;
        if ((i3 & 1) != 0) {
            F.d dVar = h0.f8250a;
            interfaceC0394wW = AbstractC0374b.w(1, new T.k(F0.a.a(1, 1)));
        }
        final EnterExitTransitionKt$shrinkVertically$1 enterExitTransitionKt$shrinkVertically$1 = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkVertically$1
            public final Integer invoke(int i10) {
                return 0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        };
        androidx.compose.ui.h hVar = androidx.compose.ui.b.k;
        if (hVar.equals(androidx.compose.ui.b.f11024i)) {
            iVar = androidx.compose.ui.b.f11018b;
        } else {
            iVar = hVar.equals(hVar) ? androidx.compose.ui.b.f11022g : androidx.compose.ui.b.f11019d;
        }
        return j(interfaceC0394wW, iVar, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkVertically$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new T.k(m26invokemzRDjE0(((T.k) obj).f4796a));
            }

            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
            public final long m26invokemzRDjE0(long j) {
                return F0.a.a((int) (j >> 32), ((Number) enterExitTransitionKt$shrinkVertically$1.invoke(Integer.valueOf((int) (j & 4294967295L)))).intValue());
            }
        });
    }

    public static final B m(InterfaceC0394w interfaceC0394w, final Function1 function1) {
        return new B(new S((E) null, new O(interfaceC0394w, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$slideInVertically$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new T.i(m28invokemHKZG7I(((T.k) obj).f4796a));
            }

            /* JADX INFO: renamed from: invoke-mHKZG7I, reason: not valid java name */
            public final long m28invokemHKZG7I(long j) {
                return ve.a.k(0, ((Number) function1.invoke(Integer.valueOf((int) (j & 4294967295L)))).intValue());
            }
        }), (C0411q) null, (J) null, (LinkedHashMap) null, 61));
    }

    public static D n(final Function1 function1) {
        int i3 = T.i.c;
        F.d dVar = h0.f8250a;
        return new D(new S((E) null, new O(AbstractC0374b.w(1, new T.i(ve.a.k(1, 1))), new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$slideOutVertically$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new T.i(m30invokemHKZG7I(((T.k) obj).f4796a));
            }

            /* JADX INFO: renamed from: invoke-mHKZG7I, reason: not valid java name */
            public final long m30invokemHKZG7I(long j) {
                return ve.a.k(0, ((Number) function1.invoke(Integer.valueOf((int) (j & 4294967295L)))).intValue());
            }
        }), (C0411q) null, (J) null, (LinkedHashMap) null, 61));
    }
}
