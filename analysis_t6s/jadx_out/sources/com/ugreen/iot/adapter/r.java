package com.ugreen.iot.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.M0;
import com.ugreen.data.EnvData;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.user.EnvActivity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends com.ugreen.iot.base.h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f28318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f28319h;

    public r(EnvActivity envActivity) {
        super(envActivity);
        this.f28318g = "";
        this.f28319h = "";
    }

    @Override // com.ugreen.iot.base.h
    public final void a(M0 m2, Object obj) {
        C1553q holder = (C1553q) m2;
        EnvData e10 = (EnvData) obj;
        kotlin.jvm.internal.h.g(holder, "holder");
        TextView textView = holder.f28316a;
        kotlin.jvm.internal.h.g(e10, "e");
        String str = this.f28319h;
        if (kotlin.jvm.internal.h.b(str, "zh") || kotlin.jvm.internal.h.b(str, "zh-Hans")) {
            textView.setText(e10.getCountry() + "  (" + e10.getCountryId() + ")");
        } else {
            textView.setText(e10.getCountryEn() + "  (" + e10.getCountryId() + ")");
        }
        View view = holder.f28317b;
        String country = e10.getCountry();
        String str2 = this.f28318g;
        view.setSelected(kotlin.jvm.internal.h.b(country, str2));
        kotlin.jvm.internal.h.b(e10.getCountry(), str2);
    }

    @Override // com.ugreen.iot.base.h
    public final int b() {
        return R.layout.item_env;
    }

    @Override // com.ugreen.iot.base.h
    public final M0 c(View view) {
        C1553q c1553q = new C1553q(view);
        View viewFindViewById = view.findViewById(R.id.tv_env_name);
        kotlin.jvm.internal.h.f(viewFindViewById, "findViewById(...)");
        c1553q.f28316a = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.iv_select);
        kotlin.jvm.internal.h.f(viewFindViewById2, "findViewById(...)");
        c1553q.f28317b = viewFindViewById2;
        return c1553q;
    }
}
