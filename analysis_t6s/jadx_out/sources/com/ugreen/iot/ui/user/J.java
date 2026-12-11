package com.ugreen.iot.ui.user;

import F9.C0209l;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C1617f0;
import com.ugreen.iot.viewModel.C1635t;
import com.ugreen.uikit.widget.UStateInputView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class J implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LoginActivity f28895b;

    public /* synthetic */ J(LoginActivity loginActivity, int i3) {
        this.f28894a = i3;
        this.f28895b = loginActivity;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f28894a;
        kotlin.m mVar = kotlin.m.f33901a;
        LoginActivity loginActivity = this.f28895b;
        switch (i3) {
            case 0:
                int i10 = LoginActivity.f28905u;
                String countryCode = loginActivity.c;
                String string = loginActivity.getString(R.string.userAgreement);
                kotlin.jvm.internal.h.f(string, "getString(...)");
                kotlin.jvm.internal.h.g(countryCode, "countryCode");
                Intent intent = new Intent(loginActivity, (Class<?>) UserWebViewActivity.class);
                intent.putExtra("type", 1);
                intent.putExtra("countryId", countryCode);
                intent.putExtra("title", string);
                loginActivity.startActivity(intent);
                return mVar;
            case 1:
                int i11 = LoginActivity.f28905u;
                String countryCode2 = loginActivity.c;
                String string2 = loginActivity.getString(R.string.privacy_policy_str);
                kotlin.jvm.internal.h.f(string2, "getString(...)");
                kotlin.jvm.internal.h.g(countryCode2, "countryCode");
                Intent intent2 = new Intent(loginActivity, (Class<?>) UserWebViewActivity.class);
                intent2.putExtra("type", 2);
                intent2.putExtra("countryId", countryCode2);
                intent2.putExtra("title", string2);
                loginActivity.startActivity(intent2);
                return mVar;
            case 2:
                int i12 = LoginActivity.f28905u;
                String countryCode3 = loginActivity.c;
                String string3 = loginActivity.getString(R.string.personal_info_collection_str);
                kotlin.jvm.internal.h.f(string3, "getString(...)");
                kotlin.jvm.internal.h.g(countryCode3, "countryCode");
                Intent intent3 = new Intent(loginActivity, (Class<?>) UserWebViewActivity.class);
                intent3.putExtra("type", 3);
                intent3.putExtra("countryId", countryCode3);
                intent3.putExtra("title", string3);
                loginActivity.startActivity(intent3);
                return mVar;
            case 3:
                int i13 = LoginActivity.f28905u;
                Intent intent4 = loginActivity.getIntent();
                kotlin.jvm.internal.h.f(intent4, "getIntent(...)");
                return Boolean.valueOf(intent4.getBooleanExtra("login_flow_can_return_to_entry", false));
            case 4:
                int i14 = LoginActivity.f28905u;
                loginActivity.o();
                loginActivity.A().f29200b.d("", "key_password_text");
                loginActivity.A().f29200b.d("", "key_code_text");
                C0209l c0209l = loginActivity.f28906i;
                if (c0209l == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                ((UStateInputView) c0209l.k).setText(null);
                C0209l c0209l2 = loginActivity.f28906i;
                if (c0209l2 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                ((UStateInputView) c0209l2.j).setText(null);
                boolean zB = kotlin.jvm.internal.h.b(loginActivity.c, "CN");
                String strA = T.a(zB);
                loginActivity.A().f29200b.d(strA, "key_account_text");
                C0209l c0209l3 = loginActivity.f28906i;
                if (c0209l3 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                ((UStateInputView) c0209l3.f1950l).setText(strA);
                if (strA.length() > 0) {
                    C0209l c0209l4 = loginActivity.f28906i;
                    if (c0209l4 == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((UStateInputView) c0209l4.f1950l).getEditText().setSelection(strA.length());
                }
                if (zB) {
                    C0209l c0209l5 = loginActivity.f28906i;
                    if (c0209l5 == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((UStateInputView) c0209l5.f1950l).setHint(loginActivity.getString(R.string.phone_placeholder));
                    C0209l c0209l6 = loginActivity.f28906i;
                    if (c0209l6 == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((UStateInputView) c0209l6.f1950l).setInputType(2);
                } else {
                    C0209l c0209l7 = loginActivity.f28906i;
                    if (c0209l7 == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((UStateInputView) c0209l7.f1950l).setHint(loginActivity.getString(R.string.email_placeholder));
                    C0209l c0209l8 = loginActivity.f28906i;
                    if (c0209l8 == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((UStateInputView) c0209l8.f1950l).setInputType(1);
                }
                loginActivity.z().c(loginActivity.A().i(), !zB);
                loginActivity.C("Login.envDialog.onEnvSet.afterEnvWrite", "");
                ((C1635t) loginActivity.k.getValue()).l();
                return mVar;
            case 5:
                int i15 = LoginActivity.f28905u;
                com.ugreen.iot.base.f.i();
                C1617f0 c1617f0B = loginActivity.B();
                String str = loginActivity.c;
                int iK = loginActivity.A().k();
                C0209l c0209l9 = loginActivity.f28906i;
                if (c0209l9 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                String strValueOf = String.valueOf(((UStateInputView) c0209l9.f1950l).getText());
                C0209l c0209l10 = loginActivity.f28906i;
                if (c0209l10 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                String strValueOf2 = String.valueOf(((UStateInputView) c0209l10.k).getText());
                C0209l c0209l11 = loginActivity.f28906i;
                if (c0209l11 != null) {
                    c1617f0B.s(iK, str, strValueOf, strValueOf2, AbstractC1141j.m((UStateInputView) c0209l11.j), 1);
                    return mVar;
                }
                kotlin.jvm.internal.h.n("binding");
                throw null;
            case 6:
                int i16 = LoginActivity.f28905u;
                Intent intent5 = loginActivity.getIntent();
                kotlin.jvm.internal.h.f(intent5, "getIntent(...)");
                return Boolean.valueOf(intent5.getBooleanExtra("login_flow_open_mine", false));
            case 7:
                C0209l c0209l12 = loginActivity.f28906i;
                if (c0209l12 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                UStateInputView uStateInputView = (UStateInputView) c0209l12.f1950l;
                if (c0209l12 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                RecyclerView recyclerView = (RecyclerView) c0209l12.f1952n;
                if (c0209l12 != null) {
                    return new C1603x(uStateInputView, recyclerView, c0209l12.c, new L(loginActivity, 10));
                }
                kotlin.jvm.internal.h.n("binding");
                throw null;
            default:
                int i17 = LoginActivity.f28905u;
                return new com.ugreen.iot.ui.dialog.u(loginActivity, new J(loginActivity, 4));
        }
    }
}
