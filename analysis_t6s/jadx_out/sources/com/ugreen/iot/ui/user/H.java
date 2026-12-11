package com.ugreen.iot.ui.user;

import F9.C0209l;
import com.ugreen.uikit.widget.UStateInputView;
import com.ugreen.uikit.widget.UTermsView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class H implements ga.l, androidx.activity.result.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LoginActivity f28889b;

    public /* synthetic */ H(LoginActivity loginActivity, int i3) {
        this.f28888a = i3;
        this.f28889b = loginActivity;
    }

    @Override // ga.l
    public void b(UTermsView uTermsView, boolean z10) {
        int i3 = LoginActivity.f28905u;
        LoginActivity loginActivity = this.f28889b;
        loginActivity.A().f29200b.d(Boolean.valueOf(z10), "key_is_agree");
        if (z10) {
            loginActivity.B().B();
        }
    }

    @Override // androidx.activity.result.c
    public void onActivityResult(Object obj) {
        int i3 = this.f28888a;
        LoginActivity loginActivity = this.f28889b;
        androidx.activity.result.b result = (androidx.activity.result.b) obj;
        switch (i3) {
            case 1:
                int i10 = LoginActivity.f28905u;
                kotlin.jvm.internal.h.g(result, "result");
                if (result.f7483a == -1) {
                    V.a(loginActivity, ((Boolean) loginActivity.f28908m.getValue()).booleanValue(), ((Boolean) loginActivity.f28909n.getValue()).booleanValue());
                    return;
                }
                return;
            case 2:
                int i11 = LoginActivity.f28905u;
                kotlin.jvm.internal.h.g(result, "result");
                if (result.f7483a != -1) {
                    V.a(loginActivity, ((Boolean) loginActivity.f28908m.getValue()).booleanValue(), ((Boolean) loginActivity.f28909n.getValue()).booleanValue());
                    return;
                }
                return;
            default:
                int i12 = LoginActivity.f28905u;
                kotlin.jvm.internal.h.g(result, "result");
                if (result.f7483a == -1) {
                    C0209l c0209l = loginActivity.f28906i;
                    if (c0209l == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((UStateInputView) c0209l.f1950l).setText(null);
                    C0209l c0209l2 = loginActivity.f28906i;
                    if (c0209l2 == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((UStateInputView) c0209l2.k).setText(null);
                    C0209l c0209l3 = loginActivity.f28906i;
                    if (c0209l3 != null) {
                        ((UStateInputView) c0209l3.j).setText(null);
                        return;
                    } else {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                }
                return;
        }
    }
}
