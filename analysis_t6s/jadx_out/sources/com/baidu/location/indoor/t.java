package com.baidu.location.indoor;

import android.location.Location;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Location> f17192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17193b;
    private Location c = null;

    public t(String str, Location[] locationArr) {
        if (locationArr == null || locationArr.length <= 0) {
            return;
        }
        a(locationArr);
        this.f17193b = str;
    }

    public String a() {
        return this.f17193b;
    }

    private void a(Location[] locationArr) {
        if (locationArr == null || locationArr.length <= 0) {
            return;
        }
        if (this.f17192a == null) {
            this.f17192a = new ArrayList();
        }
        double latitude = 0.0d;
        double longitude = 0.0d;
        for (int i3 = 0; i3 < locationArr.length; i3++) {
            latitude += locationArr[i3].getLatitude();
            longitude += locationArr[i3].getLongitude();
            this.f17192a.add(locationArr[i3]);
        }
        if (this.c == null) {
            Location location = new Location("gps");
            this.c = location;
            location.setLatitude(latitude / ((double) locationArr.length));
            this.c.setLongitude(longitude / ((double) locationArr.length));
        }
    }
}
