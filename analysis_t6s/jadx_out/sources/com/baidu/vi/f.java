package com.baidu.vi;

import android.location.GpsSatellite;
import android.location.GpsStatus;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class f implements GpsStatus.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ VGps f19192a;

    public f(VGps vGps) {
        this.f19192a = vGps;
    }

    @Override // android.location.GpsStatus.Listener
    public void onGpsStatusChanged(int i3) {
        if (i3 == 2) {
            this.f19192a.updateGps(0.0d, 0.0d, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0);
            return;
        }
        if (i3 != 4) {
            return;
        }
        if (this.f19192a.c != null) {
            if (this.f19192a.f19186d == null) {
                VGps vGps = this.f19192a;
                vGps.f19186d = vGps.c.getGpsStatus(null);
            } else {
                this.f19192a.c.getGpsStatus(this.f19192a.f19186d);
            }
        }
        Iterator<GpsSatellite> it = this.f19192a.f19186d.getSatellites().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (it.next().usedInFix()) {
                i10++;
            }
        }
        if (i10 < VGps.f19182e && this.f19192a.f19187f >= VGps.f19182e) {
            this.f19192a.b();
        }
        this.f19192a.f19187f = i10;
    }
}
