package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class GradientLine extends Overlay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<LatLng> f17428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f17429b;
    int[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f17430d = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    GradientLineOptions.LineDirectionCross180 f17431e = GradientLineOptions.LineDirectionCross180.NONE;

    public GradientLine() {
        this.type = com.baidu.mapsdkplatform.comapi.map.i.gradientLine;
    }

    private static void b(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("color_array", iArr);
    }

    @Override // com.baidu.mapapi.map.Overlay
    public Bundle a(Bundle bundle) {
        super.a(bundle);
        List<LatLng> list = this.f17428a;
        if (list == null || list.size() < 2) {
            throw new IllegalStateException("BDMapSDKException: when you add GradientLine, you must at least supply 2 points");
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f17428a.get(0));
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        bundle.putInt("width", this.f17430d);
        int[] iArr = this.f17429b;
        if (iArr == null) {
            throw new IllegalStateException("BDMapSDKException: Indexs array can not be null");
        }
        if (iArr.length == 0) {
            throw new IllegalStateException("BDMapSDKException: Indexs array size can not be Equal to zero");
        }
        a(this.f17428a, this.f17431e, bundle);
        a(this.f17429b, bundle);
        int[] iArr2 = this.c;
        if (iArr2 == null) {
            throw new IllegalStateException("BDMapSDKException: colors array can not be null");
        }
        if (iArr2.length == 0) {
            throw new IllegalStateException("BDMapSDKException: colors array size can not be Equal to zero");
        }
        b(iArr2, bundle);
        return bundle;
    }

    public int[] getColors() {
        return this.c;
    }

    public int[] getIndexs() {
        return this.f17429b;
    }

    public GradientLineOptions.LineDirectionCross180 getLineDirectionCross180() {
        return this.f17431e;
    }

    public List<LatLng> getPoints() {
        return this.f17428a;
    }

    public float getWidth() {
        return this.f17430d;
    }

    public void lineDirectionCross180(GradientLineOptions.LineDirectionCross180 lineDirectionCross180) {
        this.f17431e = lineDirectionCross180;
    }

    public void setColorIndex(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("BDMapSDKException: indexList can not empty");
        }
        this.f17429b = iArr;
        this.listener.c(this);
    }

    public void setColorList(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("BDMapSDKException: colorList can not empty");
        }
        this.c = iArr;
        this.listener.c(this);
    }

    public void setPoints(List<LatLng> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        }
        if (list.size() < 2) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than 2");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
        }
        this.f17428a = list;
        this.listener.c(this);
    }

    public void setWidth(int i3) {
        if (i3 > 0) {
            this.f17430d = i3;
            this.listener.c(this);
        }
    }

    private static void a(List<LatLng> list, GradientLineOptions.LineDirectionCross180 lineDirectionCross180, Bundle bundle) {
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i3 = 0; i3 < size; i3++) {
            LatLng latLng = list.get(i3);
            GradientLineOptions.LineDirectionCross180 lineDirectionCross181 = GradientLineOptions.LineDirectionCross180.FROM_EAST_TO_WEST;
            if (lineDirectionCross180 == lineDirectionCross181 && latLng.longitude < 0.0d) {
                LatLng latLng2 = new LatLng(latLng.latitude, latLng.longitude + 360.0d);
                bundle.putInt("lineDirectionCross180", lineDirectionCross181.ordinal());
                latLng = latLng2;
            } else {
                GradientLineOptions.LineDirectionCross180 lineDirectionCross182 = GradientLineOptions.LineDirectionCross180.FROM_WEST_TO_EAST;
                if (lineDirectionCross180 == lineDirectionCross182 && latLng.longitude > 0.0d) {
                    LatLng latLng3 = new LatLng(latLng.latitude, latLng.longitude - 360.0d);
                    bundle.putInt("lineDirectionCross180", lineDirectionCross182.ordinal());
                    latLng = latLng3;
                } else {
                    bundle.putInt("lineDirectionCross180", GradientLineOptions.LineDirectionCross180.NONE.ordinal());
                }
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
            dArr[i3] = geoPointLl2mc.getLongitudeE6();
            dArr2[i3] = geoPointLl2mc.getLatitudeE6();
        }
        bundle.putDoubleArray("x_array", dArr);
        bundle.putDoubleArray("y_array", dArr2);
    }

    private static void a(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("color_indexs", iArr);
    }
}
