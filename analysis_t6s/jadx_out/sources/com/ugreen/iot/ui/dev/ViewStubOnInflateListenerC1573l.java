package com.ugreen.iot.ui.dev;

import F9.p0;
import android.os.Build;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UButton;

/* JADX INFO: renamed from: com.ugreen.iot.ui.dev.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ViewStubOnInflateListenerC1573l implements ViewStub.OnInflateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.base.k f28548b;

    public /* synthetic */ ViewStubOnInflateListenerC1573l(com.ugreen.iot.base.k kVar, int i3) {
        this.f28547a = i3;
        this.f28548b = kVar;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        int i3 = this.f28547a;
        com.ugreen.iot.base.k kVar = this.f28548b;
        switch (i3) {
            case 0:
                ManualScanDeviceOldActivity manualScanDeviceOldActivity = (ManualScanDeviceOldActivity) kVar;
                int i10 = ManualScanDeviceOldActivity.f28493A;
                p0 p0VarB = p0.b(view);
                TextView textView = p0VarB.f2000e;
                ImageFilterView imageFilterView = p0VarB.f1999d;
                if (Build.VERSION.SDK_INT >= 31) {
                    imageFilterView.setImageResource(R.mipmap.img_ble_permission);
                    textView.setText(manualScanDeviceOldActivity.getString(R.string.ble_open_permission));
                } else {
                    imageFilterView.setImageResource(R.mipmap.img_location_permission);
                    textView.setText(R.string.scan_location_permission_tip);
                }
                p0VarB.c.setOnClickListener(new ViewOnClickListenerC1572k(manualScanDeviceOldActivity, 4));
                return;
            case 1:
                ManualScanDeviceOldActivity manualScanDeviceOldActivity2 = (ManualScanDeviceOldActivity) kVar;
                int i11 = ManualScanDeviceOldActivity.f28493A;
                p0 p0VarA = p0.a(view);
                p0VarA.f1998b.setOnClickListener(new ViewOnClickListenerC1572k(manualScanDeviceOldActivity2, 5));
                p0VarA.c.setOnClickListener(new ViewOnClickListenerC1572k(manualScanDeviceOldActivity2, 6));
                manualScanDeviceOldActivity2.f28500t = p0VarA;
                return;
            case 2:
                ManualScanDeviceOldActivity manualScanDeviceOldActivity3 = (ManualScanDeviceOldActivity) kVar;
                int i12 = ManualScanDeviceOldActivity.f28493A;
                if (view == null) {
                    throw new NullPointerException("rootView");
                }
                ((UButton) view).setOnClickListener(new ViewOnClickListenerC1572k(manualScanDeviceOldActivity3, 3));
                return;
            default:
                ScanDeviceActivity scanDeviceActivity = (ScanDeviceActivity) kVar;
                int i13 = ScanDeviceActivity.w;
                int i14 = R.id.btnTip;
                AppCompatTextView appCompatTextView = (AppCompatTextView) p095h3.d.t(R.id.btnTip, view);
                if (appCompatTextView != null) {
                    i14 = R.id.ivTip;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) p095h3.d.t(R.id.ivTip, view);
                    if (appCompatImageView != null) {
                        i14 = R.id.tvTip;
                        TextView textView2 = (TextView) p095h3.d.t(R.id.tvTip, view);
                        if (textView2 != null) {
                            i14 = R.id.viewStatusImg;
                            View viewT = p095h3.d.t(R.id.viewStatusImg, view);
                            if (viewT != null) {
                                scanDeviceActivity.f28507n = new Eb.f((ConstraintLayout) view, (TextView) appCompatTextView, (View) appCompatImageView, textView2, viewT, 8);
                                return;
                            }
                        }
                    }
                }
                throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
        }
    }
}
