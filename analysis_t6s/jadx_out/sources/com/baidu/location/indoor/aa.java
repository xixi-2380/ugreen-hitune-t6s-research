package com.baidu.location.indoor;

import com.baidu.location.BDLocation;

/* JADX INFO: loaded from: classes.dex */
class aa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y f16924a;

    public aa(y yVar) {
        this.f16924a = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f16924a.j != null && this.f16924a.f17214a != null) {
            BDLocation bDLocation = new BDLocation(this.f16924a.c);
            bDLocation.setLatitude(this.f16924a.j.getLatitude());
            bDLocation.setLongitude(this.f16924a.j.getLongitude());
            this.f16924a.f17214a.a(bDLocation);
        }
        this.f16924a.f17223m.postDelayed(this.f16924a.f17225o, this.f16924a.f17215b);
    }
}
