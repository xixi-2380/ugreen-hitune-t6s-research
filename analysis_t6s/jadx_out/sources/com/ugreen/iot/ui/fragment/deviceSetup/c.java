package com.ugreen.iot.ui.fragment.deviceSetup;

import android.content.Context;
import android.os.Handler;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28719b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f28718a = i3;
        this.f28719b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i3 = this.f28718a;
        Object obj = this.f28719b;
        switch (i3) {
            case 0:
                ((e) obj).dismiss();
                break;
            case 1:
                Handler handler = I9.a.f2762a;
                Context contextRequireContext = ((e) obj).requireContext();
                kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
                I9.a.a(contextRequireContext, "暂未实现");
                break;
            case 2:
                e eVar = (e) obj;
                eVar.getParentFragment();
                eVar.requireContext();
                break;
            default:
                ((g) obj).getClass();
                break;
        }
    }
}
