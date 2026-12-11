package com.ugreen.iot.viewModel;

import com.ugreen.data.DeviceBean;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class N implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29150a;

    public /* synthetic */ N(int i3) {
        this.f29150a = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f29150a) {
            case 0:
                DeviceBean deviceBean = (DeviceBean) obj;
                Integer state = deviceBean.getState();
                boolean z10 = false;
                Boolean boolValueOf = Boolean.valueOf(state != null && state.intValue() == 1 && kotlin.jvm.internal.h.b(deviceBean.getConnectState(), Boolean.TRUE));
                DeviceBean deviceBean2 = (DeviceBean) obj2;
                Integer state2 = deviceBean2.getState();
                if (state2 != null && state2.intValue() == 1 && kotlin.jvm.internal.h.b(deviceBean2.getConnectState(), Boolean.TRUE)) {
                    z10 = true;
                }
                return R5.a.l(boolValueOf, Boolean.valueOf(z10));
            default:
                DeviceBean deviceBean3 = (DeviceBean) obj;
                Integer state3 = deviceBean3.getState();
                boolean z11 = false;
                Boolean boolValueOf2 = Boolean.valueOf(state3 != null && state3.intValue() == 1 && kotlin.jvm.internal.h.b(deviceBean3.getConnectState(), Boolean.TRUE));
                DeviceBean deviceBean4 = (DeviceBean) obj2;
                Integer state4 = deviceBean4.getState();
                if (state4 != null && state4.intValue() == 1 && kotlin.jvm.internal.h.b(deviceBean4.getConnectState(), Boolean.TRUE)) {
                    z11 = true;
                }
                return R5.a.l(boolValueOf2, Boolean.valueOf(z11));
        }
    }
}
