package com.ugreen.iot.ui.dev;

import android.content.Intent;
import com.ugreen.iot.ui.permission.BleBlockReason;
import com.ugreen.iot.viewModel.C0;
import com.ugreen.iot.viewModel.E0;
import com.ugreen.iot.viewModel.InterfaceC1618g;
import com.ugreen.uikit.dialog.C1713l;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class K implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ScanDeviceOldActivity f28483b;

    public /* synthetic */ K(ScanDeviceOldActivity scanDeviceOldActivity, int i3) {
        this.f28482a = i3;
        this.f28483b = scanDeviceOldActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p022b9.f fVar;
        U0 u3;
        Object value;
        C0 setState;
        int i3 = this.f28482a;
        Object obj2 = null;
        kotlin.m mVar = kotlin.m.f33901a;
        ScanDeviceOldActivity scanDeviceOldActivity = this.f28483b;
        switch (i3) {
            case 0:
                return ScanDeviceOldActivity$showAppUpgradeDialog$1.invokeSuspend$lambda$1(scanDeviceOldActivity, (C1713l) obj);
            case 1:
                BleBlockReason bleBlockReason = (BleBlockReason) obj;
                int i10 = ScanDeviceOldActivity.w;
                scanDeviceOldActivity.H().f29117l.d(bleBlockReason != null ? bleBlockReason.name() : null, "key_last_dialog_reason");
                return mVar;
            case 2:
                p022b9.f it = (p022b9.f) obj;
                int i11 = ScanDeviceOldActivity.w;
                kotlin.jvm.internal.h.g(it, "it");
                E0 e0H = scanDeviceOldActivity.H();
                for (Object obj3 : ((C0) e0H.l()).f29110i) {
                    if (((p022b9.f) obj3).getId() == it.getId()) {
                        obj2 = obj3;
                        fVar = (p022b9.f) obj2;
                        if (fVar != null && !e0H.f29205i) {
                            u3 = e0H.f29201e;
                            do {
                                value = u3.getValue();
                                setState = (C0) ((InterfaceC1618g) value);
                                kotlin.jvm.internal.h.g(setState, "$this$setState");
                            } while (!u3.j(value, C0.a(setState, false, false, false, false, false, false, false, null, null, fVar, 511)));
                        }
                        return mVar;
                    }
                }
                fVar = (p022b9.f) obj2;
                if (fVar != null) {
                    u3 = e0H.f29201e;
                    do {
                        value = u3.getValue();
                        setState = (C0) ((InterfaceC1618g) value);
                        kotlin.jvm.internal.h.g(setState, "$this$setState");
                    } while (!u3.j(value, C0.a(setState, false, false, false, false, false, false, false, null, null, fVar, 511)));
                }
                return mVar;
            default:
                p022b9.g product = (p022b9.g) obj;
                int i12 = ScanDeviceOldActivity.w;
                kotlin.jvm.internal.h.g(product, "product");
                scanDeviceOldActivity.H().s();
                if (kotlin.jvm.internal.h.b(product.getEnablePairModeGuide(), "1")) {
                    Intent intentPutExtra = new Intent(scanDeviceOldActivity, (Class<?>) ScanPairingModeActivity.class).putExtra("product", product);
                    kotlin.jvm.internal.h.f(intentPutExtra, "putExtra(...)");
                    scanDeviceOldActivity.startActivity(intentPutExtra);
                } else {
                    Intent intentPutExtra2 = new Intent(scanDeviceOldActivity, (Class<?>) ManualScanDeviceOldActivity.class).putExtra("product", product);
                    kotlin.jvm.internal.h.f(intentPutExtra2, "putExtra(...)");
                    scanDeviceOldActivity.startActivity(intentPutExtra2);
                }
                return mVar;
        }
    }
}
