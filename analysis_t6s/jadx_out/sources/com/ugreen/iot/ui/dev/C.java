package com.ugreen.iot.ui.dev;

import F9.C0220x;
import android.content.Intent;
import android.view.View;
import androidx.p011lifecycle.C0963v;
import androidx.recyclerview.widget.AbstractC1004s0;
import com.ugreen.iot.viewModel.C0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ScanDeviceOldActivity f28471b;

    public /* synthetic */ C(ScanDeviceOldActivity scanDeviceOldActivity, int i3) {
        this.f28470a = i3;
        this.f28471b = scanDeviceOldActivity;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, java.util.Map] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AbstractC1004s0 layoutManager;
        View viewFindSnapView;
        p008a9.c cVar;
        int i3 = this.f28470a;
        ScanDeviceOldActivity scanDeviceOldActivity = this.f28471b;
        switch (i3) {
            case 0:
                int i10 = ScanDeviceOldActivity.w;
                if (((C0220x) scanDeviceOldActivity.B()).j.getScrollState() != 0 || (layoutManager = ((C0220x) scanDeviceOldActivity.B()).j.getLayoutManager()) == null || (viewFindSnapView = ((H9.f) scanDeviceOldActivity.f28521s.getValue()).findSnapView(layoutManager)) == null) {
                    return;
                }
                int position = layoutManager.getPosition(viewFindSnapView);
                List list = ((C0) scanDeviceOldActivity.H().l()).f29109h;
                if (list == null || (cVar = (p008a9.c) kotlin.collections.s.F0(position, list)) == null) {
                    return;
                }
                ?? r3 = com.ugreen.common.a.f27543d;
                p022b9.g gVarF = cVar.f();
                if (r3.containsKey(gVarF != null ? gVarF.getName() : null)) {
                    scanDeviceOldActivity.H().t(cVar, new E(scanDeviceOldActivity, 0));
                    return;
                }
                C0963v c0963vH = androidx.p011lifecycle.A.h(scanDeviceOldActivity);
                Zc.e eVar = kotlinx.coroutines.L.f35054a;
                kotlinx.coroutines.D.A(c0963vH, kotlinx.coroutines.internal.m.f35302a, null, new ScanDeviceOldActivity$showAppUpgradeDialog$1(scanDeviceOldActivity, null), 2);
                return;
            case 1:
                int i11 = ScanDeviceOldActivity.w;
                scanDeviceOldActivity.startActivity(new Intent(scanDeviceOldActivity, (Class<?>) ConnectHelpActivity.class));
                return;
            case 2:
                com.ugreen.iot.ui.permission.f fVar = scanDeviceOldActivity.f28519q;
                if (fVar != null) {
                    fVar.g();
                    return;
                } else {
                    kotlin.jvm.internal.h.n("blePermissionController");
                    throw null;
                }
            case 3:
                com.ugreen.iot.ui.permission.f fVar2 = scanDeviceOldActivity.f28519q;
                if (fVar2 != null) {
                    fVar2.g();
                    return;
                } else {
                    kotlin.jvm.internal.h.n("blePermissionController");
                    throw null;
                }
            case 4:
                com.ugreen.iot.ui.permission.f fVar3 = scanDeviceOldActivity.f28519q;
                if (fVar3 != null) {
                    fVar3.g();
                    return;
                } else {
                    kotlin.jvm.internal.h.n("blePermissionController");
                    throw null;
                }
            case 5:
                int i12 = ScanDeviceOldActivity.w;
                scanDeviceOldActivity.H().r();
                return;
            default:
                int i13 = ScanDeviceOldActivity.w;
                scanDeviceOldActivity.H().q();
                return;
        }
    }
}
