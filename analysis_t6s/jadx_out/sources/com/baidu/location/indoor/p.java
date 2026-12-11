package com.baidu.location.indoor;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.location.BDLocation;
import com.baidu.location.indoor.n.i;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
class p implements v.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ n f17186a;

    public p(n nVar) {
        this.f17186a = nVar;
    }

    @Override // com.baidu.location.indoor.v.b
    public synchronized void a(double d10, double d11, double d12, long j, String str) {
        try {
            if (this.f17186a.f17111l) {
                this.f17186a.f17082H = 0.4d;
                this.f17186a.af.a(d10, d11, d12, j);
                double[] dArrA = com.baidu.location.indoor.mapversion.a.a.a(this.f17186a.f17120u, d10, d11, d12, str);
                if (dArrA != null) {
                    double d13 = dArrA[0];
                    if (d13 != -1.0d && d13 == 0.0d) {
                        this.f17186a.f17081G = dArrA[2];
                        this.f17186a.f17080F = dArrA[1];
                        if (this.f17186a.f17085K.size() > 50) {
                            this.f17186a.f17085K.clear();
                        }
                        this.f17186a.f17085K.add(this.f17186a.new i(v.a().b(), d10, d12, d11));
                        n.f(this.f17186a);
                        try {
                            BDLocation bDLocation = new BDLocation();
                            bDLocation.setLocType(161);
                            bDLocation.setLatitude(dArrA[2]);
                            bDLocation.setLongitude(dArrA[1]);
                            bDLocation.setDirection((float) d12);
                            bDLocation.setTime(this.f17186a.f17104b.format(new Date()));
                            bDLocation.setFloor(this.f17186a.f17120u);
                            bDLocation.setBuildingID(this.f17186a.f17121v);
                            bDLocation.setBuildingName(this.f17186a.x);
                            bDLocation.setParkAvailable(this.f17186a.f17075A);
                            bDLocation.setIndoorLocMode(true);
                            if (this.f17186a.f17092R) {
                                bDLocation.setRadius(8.0f);
                            } else {
                                bDLocation.setRadius(15.0f);
                            }
                            bDLocation.setFusionLocInfo(TmpConstant.KEY_IOT_PERFORMANCE_EVENT_RES, dArrA);
                            bDLocation.setRadius((float) dArrA[5]);
                            bDLocation.setDirection((float) dArrA[6]);
                            bDLocation.setSpeed((float) dArrA[8]);
                            bDLocation.setNetworkLocationType("dr");
                            BDLocation bDLocation2 = new BDLocation(bDLocation);
                            bDLocation2.setNetworkLocationType("dr2");
                            if (this.f17186a.f17094T == null || !this.f17186a.f17094T.c()) {
                                this.f17186a.a(bDLocation2, 21);
                            } else {
                                this.f17186a.f17094T.a(bDLocation2);
                            }
                            if (!this.f17186a.af.a(bDLocation, dArrA[5], "dr")) {
                                this.f17186a.d();
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
