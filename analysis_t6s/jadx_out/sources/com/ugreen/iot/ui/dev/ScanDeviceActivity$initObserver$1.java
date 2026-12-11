package com.ugreen.iot.ui.dev;

import F9.C0219w;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C0;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/viewModel/C0;", "state", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/viewModel/C0;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.dev.ScanDeviceActivity$initObserver$1", f = "ScanDeviceActivity.kt", l = {}, m = "invokeSuspend")
final class ScanDeviceActivity$initObserver$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScanDeviceActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanDeviceActivity$initObserver$1(ScanDeviceActivity scanDeviceActivity, Continuation<? super ScanDeviceActivity$initObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = scanDeviceActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(ScanDeviceActivity scanDeviceActivity, View view) {
        int i3 = ScanDeviceActivity.w;
        scanDeviceActivity.getClass();
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(scanDeviceActivity), null, null, new ScanDeviceActivity$requestBluetoothPermission$1(scanDeviceActivity, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(ScanDeviceActivity scanDeviceActivity, View view) {
        int i3 = ScanDeviceActivity.w;
        scanDeviceActivity.H().r();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ScanDeviceActivity$initObserver$1 scanDeviceActivity$initObserver$1 = new ScanDeviceActivity$initObserver$1(this.this$0, continuation);
        scanDeviceActivity$initObserver$1.L$0 = obj;
        return scanDeviceActivity$initObserver$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C0 c10, Continuation<? super kotlin.m> continuation) {
        return ((ScanDeviceActivity$initObserver$1) create(c10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x024f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0253  */
    /* JADX WARN: Code duplicated, block: B:65:0x0295  */
    /* JADX WARN: Code duplicated, block: B:67:0x0298  */
    /* JADX WARN: Code duplicated, block: B:68:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:74:0x0309  */
    /* JADX WARN: Code duplicated, block: B:75:0x0312  */
    /* JADX WARN: Code duplicated, block: B:99:0x0266 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScanDeviceActivity scanDeviceActivity;
        boolean z10;
        Eb.f fVar;
        Eb.f fVar2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        C0 c10 = (C0) this.L$0;
        boolean z11 = c10.f29106e;
        List list = c10.f29109h;
        boolean z12 = c10.f29108g;
        if (z11) {
            ScanDeviceActivity scanDeviceActivity2 = this.this$0;
            int i3 = ScanDeviceActivity.w;
            ((Flow) ((C0219w) scanDeviceActivity2.B()).f2039e.f1355d).setVisibility(8);
        } else {
            int i10 = 1;
            int i11 = 0;
            if (c10.f29107f) {
                ScanDeviceActivity scanDeviceActivity3 = this.this$0;
                int i12 = ScanDeviceActivity.w;
                ((ConstraintLayout) ((C0219w) scanDeviceActivity3.B()).f2039e.f1354b).setVisibility(0);
                com.ugreen.iot.base.t.d(((C0219w) this.this$0.B()).f2044l, false);
                com.ugreen.iot.base.t.d(((C0219w) this.this$0.B()).k, false);
                ((C0219w) this.this$0.B()).f2040f.setVisibility(8);
                ((C0219w) this.this$0.B()).f2041g.l(0, false, null);
                ((C0219w) this.this$0.B()).f2041g.f25884B = true;
                ((Flow) ((C0219w) this.this$0.B()).f2039e.f1355d).setVisibility(0);
            } else {
                ScanDeviceActivity scanDeviceActivity4 = this.this$0;
                int i13 = ScanDeviceActivity.w;
                ((C0219w) scanDeviceActivity4.B()).f2041g.k();
                ((C0219w) this.this$0.B()).f2041g.f25884B = false;
                ((ConstraintLayout) ((C0219w) this.this$0.B()).f2039e.f1354b).setVisibility(8);
                ((Flow) ((C0219w) this.this$0.B()).f2039e.f1355d).setVisibility(8);
                if (!c10.c) {
                    com.ugreen.iot.base.t.d(((C0219w) this.this$0.B()).k, false);
                    com.ugreen.iot.base.t.d(((C0219w) this.this$0.B()).f2044l, true);
                    ((C0219w) this.this$0.B()).f2037b.setVisibility(8);
                    ((C0219w) this.this$0.B()).f2046n.setVisibility(8);
                    Eb.f fVar3 = this.this$0.f28507n;
                    if (fVar3 != null) {
                        ((AppCompatTextView) fVar3.c).setVisibility(4);
                    }
                    Eb.f fVar4 = this.this$0.f28507n;
                    if (fVar4 != null) {
                        ((AppCompatImageView) fVar4.f1381e).setVisibility(0);
                    }
                    Eb.f fVar5 = this.this$0.f28507n;
                    if (fVar5 != null) {
                        AppCompatImageView appCompatImageView = (AppCompatImageView) fVar5.f1381e;
                        Integer num = new Integer(R.drawable.icon_ble_open_tip);
                        coil.g gVarA = coil.a.a(appCompatImageView.getContext());
                        coil.request.h hVar = new coil.request.h(appCompatImageView.getContext());
                        hVar.c = num;
                        hVar.b(appCompatImageView);
                        ((coil.i) gVarA).b(hVar.a());
                    }
                    Eb.f fVar6 = this.this$0.f28507n;
                    if (fVar6 != null) {
                        ((TextView) fVar6.f1380d).setText(R.string.open_bluetooth_tip);
                    }
                    ((C0219w) this.this$0.B()).f2040f.setVisibility(8);
                } else if (!c10.f29103a || !c10.f29104b) {
                    com.ugreen.iot.base.t.d(((C0219w) this.this$0.B()).k, false);
                    com.ugreen.iot.base.t.d(((C0219w) this.this$0.B()).f2044l, true);
                    ((C0219w) this.this$0.B()).f2037b.setVisibility(8);
                    ((C0219w) this.this$0.B()).f2046n.setVisibility(8);
                    Eb.f fVar7 = this.this$0.f28507n;
                    if (fVar7 != null) {
                        ((AppCompatTextView) fVar7.c).setVisibility(0);
                    }
                    Eb.f fVar8 = this.this$0.f28507n;
                    if (fVar8 != null) {
                        ((AppCompatImageView) fVar8.f1381e).setVisibility(0);
                    }
                    Eb.f fVar9 = this.this$0.f28507n;
                    if (fVar9 != null) {
                        ((AppCompatTextView) fVar9.c).setText(R.string.permission_status_disabled);
                    }
                    ScanDeviceActivity scanDeviceActivity5 = this.this$0;
                    Eb.f fVar10 = scanDeviceActivity5.f28507n;
                    if (fVar10 != null) {
                        ((AppCompatTextView) fVar10.c).setOnClickListener(new A(scanDeviceActivity5, i11));
                    }
                    Eb.f fVar11 = this.this$0.f28507n;
                    if (fVar11 != null) {
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) fVar11.f1381e;
                        Integer num2 = new Integer(R.drawable.icon_ble_disabled);
                        coil.g gVarA2 = coil.a.a(appCompatImageView2.getContext());
                        coil.request.h hVar2 = new coil.request.h(appCompatImageView2.getContext());
                        hVar2.c = num2;
                        hVar2.b(appCompatImageView2);
                        ((coil.i) gVarA2).b(hVar2.a());
                    }
                    Eb.f fVar12 = this.this$0.f28507n;
                    if (fVar12 != null) {
                        ((TextView) fVar12.f1380d).setText(R.string.ble_open_permission);
                    }
                    ((C0219w) this.this$0.B()).f2040f.setVisibility(8);
                } else if (!z12) {
                    if (list != null ? list.isEmpty() : false) {
                        com.ugreen.iot.base.t.d(((C0219w) this.this$0.B()).k, false);
                        com.ugreen.iot.base.t.d(((C0219w) this.this$0.B()).f2044l, true);
                        ((C0219w) this.this$0.B()).f2037b.setVisibility(8);
                        ((C0219w) this.this$0.B()).f2046n.setVisibility(0);
                        Eb.f fVar13 = this.this$0.f28507n;
                        if (fVar13 != null) {
                            ((AppCompatTextView) fVar13.c).setVisibility(0);
                        }
                        Eb.f fVar14 = this.this$0.f28507n;
                        if (fVar14 != null) {
                            ((AppCompatImageView) fVar14.f1381e).setVisibility(0);
                        }
                        Eb.f fVar15 = this.this$0.f28507n;
                        if (fVar15 != null) {
                            AppCompatImageView appCompatImageView3 = (AppCompatImageView) fVar15.f1381e;
                            Integer num3 = new Integer(R.drawable.icon_scan_device_empty);
                            coil.g gVarA3 = coil.a.a(appCompatImageView3.getContext());
                            coil.request.h hVar3 = new coil.request.h(appCompatImageView3.getContext());
                            hVar3.c = num3;
                            hVar3.b(appCompatImageView3);
                            ((coil.i) gVarA3).b(hVar3.a());
                        }
                        Eb.f fVar16 = this.this$0.f28507n;
                        if (fVar16 != null) {
                            ((TextView) fVar16.f1380d).setText(R.string.scan_dev_empty_tip);
                        }
                        Eb.f fVar17 = this.this$0.f28507n;
                        if (fVar17 != null) {
                            ((AppCompatTextView) fVar17.c).setText(R.string.research);
                        }
                        ScanDeviceActivity scanDeviceActivity6 = this.this$0;
                        Eb.f fVar18 = scanDeviceActivity6.f28507n;
                        if (fVar18 != null) {
                            ((AppCompatTextView) fVar18.c).setOnClickListener(new A(scanDeviceActivity6, i10));
                        }
                        ((C0219w) this.this$0.B()).f2040f.setVisibility(8);
                    } else if (z12) {
                        com.ugreen.iot.base.t.d(((C0219w) this.this$0.B()).f2044l, false);
                        scanDeviceActivity = this.this$0;
                        if (scanDeviceActivity.f28508o == null) {
                            this.this$0.f28508o = Eb.b.c(((C0219w) scanDeviceActivity.B()).k.inflate());
                        }
                        if (list == null) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            ((C0219w) this.this$0.B()).f2037b.setVisibility(8);
                            ((C0219w) this.this$0.B()).f2040f.setVisibility(8);
                            com.ugreen.iot.base.t.d(((C0219w) this.this$0.B()).k, true);
                        } else {
                            this.this$0.K();
                            ((C0219w) this.this$0.B()).f2040f.setVisibility(0);
                            ScanDeviceActivity scanDeviceActivity7 = this.this$0;
                            String string = scanDeviceActivity7.getString(R.string.searching_device);
                            kotlin.jvm.internal.h.f(string, "getString(...)");
                            ScanDeviceActivity.J(scanDeviceActivity7, true, string, this.this$0.f28509p.size());
                        }
                        ((C0219w) this.this$0.B()).f2046n.setVisibility(8);
                        fVar = this.this$0.f28507n;
                        if (fVar != null) {
                            ((AppCompatTextView) fVar.c).setVisibility(8);
                        }
                        fVar2 = this.this$0.f28507n;
                        if (fVar2 != null) {
                            ((AppCompatImageView) fVar2.f1381e).setVisibility(8);
                        }
                    } else {
                        com.ugreen.iot.base.t.d(((C0219w) this.this$0.B()).k, false);
                        com.ugreen.iot.base.t.d(((C0219w) this.this$0.B()).f2044l, false);
                        this.this$0.K();
                        ((C0219w) this.this$0.B()).f2046n.setVisibility(0);
                        ((C0219w) this.this$0.B()).f2040f.setVisibility(0);
                        ScanDeviceActivity scanDeviceActivity8 = this.this$0;
                        String string2 = scanDeviceActivity8.getString(R.string.find_devices);
                        kotlin.jvm.internal.h.f(string2, "getString(...)");
                        ScanDeviceActivity.J(scanDeviceActivity8, false, string2, this.this$0.f28509p.size());
                    }
                } else if (z12) {
                    com.ugreen.iot.base.t.d(((C0219w) this.this$0.B()).f2044l, false);
                    scanDeviceActivity = this.this$0;
                    if (scanDeviceActivity.f28508o == null) {
                        try {
                            this.this$0.f28508o = Eb.b.c(((C0219w) scanDeviceActivity.B()).k.inflate());
                        } catch (Exception unused) {
                            ScanDeviceActivity scanDeviceActivity9 = this.this$0;
                            scanDeviceActivity9.f28508o = Eb.b.c(((C0219w) scanDeviceActivity9.B()).f2036a);
                        }
                    }
                    if (list == null && list.isEmpty()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        ((C0219w) this.this$0.B()).f2037b.setVisibility(8);
                        ((C0219w) this.this$0.B()).f2040f.setVisibility(8);
                        com.ugreen.iot.base.t.d(((C0219w) this.this$0.B()).k, true);
                    } else {
                        this.this$0.K();
                        ((C0219w) this.this$0.B()).f2040f.setVisibility(0);
                        ScanDeviceActivity scanDeviceActivity10 = this.this$0;
                        String string3 = scanDeviceActivity10.getString(R.string.searching_device);
                        kotlin.jvm.internal.h.f(string3, "getString(...)");
                        ScanDeviceActivity.J(scanDeviceActivity10, true, string3, this.this$0.f28509p.size());
                    }
                    ((C0219w) this.this$0.B()).f2046n.setVisibility(8);
                    fVar = this.this$0.f28507n;
                    if (fVar != null) {
                        ((AppCompatTextView) fVar.c).setVisibility(8);
                    }
                    fVar2 = this.this$0.f28507n;
                    if (fVar2 != null) {
                        ((AppCompatImageView) fVar2.f1381e).setVisibility(8);
                    }
                } else {
                    com.ugreen.iot.base.t.d(((C0219w) this.this$0.B()).k, false);
                    com.ugreen.iot.base.t.d(((C0219w) this.this$0.B()).f2044l, false);
                    this.this$0.K();
                    ((C0219w) this.this$0.B()).f2046n.setVisibility(0);
                    ((C0219w) this.this$0.B()).f2040f.setVisibility(0);
                    ScanDeviceActivity scanDeviceActivity11 = this.this$0;
                    String string4 = scanDeviceActivity11.getString(R.string.find_devices);
                    kotlin.jvm.internal.h.f(string4, "getString(...)");
                    ScanDeviceActivity.J(scanDeviceActivity11, false, string4, this.this$0.f28509p.size());
                }
            }
        }
        return kotlin.m.f33901a;
    }
}
