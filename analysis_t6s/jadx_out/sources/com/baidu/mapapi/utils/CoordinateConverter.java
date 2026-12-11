package com.baidu.mapapi.utils;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class CoordinateConverter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f17942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CoordType f17943b;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum CoordType {
        GPS,
        COMMON,
        BD09LL,
        BD09MC
    }

    private static LatLng a(LatLng latLng) {
        return a(latLng, "wgs84");
    }

    private static LatLng b(LatLng latLng) {
        return a(latLng, "gcj02");
    }

    private static LatLng c(LatLng latLng) {
        return a(latLng, "bd09mc");
    }

    private static LatLng d(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        return CoordTrans.baiduToGcj(latLng);
    }

    public LatLng convert() {
        if (this.f17942a == null) {
            return null;
        }
        if (this.f17943b == null) {
            this.f17943b = CoordType.GPS;
        }
        int i3 = a.f17944a[this.f17943b.ordinal()];
        if (i3 == 1) {
            return b(this.f17942a);
        }
        if (i3 == 2) {
            return a(this.f17942a);
        }
        if (i3 == 3) {
            return d(this.f17942a);
        }
        if (i3 != 4) {
            return null;
        }
        return c(this.f17942a);
    }

    public CoordinateConverter coord(LatLng latLng) {
        this.f17942a = latLng;
        return this;
    }

    public CoordinateConverter from(CoordType coordType) {
        this.f17943b = coordType;
        return this;
    }

    private static LatLng a(LatLng latLng, String str) {
        if (latLng == null) {
            return null;
        }
        return CoordUtil.Coordinate_encryptEx((float) latLng.longitude, (float) latLng.latitude, str);
    }
}
