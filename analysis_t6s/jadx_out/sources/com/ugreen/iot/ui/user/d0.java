package com.ugreen.iot.ui.user;

import android.os.Bundle;
import com.ugreen.uikit.widget.UTermsView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d0 implements ga.l, androidx.activity.result.c, androidx.fragment.app.p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.base.k f28992a;

    public /* synthetic */ d0(com.ugreen.iot.base.k kVar) {
        this.f28992a = kVar;
    }

    @Override // androidx.fragment.app.p0
    public void a(String str, Bundle bundle) {
        PersonalInformationActivity personalInformationActivity = (PersonalInformationActivity) this.f28992a;
        int i3 = PersonalInformationActivity.f28937r;
        kotlin.jvm.internal.h.g(str, "<unused var>");
        String string = bundle.getString("name");
        if (string == null) {
            string = "";
        }
        personalInformationActivity.H().f29264b.d(string, "key_nick_name");
        if (kotlin.text.q.N0(string)) {
            return;
        }
        personalInformationActivity.I().E(string, "");
    }

    @Override // ga.l
    public void b(UTermsView uTermsView, boolean z10) {
        RegisterActivity registerActivity = (RegisterActivity) this.f28992a;
        int i3 = RegisterActivity.f28943v;
        registerActivity.J().f29266b.d(Boolean.valueOf(z10), "key_is_agree");
        if (z10) {
            registerActivity.K().B();
        }
    }

    @Override // androidx.activity.result.c
    public void onActivityResult(Object obj) {
        RegisterActivity registerActivity = (RegisterActivity) this.f28992a;
        androidx.activity.result.b result = (androidx.activity.result.b) obj;
        int i3 = RegisterActivity.f28943v;
        kotlin.jvm.internal.h.g(result, "result");
        if (result.f7483a != -1) {
            V.a(registerActivity, ((Boolean) registerActivity.f28947q.getValue()).booleanValue(), ((Boolean) registerActivity.f28948r.getValue()).booleanValue());
        }
    }
}
