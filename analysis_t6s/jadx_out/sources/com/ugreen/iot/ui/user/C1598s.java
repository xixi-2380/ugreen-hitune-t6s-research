package com.ugreen.iot.ui.user;

import com.ugreen.iot.viewModel.C1628l;

/* JADX INFO: renamed from: com.ugreen.iot.ui.user.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1598s implements com.ugreen.iot.ui.dialog.E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.ui.dialog.F f29042b;
    public final /* synthetic */ com.ugreen.iot.base.f c;

    public /* synthetic */ C1598s(com.ugreen.iot.ui.dialog.F f10, com.ugreen.iot.base.f fVar, int i3) {
        this.f29041a = i3;
        this.f29042b = f10;
        this.c = fVar;
    }

    @Override // com.ugreen.iot.ui.dialog.E
    public final void f() {
        int i3 = this.f29041a;
        com.ugreen.iot.base.f fVar = this.c;
        com.ugreen.iot.ui.dialog.F f10 = this.f29042b;
        switch (i3) {
            case 0:
                f10.dismiss();
                ConnectUsActivity connectUsActivity = (ConnectUsActivity) fVar;
                int i10 = ConnectUsActivity.f28870r;
                ((C1628l) connectUsActivity.f28872o.getValue()).f29244b.d(Boolean.TRUE, "key_is_share_log");
                kotlinx.coroutines.D.A(connectUsActivity.f28874q, null, null, new ConnectUsActivity$startShareLog$1(connectUsActivity, null), 3);
                break;
            default:
                f10.dismiss();
                PersonalCenterActivity personalCenterActivity = (PersonalCenterActivity) fVar;
                personalCenterActivity.startActivity(V.e(personalCenterActivity, true, false, 12));
                break;
        }
    }
}
