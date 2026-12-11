package com.baidu.location.indoor;

import com.baidu.location.BDLocation;

/* JADX INFO: loaded from: classes.dex */
class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y f17228a;

    public z(y yVar) {
        this.f17228a = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        y yVar = this.f17228a;
        y.b bVarA = yVar.a(yVar.f17217e);
        if (bVarA != null && this.f17228a.f17214a != null) {
            y yVar2 = this.f17228a;
            yVar2.f17217e = yVar2.f17217e.b(bVarA);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!bVarA.b(2.0E-6d) && jCurrentTimeMillis - this.f17228a.k > this.f17228a.f17215b) {
                BDLocation bDLocation = new BDLocation(this.f17228a.c);
                bDLocation.setLatitude(this.f17228a.f17217e.f17226a);
                bDLocation.setLongitude(this.f17228a.f17217e.f17227b);
                this.f17228a.f17214a.a(bDLocation);
                this.f17228a.k = jCurrentTimeMillis;
            }
        }
        this.f17228a.f17223m.postDelayed(this.f17228a.f17225o, 450L);
    }
}
