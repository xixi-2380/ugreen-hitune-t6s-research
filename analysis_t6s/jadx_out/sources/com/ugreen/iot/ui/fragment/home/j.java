package com.ugreen.iot.ui.fragment.home;

import com.ugreen.data.DeviceBean;
import com.ugreen.uikit.dialog.C1713l;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DevicesFragment f28763b;
    public final /* synthetic */ DeviceBean c;

    public /* synthetic */ j(DevicesFragment devicesFragment, DeviceBean deviceBean, int i3) {
        this.f28762a = i3;
        this.f28763b = devicesFragment;
        this.c = deviceBean;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f28762a) {
            case 0:
                return DevicesFragment$deleteDevice$1.invokeSuspend$lambda$1(this.f28763b, this.c, (C1713l) obj);
            default:
                String name = (String) obj;
                kotlin.jvm.internal.h.g(name, "name");
                if (!kotlin.text.q.N0(name)) {
                    DevicesFragment devicesFragment = this.f28763b;
                    devicesFragment.x().o(this.c.getMac(), name);
                    devicesFragment.D();
                }
                return kotlin.m.f33901a;
        }
    }
}
