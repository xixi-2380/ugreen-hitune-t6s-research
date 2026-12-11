package com.ugreen.iot.ui.fragment.home;

import androidx.fragment.app.M;
import androidx.p011lifecycle.A;
import com.ugreen.iot.ui.MainActivity;
import com.ugreen.rnmodule.ear.model.HomeBarRectType;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28753b;

    public /* synthetic */ e(Object obj, int i3) {
        this.f28752a = i3;
        this.f28753b = obj;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f28752a) {
            case 0:
                DevicesFragment devicesFragment = (DevicesFragment) this.f28753b;
                D.A(A.h(devicesFragment), null, null, new DevicesFragment$initRnModule$4$1(devicesFragment, null), 3);
                return kotlin.m.f33901a;
            case 1:
                DevicesFragment devicesFragment2 = (DevicesFragment) this.f28753b;
                D.A(A.h(devicesFragment2), null, null, new DevicesFragment$initWhiteNoiseRnModule$3$1(devicesFragment2, null), 3);
                return kotlin.m.f33901a;
            case 2:
                HomeBarRectType homeBarRectType = ((DevicesFragment) this.f28753b).x().f29161E;
                return homeBarRectType == null ? new HomeBarRectType(0, 0, 0, 0) : homeBarRectType;
            case 3:
                M mRequireActivity = ((DevicesFragment) this.f28753b).requireActivity();
                kotlin.jvm.internal.h.e(mRequireActivity, "null cannot be cast to non-null type com.ugreen.iot.ui.MainActivity");
                return ((MainActivity) mRequireActivity).F();
            default:
                return DevicesFragment$showMobileNetworkDownloadDialog$1.invokeSuspend$lambda$1$lambda$0((String) this.f28753b);
        }
    }
}
