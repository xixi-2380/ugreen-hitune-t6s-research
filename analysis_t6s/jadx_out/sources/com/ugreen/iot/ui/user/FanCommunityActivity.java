package com.ugreen.iot.ui.user;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UTitleBar;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/iot/ui/user/FanCommunityActivity;", "Lcom/ugreen/iot/base/f;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FanCommunityActivity extends com.ugreen.iot.base.f {
    public static final /* synthetic */ int j = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Eb.c f28880i;

    @Override // com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_fan_community, (ViewGroup) null, false);
        int i3 = R.id.ivBackground;
        if (((ImageView) p095h3.d.t(R.id.ivBackground, viewInflate)) != null) {
            i3 = R.id.titleBar;
            UTitleBar uTitleBar = (UTitleBar) p095h3.d.t(R.id.titleBar, viewInflate);
            if (uTitleBar != null) {
                LinearLayout linearLayout = (LinearLayout) viewInflate;
                this.f28880i = new Eb.c(linearLayout, uTitleBar, 5);
                setContentView(linearLayout);
                Eb.c cVar = this.f28880i;
                if (cVar != null) {
                    ((UTitleBar) cVar.c).setOnBackClickListener(new ViewOnClickListenerC1597q(this, 1));
                    return;
                } else {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }
}
