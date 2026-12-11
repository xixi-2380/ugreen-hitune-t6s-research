package androidx.compose.foundation.text2.input.internal;

import android.view.InputDevice;
import android.view.KeyEvent;
import androidx.compose.foundation.layout.C0455f;
import androidx.compose.foundation.text.AbstractC0498e;
import androidx.compose.foundation.text.C0505l;
import androidx.compose.foundation.text.KeyCommand;
import androidx.compose.foundation.text2.input.internal.selection.TextToolbarState;
import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.runtime.C0682i0;
import androidx.compose.ui.focus.AbstractC0716a;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.InterfaceC0777i;
import androidx.compose.ui.node.InterfaceC0778j;
import androidx.compose.ui.node.InterfaceC0782n;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.a0;
import androidx.compose.ui.node.j0;
import androidx.compose.ui.node.l0;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.platform.C0803e0;
import androidx.compose.ui.platform.I0;
import androidx.compose.ui.platform.X0;
import androidx.compose.ui.platform.Y0;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends AbstractC0779k implements l0, androidx.compose.ui.focus.q, androidx.compose.ui.focus.d, InterfaceC0782n, j0, J.d, InterfaceC0777i, a0, InterfaceC0778j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public X0 f9628A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final X1.b f9629B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final q f9630C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Function1 f9631D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public x0 f9632E;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C f9633p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public A f9634q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.compose.foundation.text2.input.internal.selection.l f9635r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public androidx.compose.foundation.text2.input.e f9636s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f9637t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f9638u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.compose.foundation.text.v f9639v;
    public boolean w;
    public final androidx.compose.ui.input.pointer.A x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public androidx.compose.foundation.text.w f9640y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f9641z;

    public r(C c, A a2, androidx.compose.foundation.text2.input.internal.selection.l lVar, androidx.compose.foundation.text2.input.e eVar, boolean z10, boolean z11, androidx.compose.foundation.text.w wVar, androidx.compose.foundation.text.v vVar, boolean z12) {
        this.f9633p = c;
        this.f9634q = a2;
        this.f9635r = lVar;
        this.f9636s = eVar;
        this.f9637t = z10;
        this.f9638u = z11;
        this.f9639v = vVar;
        this.w = z12;
        TextFieldDecoratorModifierNode$pointerInputNode$1 textFieldDecoratorModifierNode$pointerInputNode$1 = new TextFieldDecoratorModifierNode$pointerInputNode$1(this, null);
        androidx.compose.ui.input.pointer.h hVar = androidx.compose.ui.input.pointer.x.f11442a;
        androidx.compose.ui.input.pointer.A a10 = new androidx.compose.ui.input.pointer.A(textFieldDecoratorModifierNode$pointerInputNode$1);
        M0(a10);
        this.x = a10;
        androidx.compose.foundation.text2.input.e eVar2 = this.f9636s;
        this.f9640y = AbstractC0529c.i(wVar, eVar2 != null ? eVar2.n() : null);
        this.f9629B = new X1.b(13);
        this.f9630C = new q(this);
        this.f9631D = new Function1() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$onImeActionPerformed$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                m166invokeKlQnJC8(((androidx.compose.ui.text.input.k) obj).f12319a);
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke-KlQnJC8, reason: not valid java name */
            public final void m166invokeKlQnJC8(int i3) {
                Function1 function1;
                kotlin.m mVar = null;
                if (i3 == 7) {
                    function1 = this.this$0.f9639v.f9495a;
                } else if (i3 == 2) {
                    function1 = this.this$0.f9639v.f9496b;
                } else if (i3 == 6) {
                    function1 = this.this$0.f9639v.c;
                } else if (i3 == 5) {
                    function1 = this.this$0.f9639v.f9497d;
                } else if (i3 == 3) {
                    function1 = this.this$0.f9639v.f9498e;
                } else if (i3 == 4) {
                    function1 = this.this$0.f9639v.f9499f;
                } else {
                    if (i3 != 1 && i3 != 0) {
                        throw new IllegalStateException("invalid ImeAction");
                    }
                    function1 = null;
                }
                if (function1 != null) {
                    function1.invoke(this.this$0.f9630C);
                    mVar = kotlin.m.f33901a;
                }
                if (mVar == null) {
                    this.this$0.f9630C.a(i3);
                }
            }
        };
    }

    @Override // androidx.compose.ui.o
    public final void F0() {
        J();
    }

    @Override // androidx.compose.ui.o
    public final void G0() {
        x0 x0Var = this.f9632E;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f9632E = null;
    }

    @Override // androidx.compose.ui.focus.d
    public final void H(FocusStateImpl focusStateImpl) {
        if (this.f9641z == focusStateImpl.isFocused()) {
            return;
        }
        this.f9641z = focusStateImpl.isFocused();
        this.f9635r.f9666f = O0();
        if (focusStateImpl.isFocused()) {
            if (!this.f9637t || this.f9638u) {
                return;
            }
            Q0();
            return;
        }
        x0 x0Var = this.f9632E;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f9632E = null;
        this.f9633p.a();
    }

    @Override // androidx.compose.ui.node.a0
    public final void J() {
        E.x(this, new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$onObservedReadsChanged$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m168invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168invoke() {
                r rVar = this.this$0;
                rVar.f9628A = (X0) E.o(rVar, AbstractC0801d0.f11942q);
                r rVar2 = this.this$0;
                X0 x1 = rVar2.f9628A;
                if (x1 == null) {
                    return;
                }
                if (((Y0) x1).a() && rVar2.f9641z) {
                    rVar2.Q0();
                    return;
                }
                x0 x0Var = rVar2.f9632E;
                if (x0Var != null) {
                    x0Var.a(null);
                }
                rVar2.f9632E = null;
            }
        });
    }

    public final boolean O0() {
        X0 x1;
        return this.f9641z && (x1 = this.f9628A) != null && ((Y0) x1).a();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0094  */
    @Override // J.d
    public final boolean P(KeyEvent keyEvent) {
        C c = this.f9633p;
        androidx.compose.foundation.text2.input.internal.selection.l lVar = this.f9635r;
        androidx.compose.ui.focus.g gVar = (androidx.compose.ui.focus.g) E.o(this, AbstractC0801d0.f11933f);
        I0 i0P0 = P0();
        this.f9629B.getClass();
        if (androidx.compose.ui.text.A.c(((androidx.compose.foundation.text2.input.j) c.c()).f9709b) || keyEvent.getKeyCode() != 4 || J.c.G(keyEvent) != 1) {
            InputDevice device = keyEvent.getDevice();
            if (device != null && device.supportsSource(513) && !device.isVirtual() && J.c.G(keyEvent) == 2) {
                if (AbstractC0529c.a(19, keyEvent)) {
                    return ((androidx.compose.ui.focus.l) gVar).c(5);
                }
                if (AbstractC0529c.a(20, keyEvent)) {
                    return ((androidx.compose.ui.focus.l) gVar).c(6);
                }
                if (AbstractC0529c.a(21, keyEvent)) {
                    return ((androidx.compose.ui.focus.l) gVar).c(3);
                }
                if (AbstractC0529c.a(22, keyEvent)) {
                    return ((androidx.compose.ui.focus.l) gVar).c(4);
                }
                if (AbstractC0529c.a(23, keyEvent)) {
                    ((C0803e0) i0P0).f11945a.b();
                    return true;
                }
            }
            return false;
        }
        C c10 = lVar.f9662a;
        if (!androidx.compose.ui.text.A.c(((androidx.compose.foundation.text2.input.j) c10.c()).f9709b)) {
            androidx.compose.foundation.text2.input.o oVar = c10.f9558a;
            androidx.compose.foundation.text2.input.e eVar = c10.f9559b;
            TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
            androidx.compose.foundation.text2.input.i iVarB = oVar.b();
            oVar.f9713b.f9594b.t();
            h hVar = oVar.f9713b;
            hVar.h((int) (hVar.e() & 4294967295L), (int) (hVar.e() & 4294967295L));
            h hVar2 = oVar.f9713b;
            if (((androidx.compose.runtime.collection.d) hVar2.f9594b.f5600b).c == 0) {
                androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) iVarB;
                if (!androidx.compose.ui.text.A.b(jVar.f9709b, hVar2.e()) || !kotlin.jvm.internal.h.b(jVar.c, oVar.f9713b.d())) {
                    androidx.compose.foundation.text2.input.o.a(oVar, iVarB, eVar, true, textFieldEditUndoBehavior);
                }
            } else {
                androidx.compose.foundation.text2.input.o.a(oVar, iVarB, eVar, true, textFieldEditUndoBehavior);
            }
        }
        lVar.v(false);
        lVar.w(TextToolbarState.None);
        return true;
    }

    public final I0 P0() {
        I0 i3 = (I0) E.o(this, AbstractC0801d0.f11938m);
        if (i3 != null) {
            return i3;
        }
        throw new IllegalStateException("No software keyboard controller");
    }

    public final void Q0() {
        this.f9632E = D.A(B0(), null, null, new TextFieldDecoratorModifierNode$startInputSession$1(this, null), 3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:186:0x044c  */
    /* JADX WARN: Code duplicated, block: B:195:0x0495  */
    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:315:0x072b  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f6  */
    @Override // J.d
    public final boolean W(KeyEvent keyEvent) {
        Float fValueOf;
        F.d dVarY;
        Integer numA;
        C c = this.f9633p;
        A a2 = this.f9634q;
        androidx.compose.foundation.text2.input.internal.selection.l lVar = this.f9635r;
        boolean z10 = false;
        boolean z11 = this.f9637t && !this.f9638u;
        boolean z12 = this.w;
        p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$onKeyEvent$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m167invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m167invoke() {
                r rVar = this.this$0;
                rVar.f9631D.invoke(new androidx.compose.ui.text.input.k(rVar.f9640y.f9503d));
            }
        };
        X1.b bVar = this.f9629B;
        C0455f c0455f = (C0455f) bVar.f5600b;
        if (J.c.G(keyEvent) == 2) {
            if (keyEvent.getAction() != 0 || Character.isISOControl(keyEvent.getUnicodeChar()) || (numA = ((C0505l) bVar.c).a(keyEvent)) == null) {
                KeyCommand keyCommandA = AbstractC0498e.f9233a.a(keyEvent);
                if (keyCommandA != null && (!keyCommandA.getEditsText() || z11)) {
                    androidx.compose.ui.text.z zVarB = a2.b();
                    if (zVarB != null) {
                        InterfaceC0759p interfaceC0759pD = a2.d();
                        if (interfaceC0759pD == null) {
                            fValueOf = null;
                        } else {
                            if (!interfaceC0759pD.j()) {
                                interfaceC0759pD = null;
                            }
                            if (interfaceC0759pD == null) {
                                fValueOf = null;
                            } else {
                                InterfaceC0759p interfaceC0759p = (InterfaceC0759p) a2.f9554f.getValue();
                                if (interfaceC0759p == null) {
                                    dVarY = null;
                                } else {
                                    if (!interfaceC0759p.j()) {
                                        interfaceC0759p = null;
                                    }
                                    if (interfaceC0759p != null) {
                                        dVarY = interfaceC0759p.y(interfaceC0759pD, true);
                                    } else {
                                        dVarY = null;
                                    }
                                }
                                if (dVarY != null) {
                                    fValueOf = Float.valueOf(F.f.b(dVarY.e()));
                                } else {
                                    fValueOf = null;
                                }
                            }
                        }
                        if (fValueOf != null) {
                            y yVar = new y(c, zVarB, fValueOf.floatValue(), c0455f);
                            androidx.compose.foundation.text2.input.e eVar = c.f9559b;
                            androidx.compose.foundation.text2.input.o oVar = c.f9558a;
                            int i3 = s.f9642a[keyCommandA.ordinal()];
                            String str = yVar.f9705f;
                            switch (i3) {
                                case 1:
                                    lVar.g(false);
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 2:
                                    lVar.t();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 3:
                                    lVar.i();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 4:
                                    TextFieldKeyEventHandler$onKeyEvent$2$1 textFieldKeyEventHandler$onKeyEvent$2$1 = new Function1() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldKeyEventHandler$onKeyEvent$2$1
                                        public final void invoke(y yVar2) {
                                            C0455f c0455f2 = yVar2.c;
                                            c0455f2.f8706b = Float.NaN;
                                            String str2 = yVar2.f9705f;
                                            if (str2.length() > 0) {
                                                if (yVar2.c()) {
                                                    c0455f2.f8706b = Float.NaN;
                                                    if (str2.length() > 0) {
                                                        long j = yVar2.f9704e;
                                                        int i10 = androidx.compose.ui.text.A.c;
                                                        int iR = AbstractC0498e.r((int) (j & 4294967295L), str2);
                                                        if (iR != -1) {
                                                            yVar2.k(iR);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                c0455f2.f8706b = Float.NaN;
                                                if (str2.length() > 0) {
                                                    long j2 = yVar2.f9704e;
                                                    int i11 = androidx.compose.ui.text.A.c;
                                                    int iO = AbstractC0498e.o((int) (j2 & 4294967295L), str2);
                                                    if (iO != -1) {
                                                        yVar2.k(iO);
                                                    }
                                                }
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((y) obj);
                                            return kotlin.m.f33901a;
                                        }
                                    };
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        if (androidx.compose.ui.text.A.c(yVar.f9704e)) {
                                            textFieldKeyEventHandler$onKeyEvent$2$1.invoke((Object) yVar);
                                        } else if (yVar.c()) {
                                            yVar.k(androidx.compose.ui.text.A.f(yVar.f9704e));
                                        } else {
                                            yVar.k(androidx.compose.ui.text.A.e(yVar.f9704e));
                                        }
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 5:
                                    TextFieldKeyEventHandler$onKeyEvent$2$2 textFieldKeyEventHandler$onKeyEvent$2$2 = new Function1() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldKeyEventHandler$onKeyEvent$2$2
                                        public final void invoke(y yVar2) {
                                            C0455f c0455f2 = yVar2.c;
                                            c0455f2.f8706b = Float.NaN;
                                            String str2 = yVar2.f9705f;
                                            if (str2.length() > 0) {
                                                if (yVar2.c()) {
                                                    c0455f2.f8706b = Float.NaN;
                                                    if (str2.length() > 0) {
                                                        long j = yVar2.f9704e;
                                                        int i10 = androidx.compose.ui.text.A.c;
                                                        int iO = AbstractC0498e.o((int) (j & 4294967295L), str2);
                                                        if (iO != -1) {
                                                            yVar2.k(iO);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                c0455f2.f8706b = Float.NaN;
                                                if (str2.length() > 0) {
                                                    long j2 = yVar2.f9704e;
                                                    int i11 = androidx.compose.ui.text.A.c;
                                                    int iR = AbstractC0498e.r((int) (j2 & 4294967295L), str2);
                                                    if (iR != -1) {
                                                        yVar2.k(iR);
                                                    }
                                                }
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((y) obj);
                                            return kotlin.m.f33901a;
                                        }
                                    };
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        if (androidx.compose.ui.text.A.c(yVar.f9704e)) {
                                            textFieldKeyEventHandler$onKeyEvent$2$2.invoke((Object) yVar);
                                        } else if (yVar.c()) {
                                            yVar.k(androidx.compose.ui.text.A.e(yVar.f9704e));
                                        } else {
                                            yVar.k(androidx.compose.ui.text.A.f(yVar.f9704e));
                                        }
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 6:
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        if (yVar.c()) {
                                            c0455f.f8706b = Float.NaN;
                                            if (str.length() > 0) {
                                                yVar.k(yVar.b());
                                            }
                                        } else {
                                            c0455f.f8706b = Float.NaN;
                                            if (str.length() > 0) {
                                                yVar.k(yVar.a());
                                            }
                                        }
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 7:
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        if (yVar.c()) {
                                            c0455f.f8706b = Float.NaN;
                                            if (str.length() > 0) {
                                                yVar.k(yVar.a());
                                            }
                                        } else {
                                            c0455f.f8706b = Float.NaN;
                                            if (str.length() > 0) {
                                                yVar.k(yVar.b());
                                            }
                                        }
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 8:
                                    yVar.g();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 9:
                                    yVar.f();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 10:
                                    if (str.length() > 0) {
                                        yVar.k(yVar.d(zVarB, -1));
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 11:
                                    if (str.length() > 0) {
                                        yVar.k(yVar.d(zVarB, 1));
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 12:
                                    if (str.length() > 0) {
                                        yVar.k(yVar.e(-1));
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 13:
                                    if (str.length() > 0) {
                                        yVar.k(yVar.e(1));
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 14:
                                    yVar.i();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 15:
                                    yVar.h();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 16:
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        if (yVar.c()) {
                                            yVar.i();
                                        } else {
                                            yVar.h();
                                        }
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 17:
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        if (yVar.c()) {
                                            yVar.h();
                                        } else {
                                            yVar.i();
                                        }
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 18:
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        yVar.k(0);
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 19:
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        yVar.k(str.length());
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 20:
                                    if (androidx.compose.ui.text.A.c(yVar.f9704e)) {
                                        int iR = AbstractC0498e.r((int) (yVar.f9704e & 4294967295L), str);
                                        Integer numValueOf = Integer.valueOf(iR);
                                        if (iR == -1) {
                                            numValueOf = null;
                                        }
                                        androidx.compose.ui.text.A a10 = numValueOf != null ? new androidx.compose.ui.text.A(androidx.compose.ui.text.x.b(numValueOf.intValue(), (int) (yVar.f9704e & 4294967295L))) : null;
                                        if (a10 != null) {
                                            C.f(c, a10.f12168a);
                                        }
                                    } else {
                                        C.f(c, yVar.f9704e);
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 21:
                                    if (androidx.compose.ui.text.A.c(yVar.f9704e)) {
                                        int iO = AbstractC0498e.o((int) (yVar.f9704e & 4294967295L), str);
                                        Integer numValueOf2 = Integer.valueOf(iO);
                                        if (iO == -1) {
                                            numValueOf2 = null;
                                        }
                                        androidx.compose.ui.text.A a11 = numValueOf2 != null ? new androidx.compose.ui.text.A(androidx.compose.ui.text.x.b((int) (yVar.f9704e >> 32), numValueOf2.intValue())) : null;
                                        if (a11 != null) {
                                            C.f(c, a11.f12168a);
                                        }
                                    } else {
                                        C.f(c, yVar.f9704e);
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 22:
                                    if (androidx.compose.ui.text.A.c(yVar.f9704e)) {
                                        C.f(c, androidx.compose.ui.text.x.b(yVar.b(), (int) (yVar.f9704e & 4294967295L)));
                                    } else {
                                        C.f(c, yVar.f9704e);
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 23:
                                    if (androidx.compose.ui.text.A.c(yVar.f9704e)) {
                                        C.f(c, androidx.compose.ui.text.x.b((int) (yVar.f9704e >> 32), yVar.a()));
                                    } else {
                                        C.f(c, yVar.f9704e);
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 24:
                                    if (androidx.compose.ui.text.A.c(yVar.f9704e)) {
                                        C.f(c, androidx.compose.ui.text.x.b(zVarB.k(zVarB.g(androidx.compose.ui.text.A.f(yVar.f9704e))), (int) (yVar.f9704e & 4294967295L)));
                                    } else {
                                        C.f(c, yVar.f9704e);
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 25:
                                    if (androidx.compose.ui.text.A.c(yVar.f9704e)) {
                                        long j = yVar.f9704e;
                                        C.f(c, androidx.compose.ui.text.x.b((int) (j >> 32), zVarB.f(zVarB.g(androidx.compose.ui.text.A.e(j)), true)));
                                    } else {
                                        C.f(c, yVar.f9704e);
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 26:
                                    if (z12) {
                                        aVar.invoke();
                                    } else {
                                        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
                                        androidx.compose.foundation.text2.input.i iVarB = oVar.b();
                                        oVar.f9713b.f9594b.t();
                                        h hVar = oVar.f9713b;
                                        hVar.b();
                                        AbstractC0529c.c(hVar, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, 1);
                                        h hVar2 = oVar.f9713b;
                                        if (((androidx.compose.runtime.collection.d) hVar2.f9594b.f5600b).c == 0) {
                                            androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) iVarB;
                                            if (!androidx.compose.ui.text.A.b(jVar.f9709b, hVar2.e()) || !kotlin.jvm.internal.h.b(jVar.c, oVar.f9713b.d())) {
                                                androidx.compose.foundation.text2.input.o.a(oVar, iVarB, eVar, true, textFieldEditUndoBehavior);
                                            }
                                        } else {
                                            androidx.compose.foundation.text2.input.o.a(oVar, iVarB, eVar, true, textFieldEditUndoBehavior);
                                        }
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 27:
                                    if (!z12) {
                                        TextFieldEditUndoBehavior textFieldEditUndoBehavior2 = TextFieldEditUndoBehavior.MergeIfPossible;
                                        androidx.compose.foundation.text2.input.i iVarB2 = oVar.b();
                                        oVar.f9713b.f9594b.t();
                                        h hVar3 = oVar.f9713b;
                                        hVar3.b();
                                        AbstractC0529c.c(hVar3, "\t", 1);
                                        h hVar4 = oVar.f9713b;
                                        if (((androidx.compose.runtime.collection.d) hVar4.f9594b.f5600b).c == 0) {
                                            androidx.compose.foundation.text2.input.j jVar2 = (androidx.compose.foundation.text2.input.j) iVarB2;
                                            if (!androidx.compose.ui.text.A.b(jVar2.f9709b, hVar4.e()) || !kotlin.jvm.internal.h.b(jVar2.c, oVar.f9713b.d())) {
                                                androidx.compose.foundation.text2.input.o.a(oVar, iVarB2, eVar, true, textFieldEditUndoBehavior2);
                                            }
                                        } else {
                                            androidx.compose.foundation.text2.input.o.a(oVar, iVarB2, eVar, true, textFieldEditUndoBehavior2);
                                        }
                                        z10 = true;
                                    }
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 28:
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        yVar.f9704e = androidx.compose.ui.text.x.b(0, str.length());
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 29:
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        if (yVar.c()) {
                                            c0455f.f8706b = Float.NaN;
                                            if (str.length() > 0) {
                                                long j2 = yVar.f9704e;
                                                int i10 = androidx.compose.ui.text.A.c;
                                                int iR2 = AbstractC0498e.r((int) (j2 & 4294967295L), str);
                                                if (iR2 != -1) {
                                                    yVar.k(iR2);
                                                }
                                            }
                                        } else {
                                            c0455f.f8706b = Float.NaN;
                                            if (str.length() > 0) {
                                                long j3 = yVar.f9704e;
                                                int i11 = androidx.compose.ui.text.A.c;
                                                int iO2 = AbstractC0498e.o((int) (j3 & 4294967295L), str);
                                                if (iO2 != -1) {
                                                    yVar.k(iO2);
                                                }
                                            }
                                        }
                                    }
                                    yVar.j();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 30:
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        if (yVar.c()) {
                                            c0455f.f8706b = Float.NaN;
                                            if (str.length() > 0) {
                                                long j9 = yVar.f9704e;
                                                int i12 = androidx.compose.ui.text.A.c;
                                                int iO3 = AbstractC0498e.o((int) (j9 & 4294967295L), str);
                                                if (iO3 != -1) {
                                                    yVar.k(iO3);
                                                }
                                            }
                                        } else {
                                            c0455f.f8706b = Float.NaN;
                                            if (str.length() > 0) {
                                                long j10 = yVar.f9704e;
                                                int i13 = androidx.compose.ui.text.A.c;
                                                int iR3 = AbstractC0498e.r((int) (j10 & 4294967295L), str);
                                                if (iR3 != -1) {
                                                    yVar.k(iR3);
                                                }
                                            }
                                        }
                                    }
                                    yVar.j();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 31:
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        if (yVar.c()) {
                                            c0455f.f8706b = Float.NaN;
                                            if (str.length() > 0) {
                                                yVar.k(yVar.b());
                                            }
                                        } else {
                                            c0455f.f8706b = Float.NaN;
                                            if (str.length() > 0) {
                                                yVar.k(yVar.a());
                                            }
                                        }
                                    }
                                    yVar.j();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 32:
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        if (yVar.c()) {
                                            c0455f.f8706b = Float.NaN;
                                            if (str.length() > 0) {
                                                yVar.k(yVar.a());
                                            }
                                        } else {
                                            c0455f.f8706b = Float.NaN;
                                            if (str.length() > 0) {
                                                yVar.k(yVar.b());
                                            }
                                        }
                                    }
                                    yVar.j();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 33:
                                    yVar.g();
                                    yVar.j();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 34:
                                    yVar.f();
                                    yVar.j();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 35:
                                    yVar.i();
                                    yVar.j();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 36:
                                    yVar.h();
                                    yVar.j();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 37:
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        if (yVar.c()) {
                                            yVar.i();
                                        } else {
                                            yVar.h();
                                        }
                                    }
                                    yVar.j();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 38:
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        if (yVar.c()) {
                                            yVar.h();
                                        } else {
                                            yVar.i();
                                        }
                                    }
                                    yVar.j();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 39:
                                    if (str.length() > 0) {
                                        yVar.k(yVar.d(zVarB, -1));
                                    }
                                    yVar.j();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 40:
                                    if (str.length() > 0) {
                                        yVar.k(yVar.d(zVarB, 1));
                                    }
                                    yVar.j();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 41:
                                    if (str.length() > 0) {
                                        yVar.k(yVar.e(-1));
                                    }
                                    yVar.j();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 42:
                                    if (str.length() > 0) {
                                        yVar.k(yVar.e(1));
                                    }
                                    yVar.j();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 43:
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        yVar.k(0);
                                    }
                                    yVar.j();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 44:
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        yVar.k(str.length());
                                    }
                                    yVar.j();
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 45:
                                    c0455f.f8706b = Float.NaN;
                                    if (str.length() > 0) {
                                        long j11 = yVar.f9704e;
                                        int i14 = androidx.compose.ui.text.A.c;
                                        yVar.k((int) (j11 & 4294967295L));
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 46:
                                    androidx.compose.foundation.text2.input.o oVar2 = (androidx.compose.foundation.text2.input.o) oVar.f9714d.f2102b;
                                    X1.b bVar2 = oVar2.f9712a;
                                    B5.b bVar3 = (B5.b) bVar2.f5600b;
                                    androidx.compose.runtime.snapshots.p pVar = (androidx.compose.runtime.snapshots.p) bVar3.f320b;
                                    androidx.compose.runtime.snapshots.p pVar2 = (androidx.compose.runtime.snapshots.p) bVar3.f320b;
                                    if (!pVar.isEmpty() || ((v.a) ((C0682i0) bVar2.c).getValue()) != null) {
                                        bVar2.w();
                                        if (pVar2.isEmpty()) {
                                            throw new IllegalStateException("It's an error to call undo while there is nothing to undo. Please first check `canUndo` value before calling the `undo` function.");
                                        }
                                        Object objP0 = kotlin.collections.y.p0(pVar2);
                                        ((androidx.compose.runtime.snapshots.p) bVar3.c).add(objP0);
                                        v.a aVar2 = (v.a) objP0;
                                        androidx.compose.foundation.text2.input.i iVarB3 = oVar2.b();
                                        oVar2.f9713b.f9594b.t();
                                        h hVar5 = oVar2.f9713b;
                                        int i15 = aVar2.f37892a;
                                        hVar5.f(i15, aVar2.c.length() + i15, aVar2.f37893b);
                                        long j12 = aVar2.f37894d;
                                        int i16 = androidx.compose.ui.text.A.c;
                                        hVar5.h((int) (j12 >> 32), (int) (j12 & 4294967295L));
                                        androidx.compose.foundation.text2.input.j jVar3 = new androidx.compose.foundation.text2.input.j(oVar2.f9713b.f9593a.toString(), oVar2.f9713b.e(), oVar2.f9713b.d());
                                        oVar2.f(jVar3);
                                        oVar2.c(iVarB3, jVar3);
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                case 47:
                                    androidx.compose.foundation.text2.input.o oVar3 = (androidx.compose.foundation.text2.input.o) oVar.f9714d.f2102b;
                                    X1.b bVar4 = oVar3.f9712a;
                                    B5.b bVar5 = (B5.b) bVar4.f5600b;
                                    androidx.compose.runtime.snapshots.p pVar3 = (androidx.compose.runtime.snapshots.p) bVar5.c;
                                    androidx.compose.runtime.snapshots.p pVar4 = (androidx.compose.runtime.snapshots.p) bVar5.c;
                                    if (!pVar3.isEmpty() && ((v.a) ((C0682i0) bVar4.c).getValue()) == null) {
                                        if (pVar4.isEmpty()) {
                                            throw new IllegalStateException("It's an error to call redo while there is nothing to redo. Please first check `canRedo` value before calling the `redo` function.");
                                        }
                                        Object objP1 = kotlin.collections.y.p0(pVar4);
                                        ((androidx.compose.runtime.snapshots.p) bVar5.f320b).add(objP1);
                                        v.a aVar3 = (v.a) objP1;
                                        androidx.compose.foundation.text2.input.i iVarB4 = oVar3.b();
                                        oVar3.f9713b.f9594b.t();
                                        h hVar6 = oVar3.f9713b;
                                        int i17 = aVar3.f37892a;
                                        hVar6.f(i17, aVar3.f37893b.length() + i17, aVar3.c);
                                        long j13 = aVar3.f37895e;
                                        int i18 = androidx.compose.ui.text.A.c;
                                        hVar6.h((int) (j13 >> 32), (int) (j13 & 4294967295L));
                                        androidx.compose.foundation.text2.input.j jVar4 = new androidx.compose.foundation.text2.input.j(oVar3.f9713b.f9593a.toString(), oVar3.f9713b.e(), oVar3.f9713b.d());
                                        oVar3.f(jVar4);
                                        oVar3.c(iVarB4, jVar4);
                                    }
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                                default:
                                    z10 = true;
                                    if (!androidx.compose.ui.text.A.b(yVar.f9704e, ((androidx.compose.foundation.text2.input.j) yVar.f9703d).f9709b)) {
                                        c.g(yVar.f9704e);
                                    }
                                    return z10;
                            }
                        }
                    }
                    return true;
                }
            } else {
                String string = new StringBuilder(2).appendCodePoint(numA.intValue()).toString();
                if (z11) {
                    androidx.compose.foundation.text2.input.o oVar4 = c.f9558a;
                    androidx.compose.foundation.text2.input.e eVar2 = c.f9559b;
                    TextFieldEditUndoBehavior textFieldEditUndoBehavior3 = TextFieldEditUndoBehavior.MergeIfPossible;
                    androidx.compose.foundation.text2.input.i iVarB5 = oVar4.b();
                    oVar4.f9713b.f9594b.t();
                    h hVar7 = oVar4.f9713b;
                    hVar7.b();
                    AbstractC0529c.c(hVar7, string, 1);
                    h hVar8 = oVar4.f9713b;
                    if (((androidx.compose.runtime.collection.d) hVar8.f9594b.f5600b).c == 0) {
                        androidx.compose.foundation.text2.input.j jVar5 = (androidx.compose.foundation.text2.input.j) iVarB5;
                        if (!androidx.compose.ui.text.A.b(jVar5.f9709b, hVar8.e()) || !kotlin.jvm.internal.h.b(jVar5.c, oVar4.f9713b.d())) {
                            androidx.compose.foundation.text2.input.o.a(oVar4, iVarB5, eVar2, true, textFieldEditUndoBehavior3);
                        }
                    } else {
                        androidx.compose.foundation.text2.input.o.a(oVar4, iVarB5, eVar2, true, textFieldEditUndoBehavior3);
                    }
                    c0455f.f8706b = Float.NaN;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.node.j0
    public final void Z() {
        this.x.Z();
    }

    @Override // androidx.compose.ui.node.InterfaceC0782n
    public final void u(Y y6) {
        this.f9634q.f9554f.setValue(y6);
    }

    @Override // androidx.compose.ui.node.l0
    public final void w0(androidx.compose.ui.semantics.v vVar) {
        androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) this.f9633p.f9558a.b();
        long j = jVar.f9709b;
        androidx.compose.ui.text.f fVar = new androidx.compose.ui.text.f(6, jVar.f9708a.toString(), null);
        kotlin.reflect.y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
        androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.x;
        kotlin.reflect.y[] yVarArr2 = androidx.compose.ui.semantics.t.f12164a;
        kotlin.reflect.y yVar = yVarArr2[14];
        uVar.a(vVar, fVar);
        androidx.compose.ui.semantics.u uVar2 = androidx.compose.ui.semantics.r.f12161y;
        kotlin.reflect.y yVar2 = yVarArr2[15];
        uVar2.a(vVar, new androidx.compose.ui.text.A(j));
        androidx.compose.ui.semantics.t.f(vVar, new Function1() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(List<androidx.compose.ui.text.z> list) {
                androidx.compose.ui.text.z zVarB = this.this$0.f9634q.b();
                return Boolean.valueOf(zVarB != null ? list.add(zVarB) : false);
            }
        });
        if (!this.f9637t) {
            androidx.compose.ui.semantics.t.e(vVar);
        }
        Function1 function1 = new Function1() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$2
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x005e  */
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(androidx.compose.ui.text.f fVar2) {
                r rVar = this.this$0;
                if (rVar.f9638u || !rVar.f9637t) {
                    return Boolean.FALSE;
                }
                C c = rVar.f9633p;
                androidx.compose.foundation.text2.input.o oVar = c.f9558a;
                androidx.compose.foundation.text2.input.e eVar = c.f9559b;
                TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
                androidx.compose.foundation.text2.input.i iVarB = oVar.b();
                oVar.f9713b.f9594b.t();
                h hVar = oVar.f9713b;
                hVar.f(0, hVar.f9593a.length(), "");
                AbstractC0529c.c(hVar, fVar2.toString(), 1);
                h hVar2 = oVar.f9713b;
                if (((androidx.compose.runtime.collection.d) hVar2.f9594b.f5600b).c == 0) {
                    androidx.compose.foundation.text2.input.j jVar2 = (androidx.compose.foundation.text2.input.j) iVarB;
                    if (!androidx.compose.ui.text.A.b(jVar2.f9709b, hVar2.e()) || !kotlin.jvm.internal.h.b(jVar2.c, oVar.f9713b.d())) {
                        androidx.compose.foundation.text2.input.o.a(oVar, iVarB, eVar, true, textFieldEditUndoBehavior);
                    }
                } else {
                    androidx.compose.foundation.text2.input.o.a(oVar, iVarB, eVar, true, textFieldEditUndoBehavior);
                }
                return Boolean.TRUE;
            }
        };
        androidx.compose.ui.semantics.u uVar3 = androidx.compose.ui.semantics.j.f12112h;
        androidx.compose.ui.semantics.a aVar = new androidx.compose.ui.semantics.a(null, function1);
        androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
        kVar.d(uVar3, aVar);
        kVar.d(androidx.compose.ui.semantics.j.f12111g, new androidx.compose.ui.semantics.a(null, new p051dc.o() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$3
            {
                super(3);
            }

            @Override // p051dc.o
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Boolean) obj3).booleanValue());
            }

            public final Boolean invoke(int i3, int i10, boolean z10) {
                androidx.compose.foundation.text2.input.j jVar2 = (androidx.compose.foundation.text2.input.j) (z10 ? this.this$0.f9633p.f9558a.b() : this.this$0.f9633p.c());
                long j2 = jVar2.f9709b;
                if (!this.this$0.f9637t || Math.min(i3, i10) < 0 || Math.max(i3, i10) > jVar2.f9708a.length()) {
                    return Boolean.FALSE;
                }
                int i11 = androidx.compose.ui.text.A.c;
                if (i3 == ((int) (j2 >> 32)) && i10 == ((int) (j2 & 4294967295L))) {
                    return Boolean.TRUE;
                }
                long jB = androidx.compose.ui.text.x.b(i3, i10);
                if (z10 || i3 == i10) {
                    this.this$0.f9635r.w(TextToolbarState.None);
                } else {
                    this.this$0.f9635r.w(TextToolbarState.Selection);
                }
                if (z10) {
                    this.this$0.f9633p.h(jB);
                } else {
                    this.this$0.f9633p.g(jB);
                }
                return Boolean.TRUE;
            }
        }));
        kVar.d(androidx.compose.ui.semantics.j.f12114l, new androidx.compose.ui.semantics.a(null, new Function1() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(androidx.compose.ui.text.f fVar2) {
                r rVar = this.this$0;
                if (rVar.f9638u || !rVar.f9637t) {
                    return Boolean.FALSE;
                }
                C.e(rVar.f9633p, fVar2, null, 4);
                return Boolean.TRUE;
            }
        }));
        androidx.compose.ui.semantics.t.h(vVar, this.f9640y.f9503d, new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$5
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                r rVar = this.this$0;
                rVar.f9631D.invoke(new androidx.compose.ui.text.input.k(rVar.f9640y.f9503d));
                return Boolean.TRUE;
            }
        });
        androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$6
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                if (this.this$0.O0()) {
                    r rVar = this.this$0;
                    if (!rVar.f9638u) {
                        ((C0803e0) rVar.P0()).f11945a.b();
                    }
                } else {
                    AbstractC0716a.C(this.this$0);
                }
                return Boolean.TRUE;
            }
        });
        androidx.compose.ui.semantics.t.i(vVar, null, new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$7
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                if (!this.this$0.O0()) {
                    AbstractC0716a.C(this.this$0);
                }
                this.this$0.f9635r.w(TextToolbarState.Selection);
                return Boolean.TRUE;
            }
        });
        if (!androidx.compose.ui.text.A.c(j)) {
            androidx.compose.ui.semantics.t.c(vVar, new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$8
                {
                    super(0);
                }

                @Override // p051dc.a
                public final Boolean invoke() {
                    this.this$0.f9635r.g(true);
                    return Boolean.TRUE;
                }
            });
            if (this.f9637t && !this.f9638u) {
                androidx.compose.ui.semantics.t.d(vVar, new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$9
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Boolean invoke() {
                        this.this$0.f9635r.i();
                        return Boolean.TRUE;
                    }
                });
            }
        }
        if (!this.f9637t || this.f9638u) {
            return;
        }
        kVar.d(androidx.compose.ui.semantics.j.f12118p, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$10
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                this.this$0.f9635r.t();
                return Boolean.TRUE;
            }
        }));
    }

    @Override // androidx.compose.ui.node.j0
    public final void x(androidx.compose.ui.input.pointer.h hVar, PointerEventPass pointerEventPass, long j) {
        this.x.x(hVar, pointerEventPass, j);
    }

    @Override // androidx.compose.ui.node.l0
    public final boolean y0() {
        return true;
    }
}
