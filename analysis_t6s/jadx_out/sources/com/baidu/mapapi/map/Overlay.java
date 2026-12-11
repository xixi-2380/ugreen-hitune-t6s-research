package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Overlay {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    String f17646G = System.currentTimeMillis() + "_" + hashCode();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    int f17647H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    boolean f17648I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    Bundle f17649J;
    protected a listener;
    public com.baidu.mapsdkplatform.comapi.map.i type;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface a {
        LatLngBounds a(Overlay overlay);

        void b(Overlay overlay);

        void c(Overlay overlay);

        boolean d(Overlay overlay);
    }

    public static boolean b(List<HoleOptions> list, Bundle bundle) {
        boolean zC;
        boolean zD;
        if (list == null || list.size() == 0) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (HoleOptions holeOptions : list) {
            if (holeOptions instanceof CircleHoleOptions) {
                arrayList.add((CircleHoleOptions) holeOptions);
            } else if (holeOptions instanceof PolygonHoleOptions) {
                arrayList2.add((PolygonHoleOptions) holeOptions);
            }
        }
        if (arrayList.size() != 0) {
            zC = c(arrayList, bundle);
            bundle.putInt("has_circle_hole", zC ? 1 : 0);
        } else {
            bundle.putInt("has_circle_hole", 0);
            zC = false;
        }
        if (arrayList2.size() != 0) {
            zD = d(arrayList2, bundle);
            bundle.putInt("has_polygon_hole", zD ? 1 : 0);
        } else {
            bundle.putInt("has_polygon_hole", 0);
            zD = false;
        }
        return zC || zD;
    }

    private static boolean c(List<CircleHoleOptions> list, Bundle bundle) {
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        int[] iArr = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            LatLng holeCenter = list.get(i3).getHoleCenter();
            int holeRadius = list.get(i3).getHoleRadius();
            if (holeCenter == null || holeRadius <= 0) {
                return false;
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(holeCenter);
            dArr[i3] = geoPointLl2mc.getLongitudeE6();
            dArr2[i3] = geoPointLl2mc.getLatitudeE6();
            iArr[i3] = holeRadius;
        }
        bundle.putDoubleArray("circle_hole_x_array", dArr);
        bundle.putDoubleArray("circle_hole_y_array", dArr2);
        bundle.putIntArray("circle_hole_radius_array", iArr);
        return true;
    }

    private static boolean d(List<PolygonHoleOptions> list, Bundle bundle) {
        int size = list.size();
        int[] iArr = new int[size];
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < size; i3++) {
            List<LatLng> holePoints = list.get(i3).getHolePoints();
            if (holePoints == null) {
                return false;
            }
            arrayList.addAll(holePoints);
            iArr[i3] = holePoints.size();
        }
        int size2 = arrayList.size();
        if (size2 == 0) {
            return false;
        }
        bundle.putIntArray("polygon_hole_count_array", iArr);
        double[] dArr = new double[size2];
        double[] dArr2 = new double[size2];
        for (int i10 = 0; i10 < size2; i10++) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc((LatLng) arrayList.get(i10));
            dArr[i10] = geoPointLl2mc.getLongitudeE6();
            dArr2[i10] = geoPointLl2mc.getLatitudeE6();
        }
        bundle.putDoubleArray("polygon_hole_x_array", dArr);
        bundle.putDoubleArray("polygon_hole_y_array", dArr2);
        return true;
    }

    public static void e(int i3, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i3 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i3 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i3 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i3 >>> 24) / 255.0f);
        bundle.putBundle("m_side_color", bundle2);
    }

    public Bundle a(Bundle bundle) {
        bundle.putString("id", this.f17646G);
        bundle.putInt("type", this.type.ordinal());
        bundle.putInt("visibility", this.f17648I ? 1 : 0);
        bundle.putInt("z_index", this.f17647H);
        return bundle;
    }

    public Bundle getExtraInfo() {
        return this.f17649J;
    }

    public LatLngBounds getOverlayLatLngBounds() {
        return this.listener.a(this);
    }

    public int getZIndex() {
        return this.f17647H;
    }

    public boolean isRemoved() {
        return this.listener.d(this);
    }

    public boolean isVisible() {
        return this.f17648I;
    }

    public void remove() {
        this.listener.b(this);
    }

    public void setExtraInfo(Bundle bundle) {
        this.f17649J = bundle;
    }

    public void setVisible(boolean z10) {
        this.f17648I = z10;
        this.listener.c(this);
    }

    public void setZIndex(int i3) {
        this.f17647H = i3;
        this.listener.c(this);
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("id", this.f17646G);
        bundle.putInt("type", this.type.ordinal());
        return bundle;
    }

    public static void a(int i3, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i3 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i3 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i3 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i3 >>> 24) / 255.0f);
        bundle.putBundle(ViewProps.COLOR, bundle2);
    }

    public static void a(List<LatLng> list, Bundle bundle) {
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i3 = 0; i3 < size; i3++) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(list.get(i3));
            dArr[i3] = geoPointLl2mc.getLongitudeE6();
            dArr2[i3] = geoPointLl2mc.getLatitudeE6();
        }
        bundle.putDoubleArray("x_array", dArr);
        bundle.putDoubleArray("y_array", dArr2);
    }

    public static void c(int i3, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i3 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i3 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i3 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i3 >>> 24) / 255.0f);
        bundle.putBundle("m_sideFaceColor", bundle2);
    }

    public static void d(int i3, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i3 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i3 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i3 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i3 >>> 24) / 255.0f);
        bundle.putBundle("m_center_color", bundle2);
    }

    public static void b(int i3, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i3 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i3 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i3 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i3 >>> 24) / 255.0f);
        bundle.putBundle("m_topFaceColor", bundle2);
    }
}
