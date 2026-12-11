package androidx.compose.foundation.text;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0700s;
import androidx.compose.runtime.T;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.platform.I0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y f9198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0699r0 f9199b;
    public final I0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.input.i f9200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.ui.text.input.D f9201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0682i0 f9202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0682i0 f9203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC0759p f9204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0682i0 f9205i;
    public androidx.compose.ui.text.f j;
    public final C0682i0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0682i0 f9206l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0682i0 f9207m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0682i0 f9208n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0682i0 f9209o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f9210p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0682i0 f9211q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final t f9212r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Function1 f9213s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Function1 f9214t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Function1 f9215u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C4.u f9216v;

    public I(y yVar, C0699r0 c0699r0, I0 i3) {
        this.f9198a = yVar;
        this.f9199b = c0699r0;
        this.c = i3;
        androidx.compose.ui.text.input.i iVar = new androidx.compose.ui.text.input.i();
        androidx.compose.ui.text.f fVar = androidx.compose.ui.text.g.f12270a;
        androidx.compose.ui.text.input.w wVar = new androidx.compose.ui.text.input.w(fVar, androidx.compose.ui.text.A.f12167b, (androidx.compose.ui.text.A) null);
        iVar.f12317a = wVar;
        iVar.f12318b = new Y3.e(fVar, wVar.f12345b);
        this.f9200d = iVar;
        Boolean bool = Boolean.FALSE;
        T t3 = T.f10671f;
        this.f9202f = C0663c.J(bool, t3);
        this.f9203g = C0663c.J(new T.e(0), t3);
        this.f9205i = C0663c.J(null, t3);
        this.k = C0663c.J(HandleState.None, t3);
        this.f9206l = C0663c.J(bool, t3);
        this.f9207m = C0663c.J(bool, t3);
        this.f9208n = C0663c.J(bool, t3);
        this.f9209o = C0663c.J(bool, t3);
        this.f9210p = true;
        this.f9211q = C0663c.J(Boolean.TRUE, t3);
        this.f9212r = new t(i3);
        this.f9213s = new Function1() { // from class: androidx.compose.foundation.text.TextFieldState$onValueChangeOriginal$1
            public final void invoke(androidx.compose.ui.text.input.w wVar2) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.text.input.w) obj);
                return kotlin.m.f33901a;
            }
        };
        this.f9214t = new Function1() { // from class: androidx.compose.foundation.text.TextFieldState$onValueChange$1
            {
                super(1);
            }

            public final void invoke(androidx.compose.ui.text.input.w wVar2) {
                String str = wVar2.f12344a.f12237a;
                androidx.compose.ui.text.f fVar2 = this.this$0.j;
                if (!kotlin.jvm.internal.h.b(str, fVar2 != null ? fVar2.f12237a : null)) {
                    this.this$0.k.setValue(HandleState.None);
                }
                this.this$0.f9213s.invoke(wVar2);
                C0699r0 c0699r1 = this.this$0.f9199b;
                C0700s c0700s = c0699r1.f10838b;
                if (c0700s != null) {
                    c0700s.p(c0699r1, null);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.text.input.w) obj);
                return kotlin.m.f33901a;
            }
        };
        this.f9215u = new Function1() { // from class: androidx.compose.foundation.text.TextFieldState$onImeActionPerformed$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                m135invokeKlQnJC8(((androidx.compose.ui.text.input.k) obj).f12319a);
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke-KlQnJC8, reason: not valid java name */
            public final void m135invokeKlQnJC8(int i10) {
                Function1 function1;
                t tVar = this.this$0.f9212r;
                tVar.getClass();
                kotlin.m mVar = null;
                if (i10 == 7) {
                    function1 = tVar.b().f9495a;
                } else if (i10 == 2) {
                    function1 = tVar.b().f9496b;
                } else if (i10 == 6) {
                    function1 = tVar.b().c;
                } else if (i10 == 5) {
                    function1 = tVar.b().f9497d;
                } else if (i10 == 3) {
                    function1 = tVar.b().f9498e;
                } else if (i10 == 4) {
                    function1 = tVar.b().f9499f;
                } else {
                    if (i10 != 1 && i10 != 0) {
                        throw new IllegalStateException("invalid ImeAction");
                    }
                    function1 = null;
                }
                if (function1 != null) {
                    function1.invoke(tVar);
                    mVar = kotlin.m.f33901a;
                }
                if (mVar == null) {
                    tVar.a(i10);
                }
            }
        };
        this.f9216v = androidx.compose.ui.graphics.C.f();
    }

    public final HandleState a() {
        return (HandleState) this.k.getValue();
    }

    public final boolean b() {
        return ((Boolean) this.f9202f.getValue()).booleanValue();
    }

    public final InterfaceC0759p c() {
        InterfaceC0759p interfaceC0759p = this.f9204h;
        if (interfaceC0759p == null || !interfaceC0759p.j()) {
            return null;
        }
        return interfaceC0759p;
    }

    public final J d() {
        return (J) this.f9205i.getValue();
    }
}
