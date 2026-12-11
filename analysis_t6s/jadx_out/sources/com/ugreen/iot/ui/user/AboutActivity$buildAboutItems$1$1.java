package com.ugreen.iot.ui.user;

import androidx.fragment.app.AbstractC0924k0;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dialog.C1575a;
import com.ugreen.uikit.dialog.C1713l;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class AboutActivity$buildAboutItems$1$1 extends FunctionReferenceImpl implements p051dc.a {
    public AboutActivity$buildAboutItems$1$1(Object obj) {
        super(0, obj, AboutActivity.class, "handleVersionClick", "handleVersionClick()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m496invoke();
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m496invoke() {
        AboutActivity aboutActivity = (AboutActivity) this.receiver;
        int i3 = AboutActivity.f28843v;
        Boolean bool = (Boolean) aboutActivity.H().f29191b.b("key_is_upgrade");
        if (!(bool != null ? bool.booleanValue() : false)) {
            String string = aboutActivity.getString(R.string.no_new_version);
            kotlin.jvm.internal.h.f(string, "getString(...)");
            aboutActivity.v(string);
            return;
        }
        String string2 = aboutActivity.getString(R.string.app_update);
        kotlin.jvm.internal.h.f(string2, "getString(...)");
        String str = (String) aboutActivity.H().f29191b.b("key_version_name");
        if (str == null) {
            str = "1.0.0";
        }
        String str2 = (String) aboutActivity.H().f29191b.b("key_change_list");
        if (str2 == null) {
            str2 = "";
        }
        String string3 = aboutActivity.getString(R.string.update);
        kotlin.jvm.internal.h.f(string3, "getString(...)");
        String str3 = (String) aboutActivity.H().f29191b.b("key_file_url");
        String str4 = str3 == null ? "" : str3;
        String str5 = aboutActivity.getString(R.string.update_version) + str + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + aboutActivity.getString(R.string.update_content) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + str2;
        String string4 = aboutActivity.getString(R.string.cancel);
        kotlin.jvm.internal.h.f(string4, "getString(...)");
        C1575a c1575aC = com.bumptech.glide.e.C(string2, str5, string3, string4, true, true);
        AbstractC0924k0 supportFragmentManager = aboutActivity.getSupportFragmentManager();
        kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        C1713l c1713l = new C1713l();
        int i10 = AboutActivity.f28843v;
        c1713l.f29763a = new C1583c(aboutActivity, str4);
        c1575aC.f29687m = new com.ugreen.uikit.dialog.C(c1713l, 3);
        c1575aC.G(supportFragmentManager, "AppVersionUpdateDialog", aboutActivity, c1713l);
    }
}
