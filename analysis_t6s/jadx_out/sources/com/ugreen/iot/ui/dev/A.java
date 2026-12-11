package com.ugreen.iot.ui.dev;

import F9.C0219w;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.ugreen.iot.viewModel.y0;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class A implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ScanDeviceActivity f28467b;

    public /* synthetic */ A(ScanDeviceActivity scanDeviceActivity, int i3) {
        this.f28466a = i3;
        this.f28467b = scanDeviceActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i3 = this.f28466a;
        ScanDeviceActivity scanDeviceActivity = this.f28467b;
        switch (i3) {
            case 0:
                ScanDeviceActivity$initObserver$1.invokeSuspend$lambda$0(scanDeviceActivity, view);
                break;
            case 1:
                ScanDeviceActivity$initObserver$1.invokeSuspend$lambda$1(scanDeviceActivity, view);
                break;
            case 2:
                int i10 = ScanDeviceActivity.w;
                I2.b bVar = scanDeviceActivity.f28511r;
                y0 y0Var = (y0) bVar.getValue();
                Boolean bool = (Boolean) ((y0) bVar.getValue()).f29290b.b("key_is_expand");
                y0Var.f29290b.d(Boolean.valueOf(!(bool != null ? bool.booleanValue() : false)), "key_is_expand");
                scanDeviceActivity.K();
                ViewPropertyAnimator viewPropertyAnimatorAnimate = ((C0219w) scanDeviceActivity.B()).c.animate();
                Boolean bool2 = (Boolean) ((y0) bVar.getValue()).f29290b.b("key_is_expand");
                viewPropertyAnimatorAnimate.rotation(bool2 != null ? bool2.booleanValue() : false ? 180.0f : CropImageView.DEFAULT_ASPECT_RATIO).setDuration(300L).start();
                break;
            case 3:
                int i11 = ScanDeviceActivity.w;
                scanDeviceActivity.H().r();
                break;
            default:
                int i12 = ScanDeviceActivity.w;
                ((C0219w) scanDeviceActivity.B()).f2041g.h();
                break;
        }
    }
}
