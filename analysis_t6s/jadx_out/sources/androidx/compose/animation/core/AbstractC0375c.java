package androidx.compose.animation.core;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.Q0;

/* JADX INFO: renamed from: androidx.compose.animation.core.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0375c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O f8228a = AbstractC0374b.w(7, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O f8229b;

    static {
        F.d dVar = h0.f8250a;
        f8229b = AbstractC0374b.w(3, new T.e(0.1f));
        int i3 = F.f.f1566d;
        com.bumptech.glide.d.a(0.5f, 0.5f);
        int i10 = F.c.f1552e;
        p000a.a.b(0.5f, 0.5f);
        int i11 = T.i.c;
        ve.a.k(1, 1);
    }

    public static final Q0 a(float f10, Y y6, InterfaceC0683j interfaceC0683j, int i3, int i10) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-1407150062);
        InterfaceC0379g interfaceC0379g = y6;
        if ((i10 & 2) != 0) {
            interfaceC0379g = f8229b;
        }
        Q0 q0C = c(new T.e(f10), b0.c, interfaceC0379g, null, "DpAnimation", c0691n, (i3 << 3) & 896, 8);
        c0691n.q(false);
        return q0C;
    }

    public static final Q0 b(float f10, InterfaceC0379g interfaceC0379g, InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(668842840);
        Float fValueOf = Float.valueOf(0.01f);
        c0691n.U(841393662);
        if (interfaceC0379g == f8228a) {
            c0691n.U(1157296644);
            boolean zF = c0691n.f(fValueOf);
            Object objJ = c0691n.J();
            if (zF || objJ == C0681i.f10754a) {
                objJ = AbstractC0374b.w(3, fValueOf);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            interfaceC0379g = (InterfaceC0379g) objJ;
        }
        c0691n.q(false);
        Q0 q0C = c(Float.valueOf(f10), b0.f8220a, interfaceC0379g, fValueOf, "FloatAnimation", c0691n, 0, 0);
        c0691n.q(false);
        return q0C;
    }

    public static final Q0 c(final Object obj, Z z10, InterfaceC0379g interfaceC0379g, Float f10, String str, InterfaceC0683j interfaceC0683j, int i3, int i10) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-1994373980);
        Float f11 = (i10 & 8) != 0 ? null : f10;
        c0691n.U(-492369756);
        Object objJ = c0691n.J();
        androidx.compose.runtime.T t3 = C0681i.f10754a;
        if (objJ == t3) {
            objJ = C0663c.J(null, androidx.compose.runtime.T.f10671f);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objJ;
        c0691n.U(-492369756);
        Object objJ2 = c0691n.J();
        if (objJ2 == t3) {
            objJ2 = new C0373a(obj, z10, f11);
            c0691n.d0(objJ2);
        }
        c0691n.q(false);
        C0373a c0373a = (C0373a) objJ2;
        InterfaceC0662b0 interfaceC0662b0N = C0663c.N(null, c0691n);
        if (f11 != null && (interfaceC0379g instanceof O)) {
            O o3 = (O) interfaceC0379g;
            if (!kotlin.jvm.internal.h.b(o3.c, f11)) {
                interfaceC0379g = new O(o3.f8164a, o3.f8165b, f11);
            }
        }
        InterfaceC0662b0 interfaceC0662b0N2 = C0663c.N(interfaceC0379g, c0691n);
        c0691n.U(-492369756);
        Object objJ3 = c0691n.J();
        if (objJ3 == t3) {
            objJ3 = kotlinx.coroutines.channels.l.a(-1, 6, null);
            c0691n.d0(objJ3);
        }
        c0691n.q(false);
        final kotlinx.coroutines.channels.f fVar = (kotlinx.coroutines.channels.f) objJ3;
        C0663c.g(new p051dc.a() { // from class: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m34invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m34invoke() {
                fVar.g(obj);
            }
        }, c0691n);
        C0663c.e(c0691n, fVar, new AnimateAsStateKt$animateValueAsState$3(fVar, c0373a, interfaceC0662b0N2, interfaceC0662b0N, null));
        Q0 q3 = (Q0) interfaceC0662b0.getValue();
        if (q3 == null) {
            q3 = c0373a.c;
        }
        c0691n.q(false);
        return q3;
    }
}
