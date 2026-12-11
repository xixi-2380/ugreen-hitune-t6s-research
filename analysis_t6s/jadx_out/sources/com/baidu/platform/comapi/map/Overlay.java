package com.baidu.platform.comapi.map;

import android.os.Bundle;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.facebook.react.uimanager.ViewProps;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Overlay {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public String f18753id = System.currentTimeMillis() + "_" + hashCode();
    public long mLayerID;
    public int mType;

    public static void putColorInfoIntoBundle(int i3, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i3 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i3 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i3 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i3 >>> 24) / 255.0f);
        bundle.putBundle(ViewProps.COLOR, bundle2);
    }

    public static void putPointsInfoIntoBundle(List<GeoPoint> list, Bundle bundle) {
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i3 = 0; i3 < size; i3++) {
            GeoPoint geoPointA = z.a(list.get(i3));
            dArr[i3] = geoPointA.getLongitude();
            dArr2[i3] = geoPointA.getLatitude();
        }
        bundle.putDoubleArray("x_array", dArr);
        bundle.putDoubleArray("y_array", dArr2);
    }
}
