package com.ugreen.iot.ui.user;

import F9.C0209l;
import F9.C0218v;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.viewModel.C1617f0;
import com.ugreen.uikit.dialog.C1713l;
import com.ugreen.uikit.widget.UStateInputView;
import com.ugreen.uikit.widget.UTermsView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class M implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28917b;
    public final /* synthetic */ com.ugreen.iot.base.f c;

    public /* synthetic */ M(com.ugreen.iot.base.f fVar, int i3, int i10) {
        this.f28916a = i10;
        this.c = fVar;
        this.f28917b = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f28916a;
        kotlin.m mVar = kotlin.m.f33901a;
        final int i10 = this.f28917b;
        com.ugreen.iot.base.f fVar = this.c;
        switch (i3) {
            case 0:
                final LoginActivity loginActivity = (LoginActivity) fVar;
                C1713l show = (C1713l) obj;
                int i11 = LoginActivity.f28905u;
                kotlin.jvm.internal.h.g(show, "$this$show");
                final int i12 = 0;
                show.f29763a = new p051dc.a() { // from class: com.ugreen.iot.ui.user.N
                    @Override // p051dc.a
                    public final Object invoke() {
                        int i13 = i12;
                        kotlin.m mVar2 = kotlin.m.f33901a;
                        int i14 = i10;
                        com.ugreen.iot.base.f fVar2 = loginActivity;
                        switch (i13) {
                            case 0:
                                LoginActivity loginActivity2 = (LoginActivity) fVar2;
                                C0209l c0209l = loginActivity2.f28906i;
                                if (c0209l == null) {
                                    kotlin.jvm.internal.h.n("binding");
                                    throw null;
                                }
                                ((UTermsView) c0209l.f1954p).setTermsChecked(true);
                                if (i14 == 0) {
                                    kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(loginActivity2), null, null, new LoginActivity$loginSendMobileEmailCode$1(loginActivity2, null), 3);
                                } else if (i14 == 1) {
                                    com.ugreen.iot.base.f.i();
                                    C1617f0 c1617f0B = loginActivity2.B();
                                    String str = loginActivity2.c;
                                    int iK = loginActivity2.A().k();
                                    C0209l c0209l2 = loginActivity2.f28906i;
                                    if (c0209l2 == null) {
                                        kotlin.jvm.internal.h.n("binding");
                                        throw null;
                                    }
                                    String strValueOf = String.valueOf(((UStateInputView) c0209l2.f1950l).getText());
                                    C0209l c0209l3 = loginActivity2.f28906i;
                                    if (c0209l3 == null) {
                                        kotlin.jvm.internal.h.n("binding");
                                        throw null;
                                    }
                                    String strValueOf2 = String.valueOf(((UStateInputView) c0209l3.k).getText());
                                    C0209l c0209l4 = loginActivity2.f28906i;
                                    if (c0209l4 == null) {
                                        kotlin.jvm.internal.h.n("binding");
                                        throw null;
                                    }
                                    c1617f0B.s(iK, str, strValueOf, strValueOf2, AbstractC1141j.m((UStateInputView) c0209l4.j), 0);
                                }
                                return mVar2;
                            default:
                                RegisterActivity registerActivity = (RegisterActivity) fVar2;
                                int i15 = RegisterActivity.f28943v;
                                ((C0218v) registerActivity.B()).f2031e.setTermsChecked(true);
                                if (i14 == 0) {
                                    registerActivity.K().y(registerActivity.c, kotlin.text.q.l1(String.valueOf(((C0218v) registerActivity.B()).f2033g.getText())).toString());
                                } else if (i14 == 1 && registerActivity.O(true)) {
                                    registerActivity.K().x(registerActivity.c, AbstractC1141j.m(((C0218v) registerActivity.B()).f2033g), AbstractC1141j.m(((C0218v) registerActivity.B()).f2034h), kotlin.text.q.l1(String.valueOf(((C0218v) registerActivity.B()).f2035i.getText())).toString());
                                }
                                return mVar2;
                        }
                    }
                };
                break;
            default:
                final RegisterActivity registerActivity = (RegisterActivity) fVar;
                C1713l show2 = (C1713l) obj;
                int i13 = RegisterActivity.f28943v;
                kotlin.jvm.internal.h.g(show2, "$this$show");
                final int i14 = 1;
                show2.f29763a = new p051dc.a() { // from class: com.ugreen.iot.ui.user.N
                    @Override // p051dc.a
                    public final Object invoke() {
                        int i15 = i14;
                        kotlin.m mVar2 = kotlin.m.f33901a;
                        int i16 = i10;
                        com.ugreen.iot.base.f fVar2 = registerActivity;
                        switch (i15) {
                            case 0:
                                LoginActivity loginActivity2 = (LoginActivity) fVar2;
                                C0209l c0209l = loginActivity2.f28906i;
                                if (c0209l == null) {
                                    kotlin.jvm.internal.h.n("binding");
                                    throw null;
                                }
                                ((UTermsView) c0209l.f1954p).setTermsChecked(true);
                                if (i16 == 0) {
                                    kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(loginActivity2), null, null, new LoginActivity$loginSendMobileEmailCode$1(loginActivity2, null), 3);
                                } else if (i16 == 1) {
                                    com.ugreen.iot.base.f.i();
                                    C1617f0 c1617f0B = loginActivity2.B();
                                    String str = loginActivity2.c;
                                    int iK = loginActivity2.A().k();
                                    C0209l c0209l2 = loginActivity2.f28906i;
                                    if (c0209l2 == null) {
                                        kotlin.jvm.internal.h.n("binding");
                                        throw null;
                                    }
                                    String strValueOf = String.valueOf(((UStateInputView) c0209l2.f1950l).getText());
                                    C0209l c0209l3 = loginActivity2.f28906i;
                                    if (c0209l3 == null) {
                                        kotlin.jvm.internal.h.n("binding");
                                        throw null;
                                    }
                                    String strValueOf2 = String.valueOf(((UStateInputView) c0209l3.k).getText());
                                    C0209l c0209l4 = loginActivity2.f28906i;
                                    if (c0209l4 == null) {
                                        kotlin.jvm.internal.h.n("binding");
                                        throw null;
                                    }
                                    c1617f0B.s(iK, str, strValueOf, strValueOf2, AbstractC1141j.m((UStateInputView) c0209l4.j), 0);
                                }
                                return mVar2;
                            default:
                                RegisterActivity registerActivity2 = (RegisterActivity) fVar2;
                                int i17 = RegisterActivity.f28943v;
                                ((C0218v) registerActivity2.B()).f2031e.setTermsChecked(true);
                                if (i16 == 0) {
                                    registerActivity2.K().y(registerActivity2.c, kotlin.text.q.l1(String.valueOf(((C0218v) registerActivity2.B()).f2033g.getText())).toString());
                                } else if (i16 == 1 && registerActivity2.O(true)) {
                                    registerActivity2.K().x(registerActivity2.c, AbstractC1141j.m(((C0218v) registerActivity2.B()).f2033g), AbstractC1141j.m(((C0218v) registerActivity2.B()).f2034h), kotlin.text.q.l1(String.valueOf(((C0218v) registerActivity2.B()).f2035i.getText())).toString());
                                }
                                return mVar2;
                        }
                    }
                };
                break;
        }
        return mVar;
    }
}
