package com.baidu.geofence;

import android.text.TextUtils;
import com.baidu.geofence.a.f;
import com.baidu.geofence.model.DPoint;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class b implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f15979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f15980b;
    final /* synthetic */ GeoFenceClient c;

    public b(GeoFenceClient geoFenceClient, String str, String str2) {
        this.c = geoFenceClient;
        this.f15979a = str;
        this.f15980b = str2;
    }

    @Override // com.baidu.geofence.a.f.a
    public void a(int i3, ArrayList<PoiItem> arrayList) {
        GeoFence geoFence;
        if (i3 != 0) {
            if (this.c.c != null) {
                this.c.c.onGeoFenceCreateFinished(null, 13, this.f15979a);
                return;
            }
            return;
        }
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        Iterator<PoiItem> it = arrayList.iterator();
        ArrayList arrayList2 = null;
        while (true) {
            boolean z10 = false;
            if (!it.hasNext()) {
                break;
            }
            PoiItem next = it.next();
            if (this.c.f15924d == null || this.c.f15924d.size() == 0) {
                geoFence = new GeoFence();
                geoFence.setFenceType(22);
                geoFence.setPoiItem(next);
                geoFence.setRadius(200.0f);
                geoFence.setKeyWord(this.f15980b);
                geoFence.setActivatesAction(this.c.f15922a);
                if (!TextUtils.isEmpty(this.c.f15922a) && this.c.f15922a.contains("3")) {
                    geoFence.setStayTime(this.c.f15923b);
                }
                geoFence.setCustomId(this.f15979a);
                geoFence.setFenceId(String.valueOf(GeoFenceClient.e(this.c)));
                this.c.x.put(geoFence.getFenceId(), 2);
                geoFence.setCenter(new DPoint(next.getLatitude(), next.getLongitude()));
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                this.c.a(geoFence);
                arrayList2.add(geoFence);
            } else {
                for (GeoFence geoFence2 : this.c.f15924d) {
                    if (geoFence2.getType() == 22 && next.getLatitude() == geoFence2.getPoiItem().getLatitude() && next.getLongitude() == geoFence2.getPoiItem().getLongitude()) {
                        if (this.c.c != null) {
                            this.c.c.onGeoFenceCreateFinished(null, 14, this.f15979a);
                        }
                        z10 = true;
                    }
                }
                if (!z10) {
                    geoFence = new GeoFence();
                    geoFence.setFenceType(22);
                    geoFence.setPoiItem(next);
                    geoFence.setRadius(200.0f);
                    geoFence.setKeyWord(this.f15980b);
                    geoFence.setActivatesAction(this.c.f15922a);
                    if (!TextUtils.isEmpty(this.c.f15922a) && this.c.f15922a.contains("3")) {
                        geoFence.setStayTime(this.c.f15923b);
                    }
                    geoFence.setCustomId(this.f15979a);
                    geoFence.setFenceId(String.valueOf(GeoFenceClient.e(this.c)));
                    this.c.x.put(geoFence.getFenceId(), 2);
                    geoFence.setCenter(new DPoint(next.getLatitude(), next.getLongitude()));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    this.c.a(geoFence);
                    arrayList2.add(geoFence);
                }
            }
        }
        if (arrayList2 == null) {
            if (this.c.c != null) {
                this.c.c.onGeoFenceCreateFinished(null, 13, this.f15979a);
            }
        } else {
            if (arrayList2.isEmpty() || this.c.f15924d == null) {
                return;
            }
            this.c.f15924d.addAll(arrayList2);
            if (this.c.c != null) {
                this.c.c.onGeoFenceCreateFinished(arrayList2, 7, this.f15979a);
            }
            this.c.f15932n = false;
            this.c.a();
        }
    }
}
