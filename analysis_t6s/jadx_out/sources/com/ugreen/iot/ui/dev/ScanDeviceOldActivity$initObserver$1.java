package com.ugreen.iot.ui.dev;

import F9.C0220x;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C0;
import com.ugreen.uikit.widget.UButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/viewModel/C0;", "state", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/viewModel/C0;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.dev.ScanDeviceOldActivity$initObserver$1", f = "ScanDeviceOldActivity.kt", l = {}, m = "invokeSuspend")
final class ScanDeviceOldActivity$initObserver$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScanDeviceOldActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanDeviceOldActivity$initObserver$1(ScanDeviceOldActivity scanDeviceOldActivity, Continuation<? super ScanDeviceOldActivity$initObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = scanDeviceOldActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ScanDeviceOldActivity$initObserver$1 scanDeviceOldActivity$initObserver$1 = new ScanDeviceOldActivity$initObserver$1(this.this$0, continuation);
        scanDeviceOldActivity$initObserver$1.L$0 = obj;
        return scanDeviceOldActivity$initObserver$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C0 c10, Continuation<? super kotlin.m> continuation) {
        return ((ScanDeviceOldActivity$initObserver$1) create(c10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:56:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:59:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:60:0x0220  */
    /* JADX WARN: Code duplicated, block: B:61:0x0262 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0264  */
    /* JADX WARN: Code duplicated, block: B:63:0x0269  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int size;
        int size2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        C0 c10 = (C0) this.L$0;
        ScanDeviceOldActivity scanDeviceOldActivity = this.this$0;
        int i3 = ScanDeviceOldActivity.w;
        scanDeviceOldActivity.getClass();
        boolean z10 = c10.f29106e;
        boolean z11 = c10.f29107f;
        boolean z12 = !z10 && z11;
        com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity.B()).f2058n, z12);
        Eb.b bVar = scanDeviceOldActivity.f28516n;
        if (bVar != null) {
            ((UButton) bVar.f1359d).setVisibility(z12 ? 0 : 8);
        }
        ((C0220x) scanDeviceOldActivity.B()).k.setVisibility(!z11 ? 0 : 8);
        ((C0220x) scanDeviceOldActivity.B()).f2049b.setVisibility(!z11 ? 0 : 8);
        ((C0220x) scanDeviceOldActivity.B()).f2050d.setVisibility(!z11 ? 0 : 8);
        ScanDeviceOldActivity scanDeviceOldActivity2 = this.this$0;
        com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2056l, false);
        com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2057m, false);
        boolean z13 = c10.f29108g;
        List list = c10.f29109h;
        if (z11) {
            String string = c10.f29106e ? scanDeviceOldActivity2.getString(R.string.add_device) : "";
            kotlin.jvm.internal.h.d(string);
            scanDeviceOldActivity2.I(string);
            com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2060p, false);
            com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2059o, false);
            ((C0220x) scanDeviceOldActivity2.B()).f2053g.setVisibility(8);
            ((C0220x) scanDeviceOldActivity2.B()).f2051e.setVisibility(8);
        } else if (!c10.f29103a || !c10.f29104b) {
            String string2 = scanDeviceOldActivity2.getString(R.string.scan_device_stopped);
            kotlin.jvm.internal.h.f(string2, "getString(...)");
            scanDeviceOldActivity2.I(string2);
            com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2059o, false);
            com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2060p, false);
            com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2057m, true);
            ((C0220x) scanDeviceOldActivity2.B()).f2051e.setVisibility(8);
            ((C0220x) scanDeviceOldActivity2.B()).f2053g.setVisibility(0);
            String string3 = scanDeviceOldActivity2.getString(R.string.scan_device_bluetooth_permission_missing);
            kotlin.jvm.internal.h.f(string3, "getString(...)");
            scanDeviceOldActivity2.J(false, string3, null, new E9.a(27));
        } else if (!c10.c) {
            String string4 = scanDeviceOldActivity2.getString(R.string.scan_device_stopped);
            kotlin.jvm.internal.h.f(string4, "getString(...)");
            scanDeviceOldActivity2.I(string4);
            com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2059o, false);
            com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2060p, false);
            scanDeviceOldActivity2.L(false);
            ((C0220x) scanDeviceOldActivity2.B()).f2051e.setVisibility(8);
            ((C0220x) scanDeviceOldActivity2.B()).f2053g.setVisibility(0);
            String string5 = scanDeviceOldActivity2.getString(R.string.bluetooth_not_turned_on);
            kotlin.jvm.internal.h.f(string5, "getString(...)");
            scanDeviceOldActivity2.J(false, string5, null, new E9.a(27));
        } else if (!c10.f29105d) {
            String string6 = scanDeviceOldActivity2.getString(R.string.scan_device_stopped);
            kotlin.jvm.internal.h.f(string6, "getString(...)");
            scanDeviceOldActivity2.I(string6);
            com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2059o, false);
            com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2060p, false);
            scanDeviceOldActivity2.L(true);
            ((C0220x) scanDeviceOldActivity2.B()).f2051e.setVisibility(8);
            ((C0220x) scanDeviceOldActivity2.B()).f2053g.setVisibility(0);
            String string7 = scanDeviceOldActivity2.getString(R.string.ble_permission_turn_on_gps_title);
            kotlin.jvm.internal.h.f(string7, "getString(...)");
            scanDeviceOldActivity2.J(false, string7, null, new E9.a(27));
        } else if (!z13) {
            if (list != null ? list.isEmpty() : false) {
                String string8 = scanDeviceOldActivity2.getString(R.string.scan_manual_not_found_device);
                kotlin.jvm.internal.h.f(string8, "getString(...)");
                scanDeviceOldActivity2.I(string8);
                com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2059o, false);
                com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2060p, true);
                ((C0220x) scanDeviceOldActivity2.B()).f2051e.setVisibility(8);
                ((C0220x) scanDeviceOldActivity2.B()).f2053g.setVisibility(0);
                String string9 = scanDeviceOldActivity2.getString(R.string.scan_dev_empty_tip_old);
                kotlin.jvm.internal.h.f(string9, "getString(...)");
                scanDeviceOldActivity2.J(false, string9, null, new E9.a(27));
            } else if (z13) {
                if (list != null) {
                    size2 = list.size();
                } else {
                    size2 = 0;
                }
                com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2060p, false);
                if (size2 == 0) {
                    String string10 = scanDeviceOldActivity2.getString(R.string.scan_device_scanning);
                    kotlin.jvm.internal.h.f(string10, "getString(...)");
                    scanDeviceOldActivity2.I(string10);
                    com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2059o, true);
                    ((C0220x) scanDeviceOldActivity2.B()).f2051e.setVisibility(8);
                    ((C0220x) scanDeviceOldActivity2.B()).f2053g.setVisibility(0);
                    String string11 = scanDeviceOldActivity2.getString(R.string.scan_device_pairing_tip);
                    kotlin.jvm.internal.h.f(string11, "getString(...)");
                    scanDeviceOldActivity2.J(false, string11, null, new E9.a(27));
                } else {
                    String string12 = scanDeviceOldActivity2.getString(R.string.scan_device_found_count, Integer.valueOf(size2));
                    kotlin.jvm.internal.h.f(string12, "getString(...)");
                    scanDeviceOldActivity2.I(string12);
                    com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2059o, false);
                    ((C0220x) scanDeviceOldActivity2.B()).f2051e.setVisibility(0);
                    ((C0220x) scanDeviceOldActivity2.B()).f2053g.setVisibility(0);
                    String string13 = scanDeviceOldActivity2.getString(R.string.scan_device_scanning_continued);
                    kotlin.jvm.internal.h.f(string13, "getString(...)");
                    scanDeviceOldActivity2.J(false, string13, null, new E9.a(27));
                }
            } else {
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                String string14 = scanDeviceOldActivity2.getString(R.string.scan_device_found_count, Integer.valueOf(size));
                kotlin.jvm.internal.h.f(string14, "getString(...)");
                scanDeviceOldActivity2.I(string14);
                com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2059o, false);
                com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2060p, false);
                ((C0220x) scanDeviceOldActivity2.B()).f2051e.setVisibility(0);
                ((C0220x) scanDeviceOldActivity2.B()).f2053g.setVisibility(0);
                String string15 = scanDeviceOldActivity2.getString(R.string.scan_device_rescan);
                kotlin.jvm.internal.h.f(string15, "getString(...)");
                scanDeviceOldActivity2.J(true, string15, scanDeviceOldActivity2.getString(R.string.scan_device_rescan), new E(scanDeviceOldActivity2, 4));
            }
        } else if (z13) {
            if (list != null) {
                size2 = list.size();
            } else {
                size2 = 0;
            }
            com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2060p, false);
            if (size2 == 0) {
                String string16 = scanDeviceOldActivity2.getString(R.string.scan_device_scanning);
                kotlin.jvm.internal.h.f(string16, "getString(...)");
                scanDeviceOldActivity2.I(string16);
                com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2059o, true);
                ((C0220x) scanDeviceOldActivity2.B()).f2051e.setVisibility(8);
                ((C0220x) scanDeviceOldActivity2.B()).f2053g.setVisibility(0);
                String string17 = scanDeviceOldActivity2.getString(R.string.scan_device_pairing_tip);
                kotlin.jvm.internal.h.f(string17, "getString(...)");
                scanDeviceOldActivity2.J(false, string17, null, new E9.a(27));
            } else {
                String string18 = scanDeviceOldActivity2.getString(R.string.scan_device_found_count, Integer.valueOf(size2));
                kotlin.jvm.internal.h.f(string18, "getString(...)");
                scanDeviceOldActivity2.I(string18);
                com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2059o, false);
                ((C0220x) scanDeviceOldActivity2.B()).f2051e.setVisibility(0);
                ((C0220x) scanDeviceOldActivity2.B()).f2053g.setVisibility(0);
                String string19 = scanDeviceOldActivity2.getString(R.string.scan_device_scanning_continued);
                kotlin.jvm.internal.h.f(string19, "getString(...)");
                scanDeviceOldActivity2.J(false, string19, null, new E9.a(27));
            }
        } else {
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            String string110 = scanDeviceOldActivity2.getString(R.string.scan_device_found_count, Integer.valueOf(size));
            kotlin.jvm.internal.h.f(string110, "getString(...)");
            scanDeviceOldActivity2.I(string110);
            com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2059o, false);
            com.ugreen.iot.base.t.d(((C0220x) scanDeviceOldActivity2.B()).f2060p, false);
            ((C0220x) scanDeviceOldActivity2.B()).f2051e.setVisibility(0);
            ((C0220x) scanDeviceOldActivity2.B()).f2053g.setVisibility(0);
            String string111 = scanDeviceOldActivity2.getString(R.string.scan_device_rescan);
            kotlin.jvm.internal.h.f(string111, "getString(...)");
            scanDeviceOldActivity2.J(true, string111, scanDeviceOldActivity2.getString(R.string.scan_device_rescan), new E(scanDeviceOldActivity2, 4));
        }
        return kotlin.m.f33901a;
    }
}
