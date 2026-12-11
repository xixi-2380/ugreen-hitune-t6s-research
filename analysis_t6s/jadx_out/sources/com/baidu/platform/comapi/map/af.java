package com.baidu.platform.comapi.map;

import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class af extends j {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<GeoPoint> f18781n;

    public af(ao aoVar) {
        super(aoVar);
        this.f18781n = new ArrayList();
        this.f18981l = 0;
        this.f18982m = 2;
    }

    private boolean b() {
        synchronized (this.f18781n) {
            try {
                if (this.f18781n.size() < 2) {
                    return false;
                }
                int size = this.f18781n.size();
                this.f18978g = new double[this.f18781n.size() * 3];
                this.f18977f = new double[(this.f18781n.size() * 2) + 5];
                if (c()) {
                    this.f18977f[0] = this.f18979h.getLongitude();
                    this.f18977f[1] = this.f18979h.getLatitude();
                    this.f18977f[2] = this.f18980i.getLongitude();
                    this.f18977f[3] = this.f18980i.getLatitude();
                }
                this.f18977f[4] = 2.0d;
                for (int i3 = 0; i3 < size; i3++) {
                    if (i3 == 0) {
                        this.f18977f[5] = this.f18781n.get(0).getLongitude();
                        this.f18977f[6] = this.f18781n.get(0).getLatitude();
                    } else {
                        int i10 = i3 * 2;
                        int i11 = i3 - 1;
                        this.f18977f[i10 + 5] = this.f18781n.get(i3).getLongitude() - this.f18781n.get(i11).getLongitude();
                        this.f18977f[i10 + 6] = this.f18781n.get(i3).getLatitude() - this.f18781n.get(i11).getLatitude();
                    }
                    int i12 = i3 * 3;
                    this.f18978g[i12] = this.f18781n.get(i3).getLongitude();
                    this.f18978g[i12 + 1] = this.f18781n.get(i3).getLatitude();
                    this.f18978g[i12 + 2] = 0.0d;
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean c() {
        synchronized (this.f18781n) {
            try {
                if (this.f18781n.size() < 2) {
                    return false;
                }
                this.f18979h.setLatitude(this.f18781n.get(0).getLatitude());
                this.f18979h.setLongitude(this.f18781n.get(0).getLongitude());
                this.f18980i.setLatitude(this.f18781n.get(0).getLatitude());
                this.f18980i.setLongitude(this.f18781n.get(0).getLongitude());
                for (GeoPoint geoPoint : this.f18781n) {
                    if (this.f18979h.getLatitude() >= geoPoint.getLatitude()) {
                        this.f18979h.setLatitude(geoPoint.getLatitude());
                    }
                    if (this.f18979h.getLongitude() >= geoPoint.getLongitude()) {
                        this.f18979h.setLongitude(geoPoint.getLongitude());
                    }
                    if (this.f18980i.getLatitude() <= geoPoint.getLatitude()) {
                        this.f18980i.setLatitude(geoPoint.getLatitude());
                    }
                    if (this.f18980i.getLongitude() <= geoPoint.getLongitude()) {
                        this.f18980i.setLongitude(geoPoint.getLongitude());
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(List<GeoPoint> list) {
        if (list == null) {
            throw new IllegalArgumentException("points list can not be null!");
        }
        if (list.size() < 2) {
            throw new IllegalArgumentException("points count can not be less than two!");
        }
        synchronized (this.f18781n) {
            this.f18781n.clear();
            this.f18781n.addAll(list);
            this.j = true;
        }
    }

    public void a(ao aoVar) {
        this.f18973a = aoVar;
    }

    @Override // com.baidu.platform.comapi.map.j
    public String a() {
        String strA;
        synchronized (this.f18781n) {
            try {
                if (this.j) {
                    this.j = !b();
                }
                strA = a(this.f18981l);
            } catch (Throwable th) {
                throw th;
            }
        }
        return strA;
    }
}
