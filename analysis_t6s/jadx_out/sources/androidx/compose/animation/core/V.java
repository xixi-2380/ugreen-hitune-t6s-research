package androidx.compose.animation.core;

import androidx.compose.runtime.AbstractC0659a;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0678g0;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.H0;
import androidx.compose.runtime.Q0;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class V implements Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f8181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0682i0 f8182b;
    public final C0682i0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0682i0 f8183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0682i0 f8184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0678g0 f8185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0682i0 f8186g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0682i0 f8187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AbstractC0385m f8188i;
    public final O j;
    public final /* synthetic */ W k;

    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, java.util.Map] */
    public V(W w, Object obj, AbstractC0385m abstractC0385m, Z z10) {
        this.k = w;
        this.f8181a = z10;
        androidx.compose.runtime.T t3 = androidx.compose.runtime.T.f10671f;
        C0682i0 c0682i0J = C0663c.J(obj, t3);
        this.f8182b = c0682i0J;
        Object objInvoke = null;
        C0682i0 c0682i0J2 = C0663c.J(AbstractC0374b.w(7, null), t3);
        this.c = c0682i0J2;
        this.f8183d = C0663c.J(new P((InterfaceC0394w) c0682i0J2.getValue(), z10, obj, c0682i0J.getValue(), abstractC0385m), t3);
        this.f8184e = C0663c.J(Boolean.TRUE, t3);
        Lazy lazy = AbstractC0659a.f10673a;
        this.f8185f = new C0678g0(0L);
        this.f8186g = C0663c.J(Boolean.FALSE, t3);
        this.f8187h = C0663c.J(obj, t3);
        this.f8188i = abstractC0385m;
        Float f10 = (Float) h0.f8251b.get(z10);
        if (f10 != null) {
            float fFloatValue = f10.floatValue();
            AbstractC0385m abstractC0385m2 = (AbstractC0385m) ((a0) z10).f8211a.invoke(obj);
            int iB = abstractC0385m2.b();
            for (int i3 = 0; i3 < iB; i3++) {
                abstractC0385m2.e(fFloatValue, i3);
            }
            objInvoke = ((a0) this.f8181a).f8212b.invoke(abstractC0385m2);
        }
        this.j = AbstractC0374b.w(3, objInvoke);
    }

    public static void d(V v3, Object obj, boolean z10, int i3) {
        if ((i3 & 1) != 0) {
            obj = v3.f8187h.getValue();
        }
        Object obj2 = obj;
        int i10 = i3 & 2;
        if (i10 != 0) {
            z10 = false;
        }
        InterfaceC0379g interfaceC0379g = (!z10 || (((InterfaceC0394w) v3.c.getValue()) instanceof O)) ? (InterfaceC0394w) v3.c.getValue() : v3.j;
        v3.f8183d.setValue(new P(interfaceC0379g, v3.f8181a, obj2, v3.f8182b.getValue(), v3.f8188i));
        W w = v3.k;
        w.f8194g.setValue(Boolean.TRUE);
        if (w.d()) {
            androidx.compose.runtime.snapshots.p pVar = w.f8195h;
            int size = pVar.size();
            long jMax = 0;
            for (int i11 = 0; i11 < size; i11++) {
                V v8 = (V) pVar.get(i11);
                jMax = Math.max(jMax, v8.b().f8172h);
                v8.f8187h.setValue(v8.b().f(0L));
                v8.f8188i = v8.b().b(0L);
            }
            w.f8194g.setValue(Boolean.FALSE);
        }
    }

    public final P b() {
        return (P) this.f8183d.getValue();
    }

    public final void e(Object obj, Object obj2, InterfaceC0394w interfaceC0394w) {
        this.f8182b.setValue(obj2);
        this.c.setValue(interfaceC0394w);
        if (kotlin.jvm.internal.h.b(b().c, obj) && kotlin.jvm.internal.h.b(b().f8168d, obj2)) {
            return;
        }
        d(this, obj, false, 2);
    }

    public final void f(Object obj, InterfaceC0394w interfaceC0394w) {
        C0682i0 c0682i0 = this.f8182b;
        boolean zB = kotlin.jvm.internal.h.b(c0682i0.getValue(), obj);
        C0682i0 c0682i1 = this.f8186g;
        if (!zB || ((Boolean) c0682i1.getValue()).booleanValue()) {
            c0682i0.setValue(obj);
            this.c.setValue(interfaceC0394w);
            C0682i0 c0682i2 = this.f8184e;
            d(this, null, !((Boolean) c0682i2.getValue()).booleanValue(), 1);
            Boolean bool = Boolean.FALSE;
            c0682i2.setValue(bool);
            C0678g0 c0678g0 = this.k.f8192e;
            this.f8185f.k(((H0) androidx.compose.runtime.snapshots.l.t(c0678g0.f10637b, c0678g0)).c);
            c0682i1.setValue(bool);
        }
    }

    @Override // androidx.compose.runtime.Q0
    public final Object getValue() {
        return this.f8187h.getValue();
    }

    public final String toString() {
        return "current value: " + this.f8187h.getValue() + ", target: " + this.f8182b.getValue() + ", spec: " + ((InterfaceC0394w) this.c.getValue());
    }
}
