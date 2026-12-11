package com.ugreen.iot.ui.fragment.home;

import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C0963v;
import com.ugreen.data.DeviceBean;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DevicesFragment f28759b;
    public final /* synthetic */ DeviceBean c;

    public /* synthetic */ h(DevicesFragment devicesFragment, DeviceBean deviceBean) {
        this.f28758a = 5;
        this.c = deviceBean;
        this.f28759b = devicesFragment;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f28758a;
        kotlin.m mVar = kotlin.m.f33901a;
        DeviceBean deviceBean = this.c;
        DevicesFragment devicesFragment = this.f28759b;
        switch (i3) {
            case 0:
                C0963v c0963vH = A.h(devicesFragment);
                Zc.e eVar = L.f35054a;
                D.A(c0963vH, kotlinx.coroutines.internal.m.f35302a, null, new DevicesFragment$deleteDevice$1(deviceBean, devicesFragment, null), 2);
                return mVar;
            case 1:
                C0963v c0963vH2 = A.h(devicesFragment);
                Zc.e eVar2 = L.f35054a;
                D.A(c0963vH2, kotlinx.coroutines.internal.m.f35302a, null, new DevicesFragment$deleteDevice$1(deviceBean, devicesFragment, null), 2);
                return mVar;
            case 2:
                return DevicesFragment$deleteDevice$1.invokeSuspend$lambda$1$lambda$0(devicesFragment, deviceBean);
            case 3:
                devicesFragment.G(deviceBean);
                return mVar;
            case 4:
                devicesFragment.getClass();
                String mac = deviceBean.getMac();
                if (mac != null) {
                    devicesFragment.t(mac);
                    if (kotlin.collections.s.x0(deviceBean.getTypeName(), com.ugreen.common.a.f27545f)) {
                        devicesFragment.s(mac);
                    }
                    devicesFragment.x().p(0, deviceBean.getMac());
                    devicesFragment.D();
                }
                return mVar;
            case 5:
                String mac2 = deviceBean.getMac();
                if (mac2 != null) {
                    devicesFragment.t(mac2);
                    if (kotlin.collections.s.x0(deviceBean.getTypeName(), com.ugreen.common.a.f27545f)) {
                        devicesFragment.s(mac2);
                    }
                    devicesFragment.x().r(deviceBean.getMac());
                    devicesFragment.x().p(0, deviceBean.getMac());
                }
                return mVar;
            default:
                devicesFragment.G(deviceBean);
                return mVar;
        }
    }

    public /* synthetic */ h(DevicesFragment devicesFragment, DeviceBean deviceBean, int i3) {
        this.f28758a = i3;
        this.f28759b = devicesFragment;
        this.c = deviceBean;
    }
}
