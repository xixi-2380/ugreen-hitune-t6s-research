package com.ugreen.iot.ui.user;

import android.view.View;
import android.webkit.WebView;
import com.tencent.mars.xlog.Log;
import com.ugreen.uikit.widget.UTitleBar;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UserWebViewActivity f29015b;

    public /* synthetic */ j0(UserWebViewActivity userWebViewActivity, int i3) {
        this.f29014a = i3;
        this.f29015b = userWebViewActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i3 = this.f29014a;
        UserWebViewActivity userWebViewActivity = this.f29015b;
        switch (i3) {
            case 0:
                int i10 = UserWebViewActivity.w;
                userWebViewActivity.finish();
                return;
            default:
                int i11 = UserWebViewActivity.w;
                if (!com.ugreen.common.utils.g.h(userWebViewActivity)) {
                    boolean z10 = com.ugreen.common.l.f27667a;
                    Log.e("UserWebViewActivity", "Network is not available, cannot retry");
                    return;
                }
                if (userWebViewActivity.f28965r == 11 || userWebViewActivity.A()) {
                    Eb.f fVar = userWebViewActivity.f28958i;
                    if (fVar == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((UTitleBar) fVar.f1380d).setVisibility(8);
                }
                View view2 = userWebViewActivity.f28962o;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                Eb.f fVar2 = userWebViewActivity.f28958i;
                if (fVar2 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                ((WebView) fVar2.f1382f).setVisibility(0);
                userWebViewActivity.f28964q = false;
                Eb.f fVar3 = userWebViewActivity.f28958i;
                if (fVar3 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                if (!((WebView) fVar3.f1382f).getSettings().getJavaScriptEnabled()) {
                    userWebViewActivity.D();
                    return;
                }
                String str = userWebViewActivity.f28963p;
                if (str == null || !userWebViewActivity.B(str)) {
                    return;
                }
                Eb.f fVar4 = userWebViewActivity.f28958i;
                if (fVar4 != null) {
                    ((WebView) fVar4.f1382f).loadUrl(str);
                    return;
                } else {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
        }
    }
}
