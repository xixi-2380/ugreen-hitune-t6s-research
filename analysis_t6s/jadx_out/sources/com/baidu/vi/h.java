package com.baidu.vi;

import android.location.LocationManager;
import android.os.Handler;
import android.os.Message;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
final class h extends Handler {
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        VGps vGps = (VGps) message.obj;
        if (vGps == null) {
            return;
        }
        int i3 = message.what;
        if (i3 == 1) {
            if (vGps.f19187f < VGps.f19182e) {
                vGps.updateGps(0.0d, 0.0d, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0);
            }
        } else {
            if (i3 == 2) {
                if (VIContext.getContext() != null) {
                    vGps.c = (LocationManager) VIContext.getContext().getSystemService("location");
                    vGps.c.addGpsStatusListener(vGps.f19184a);
                    return;
                }
                return;
            }
            if (i3 == 3 && vGps.c != null) {
                vGps.c.removeGpsStatusListener(vGps.f19184a);
                vGps.c.removeUpdates(vGps.f19185b);
            }
        }
    }
}
