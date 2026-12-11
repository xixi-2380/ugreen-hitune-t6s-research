package com.ugreen.iot.viewModel;

import com.ugreen.data.DeviceBean;
import com.ugreen.data.EnvData;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1639x implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29278b;

    public /* synthetic */ C1639x(Object obj, int i3) {
        this.f29277a = i3;
        this.f29278b = obj;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f29277a) {
            case 0:
                return EnvViewModel$selectEnv$1.invokeSuspend$lambda$2$lambda$1((EnvData) this.f29278b);
            case 1:
                return ((C1619g0) this.f29278b).f29231e.c("tab", MainTab.Device);
            case 2:
                return new z0((p008a9.b) ((p008a9.c) this.f29278b));
            default:
                return new A0((DeviceBean) this.f29278b);
        }
    }
}
