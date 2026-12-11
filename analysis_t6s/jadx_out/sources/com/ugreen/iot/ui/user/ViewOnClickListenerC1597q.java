package com.ugreen.iot.ui.user;

import F9.C0203f;
import android.os.Bundle;
import android.view.View;
import com.facebook.hermes.intl.Constants;
import com.ugreen.iot.R;

/* JADX INFO: renamed from: com.ugreen.iot.ui.user.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ViewOnClickListenerC1597q implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.base.f f29038b;

    public /* synthetic */ ViewOnClickListenerC1597q(com.ugreen.iot.base.f fVar, int i3) {
        this.f29037a = i3;
        this.f29038b = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i3 = this.f29037a;
        com.ugreen.iot.base.f fVar = this.f29038b;
        switch (i3) {
            case 0:
                ConnectUsActivity connectUsActivity = (ConnectUsActivity) fVar;
                int i10 = ConnectUsActivity.f28870r;
                String url = ((C0203f) connectUsActivity.B()).f1908g.getText().toString();
                String string = connectUsActivity.getString(R.string.tip);
                kotlin.jvm.internal.h.f(string, "getString(...)");
                String string2 = connectUsActivity.getString(R.string.open_official_site_tip);
                kotlin.jvm.internal.h.f(string2, "getString(...)");
                String string3 = connectUsActivity.getString(R.string.confirm);
                kotlin.jvm.internal.h.f(string3, "getString(...)");
                kotlin.jvm.internal.h.g(url, "url");
                String string4 = connectUsActivity.getString(R.string.cancel);
                com.ugreen.iot.ui.dialog.F f10 = new com.ugreen.iot.ui.dialog.F();
                Bundle bundle = new Bundle();
                bundle.putString("title", string);
                bundle.putString("tip", string2);
                bundle.putString(Constants.SENSITIVITY_ACCENT, string3);
                bundle.putString("hint", string4);
                f10.setArguments(bundle);
                f10.j = new com.ugreen.unisdk.h6magic.jl.operate.c(25, f10, url, connectUsActivity);
                f10.show(connectUsActivity.getSupportFragmentManager(), string);
                break;
            default:
                int i11 = FanCommunityActivity.j;
                ((FanCommunityActivity) fVar).finish();
                break;
        }
    }
}
