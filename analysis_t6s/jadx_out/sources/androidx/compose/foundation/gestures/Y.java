package androidx.compose.foundation.gestures;

import android.view.KeyEvent;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.InterfaceC0777i;
import androidx.compose.ui.platform.AbstractC0801d0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Y extends AbstractC0779k implements androidx.compose.ui.node.a0, InterfaceC0777i, androidx.compose.ui.focus.o, J.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final C0434o f8476A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final L f8477B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final S f8478C;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Z f8479p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Orientation f8480q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.compose.foundation.d0 f8481r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f8482s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f8483t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public J f8484u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.compose.foundation.interaction.m f8485v;
    public final androidx.compose.ui.input.nestedscroll.b w;
    public final r x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final b0 f8486y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final X f8487z;

    public Y(Z z10, Orientation orientation, androidx.compose.foundation.d0 d0Var, boolean z11, boolean z12, J j, androidx.compose.foundation.interaction.m mVar, InterfaceC0431l interfaceC0431l) {
        this.f8479p = z10;
        this.f8480q = orientation;
        this.f8481r = d0Var;
        this.f8482s = z11;
        this.f8483t = z12;
        this.f8484u = j;
        this.f8485v = mVar;
        androidx.compose.ui.input.nestedscroll.b bVar = new androidx.compose.ui.input.nestedscroll.b();
        this.w = bVar;
        r rVar = new r(new androidx.compose.animation.core.r(new androidx.compose.animation.P(W.f8473f)));
        this.x = rVar;
        Z z13 = this.f8479p;
        Orientation orientation2 = this.f8480q;
        J j2 = rVar;
        androidx.compose.foundation.d0 d0Var2 = this.f8481r;
        boolean z14 = this.f8483t;
        J j3 = this.f8484u;
        b0 b0Var = new b0(z13, orientation2, d0Var2, z14, j3 != null ? j3 : j2, bVar);
        this.f8486y = b0Var;
        X x = new X(b0Var, this.f8482s);
        this.f8487z = x;
        C0434o c0434o = new C0434o(this.f8480q, this.f8479p, this.f8483t, interfaceC0431l);
        M0(c0434o);
        this.f8476A = c0434o;
        L l3 = new L(this.f8482s);
        M0(l3);
        this.f8477B = l3;
        androidx.compose.ui.modifier.h hVar = androidx.compose.ui.input.nestedscroll.e.f11374a;
        M0(new androidx.compose.ui.input.nestedscroll.d(x, bVar));
        M0(new androidx.compose.ui.focus.w());
        M0(new androidx.compose.foundation.relocation.h(c0434o));
        M0(new androidx.compose.foundation.K(new Function1() { // from class: androidx.compose.foundation.gestures.ScrollableNode$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InterfaceC0759p) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0759p interfaceC0759p) {
                this.this$0.f8476A.f8544t = interfaceC0759p;
            }
        }));
        S s10 = new S(b0Var, this.f8480q, this.f8482s, bVar, this.f8485v);
        M0(s10);
        this.f8478C = s10;
    }

    @Override // androidx.compose.ui.o
    public final void F0() {
        this.x.f8548a = new androidx.compose.animation.core.r(new androidx.compose.animation.P((T.b) androidx.compose.ui.node.E.o(this, AbstractC0801d0.f11932e)));
        androidx.compose.ui.node.E.x(this, new p051dc.a() { // from class: androidx.compose.foundation.gestures.ScrollableNode$onAttach$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m86invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m86invoke() {
                androidx.compose.ui.node.E.o(this.this$0, AbstractC0801d0.f11932e);
            }
        });
    }

    @Override // androidx.compose.ui.node.a0
    public final void J() {
        this.x.f8548a = new androidx.compose.animation.core.r(new androidx.compose.animation.P((T.b) androidx.compose.ui.node.E.o(this, AbstractC0801d0.f11932e)));
    }

    @Override // J.d
    public final boolean P(KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.compose.ui.focus.o
    public final void T(androidx.compose.ui.focus.m mVar) {
        mVar.a(false);
    }

    @Override // J.d
    public final boolean W(KeyEvent keyEvent) {
        long jB;
        if (!this.f8482s) {
            return false;
        }
        if ((!J.a.a(p095h3.d.j(keyEvent.getKeyCode()), J.a.f2833l) && !J.a.a(p095h3.d.j(keyEvent.getKeyCode()), J.a.k)) || J.c.G(keyEvent) != 2 || keyEvent.isCtrlPressed()) {
            return false;
        }
        Orientation orientation = this.f8480q;
        Orientation orientation2 = Orientation.Vertical;
        C0434o c0434o = this.f8476A;
        if (orientation == orientation2) {
            int i3 = (int) (c0434o.w & 4294967295L);
            jB = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, J.a.a(p095h3.d.j(keyEvent.getKeyCode()), J.a.k) ? i3 : -i3);
        } else {
            int i10 = (int) (c0434o.w >> 32);
            jB = p000a.a.b(J.a.a(p095h3.d.j(keyEvent.getKeyCode()), J.a.k) ? i10 : -i10, CropImageView.DEFAULT_ASPECT_RATIO);
        }
        kotlinx.coroutines.D.A(B0(), null, null, new ScrollableNode$onKeyEvent$1$1(this.f8486y, jB, null), 3);
        return true;
    }
}
