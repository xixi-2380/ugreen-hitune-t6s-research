package com.baidu.location.indoor;

import com.baidu.location.BDLocation;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: loaded from: classes.dex */
class o implements y.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ n f17185a;

    public o(n nVar) {
        this.f17185a = nVar;
    }

    @Override // com.baidu.location.indoor.y.a
    public void a(BDLocation bDLocation) {
        String strG;
        if (this.f17185a.f()) {
            if (this.f17185a.af != null && System.currentTimeMillis() - this.f17185a.af.c > 20000 && System.currentTimeMillis() - this.f17185a.af.f17147e < OkHttpUtils.DEFAULT_MILLISECONDS) {
                bDLocation.setLocType(61);
                bDLocation.setFloor(null);
                bDLocation.setBuildingID(null);
                bDLocation.setBuildingName(null);
            }
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            if (com.baidu.location.d.g.a().k() && (strG = com.baidu.location.d.g.a().g()) != null) {
                BDLocation bDLocation3 = new BDLocation(strG);
                if (bDLocation3.getSatelliteNumber() > 0 && bDLocation3.getSpeed() > CropImageView.DEFAULT_ASPECT_RATIO) {
                    bDLocation2.setLocType(61);
                    bDLocation2.setSatelliteNumber(bDLocation3.getSatelliteNumber());
                    bDLocation2.setSpeed(bDLocation3.getSpeed());
                    bDLocation2.setAltitude(bDLocation3.getAltitude());
                    bDLocation2.setDirection(bDLocation3.getDirection());
                }
            }
            this.f17185a.a(bDLocation2, 29);
            this.f17185a.ag.a(bDLocation);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f17185a.af == null || jCurrentTimeMillis - this.f17185a.af.c <= 30000 || jCurrentTimeMillis - this.f17185a.af.f17147e <= 30000) {
            return;
        }
        this.f17185a.d();
    }
}
