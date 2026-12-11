package com.ugreen.iot.ui.user;

import F9.C0209l;
import F9.C0218v;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.viewModel.C1617f0;
import com.ugreen.uikit.widget.UStateInputView;
import com.ugreen.uikit.widget.UTermsView;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class K implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.base.f f28897b;

    public /* synthetic */ K(com.ugreen.iot.base.f fVar, int i3) {
        this.f28896a = i3;
        this.f28897b = fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InputMethodManager inputMethodManager;
        int i3 = this.f28896a;
        kotlin.m mVar = kotlin.m.f33901a;
        com.ugreen.iot.base.f fVar = this.f28897b;
        switch (i3) {
            case 0:
                LoginActivity loginActivity = (LoginActivity) fVar;
                ((Boolean) obj2).getClass();
                int i10 = LoginActivity.f28905u;
                kotlin.jvm.internal.h.g((UTermsView) obj, "<unused var>");
                View currentFocus = loginActivity.getCurrentFocus();
                if (currentFocus != null && (inputMethodManager = (InputMethodManager) loginActivity.getSystemService(InputMethodManager.class)) != null) {
                    inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                }
                if (loginActivity.G(true)) {
                    C0209l c0209l = loginActivity.f28906i;
                    if (c0209l == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    if (((UTermsView) c0209l.f1954p).internalChecked) {
                        com.ugreen.iot.base.f.i();
                        C1617f0 c1617f0B = loginActivity.B();
                        String str = loginActivity.c;
                        int iK = loginActivity.A().k();
                        C0209l c0209l2 = loginActivity.f28906i;
                        if (c0209l2 == null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        String strValueOf = String.valueOf(((UStateInputView) c0209l2.f1950l).getText());
                        C0209l c0209l3 = loginActivity.f28906i;
                        if (c0209l3 == null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        String strValueOf2 = String.valueOf(((UStateInputView) c0209l3.k).getText());
                        C0209l c0209l4 = loginActivity.f28906i;
                        if (c0209l4 == null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        c1617f0B.s(iK, str, strValueOf, strValueOf2, AbstractC1141j.m((UStateInputView) c0209l4.j), 0);
                    } else {
                        loginActivity.D(1);
                    }
                }
                return mVar;
            default:
                RegisterActivity registerActivity = (RegisterActivity) fVar;
                ((Boolean) obj2).getClass();
                int i11 = RegisterActivity.f28943v;
                kotlin.jvm.internal.h.g((UTermsView) obj, "<unused var>");
                if (registerActivity.O(true)) {
                    if (((C0218v) registerActivity.B()).f2031e.internalChecked) {
                        registerActivity.K().x(registerActivity.c, AbstractC1141j.m(((C0218v) registerActivity.B()).f2033g), AbstractC1141j.m(((C0218v) registerActivity.B()).f2034h), kotlin.text.q.l1(String.valueOf(((C0218v) registerActivity.B()).f2035i.getText())).toString());
                    } else {
                        registerActivity.M(1);
                    }
                }
                return mVar;
        }
    }
}
