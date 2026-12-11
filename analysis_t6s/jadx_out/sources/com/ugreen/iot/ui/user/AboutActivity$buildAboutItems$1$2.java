package com.ugreen.iot.ui.user;

import androidx.p011lifecycle.C0963v;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class AboutActivity$buildAboutItems$1$2 extends FunctionReferenceImpl implements p051dc.a {
    public AboutActivity$buildAboutItems$1$2(Object obj) {
        super(0, obj, AboutActivity.class, "openOfficialWebsiteTip", "openOfficialWebsiteTip()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m497invoke();
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m497invoke() {
        AboutActivity aboutActivity = (AboutActivity) this.receiver;
        int i3 = AboutActivity.f28843v;
        String string = aboutActivity.getString(R.string.tip);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        String string2 = aboutActivity.getString(R.string.open_official_site_tip);
        kotlin.jvm.internal.h.f(string2, "getString(...)");
        String string3 = aboutActivity.getString(R.string.confirm);
        kotlin.jvm.internal.h.f(string3, "getString(...)");
        String url = aboutActivity.f28848r;
        kotlin.jvm.internal.h.g(url, "url");
        C0963v c0963vH = androidx.p011lifecycle.A.h(aboutActivity);
        Zc.e eVar = kotlinx.coroutines.L.f35054a;
        kotlinx.coroutines.D.A(c0963vH, kotlinx.coroutines.internal.m.f35302a, null, new AboutActivity$showTipDialog$1(aboutActivity, string, string2, string3, url, null), 2);
    }
}
