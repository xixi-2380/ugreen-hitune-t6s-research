package com.baidu.geofence;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class d implements com.baidu.geofence.a.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f15983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f15984b;
    final /* synthetic */ GeoFenceClient c;

    public d(GeoFenceClient geoFenceClient, String str, String str2) {
        this.c = geoFenceClient;
        this.f15983a = str;
        this.f15984b = str2;
    }

    @Override // com.baidu.geofence.a.b.a
    public void a(int i3) {
        if (i3 != 0) {
            if (this.c.c != null) {
                this.c.c.onGeoFenceCreateFinished(null, 13, this.f15983a);
                return;
            }
            return;
        }
        GeoFence geoFence = new GeoFence();
        geoFence.setFenceType(23);
        geoFence.setRegion(this.f15984b);
        geoFence.setKeyWord(this.f15984b);
        geoFence.setCustomId(this.f15983a);
        geoFence.setActivatesAction(this.c.f15922a);
        if (!TextUtils.isEmpty(this.c.f15922a) && this.c.f15922a.contains("3")) {
            geoFence.setStayTime(this.c.f15923b);
        }
        geoFence.setFenceId(String.valueOf(GeoFenceClient.e(this.c)));
        this.c.a(geoFence);
        this.c.f15924d.add(geoFence);
        this.c.x.put(geoFence.getFenceId(), 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(geoFence);
        if (this.c.c != null) {
            this.c.c.onGeoFenceCreateFinished(arrayList, 7, this.f15983a);
        }
        if (!TextUtils.equals(this.c.f15930l.getAddrType(), "all") && this.c.f15925e != null) {
            this.c.f15930l.setIsNeedAddress(true);
            this.c.f15925e.setLocOption(this.c.f15930l);
        }
        this.c.f15932n = false;
        this.c.a();
    }
}
