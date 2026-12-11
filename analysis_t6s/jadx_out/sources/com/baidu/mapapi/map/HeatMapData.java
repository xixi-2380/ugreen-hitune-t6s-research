package com.baidu.mapapi.map;

import android.os.Bundle;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class HeatMapData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double[] f17487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f17488b;
    private double[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f17489d;

    public HeatMapData(Collection<WeightedLatLng> collection, float f10) {
        int size = collection.size();
        this.f17487a = new double[size];
        this.f17488b = new double[size];
        this.c = new double[size];
        int i3 = 0;
        int i10 = 0;
        int i11 = 0;
        for (WeightedLatLng weightedLatLng : collection) {
            this.f17487a[i3] = weightedLatLng.getPoint().x;
            this.f17488b[i10] = weightedLatLng.getPoint().y;
            this.c[i11] = weightedLatLng.getIntensity();
            i11++;
            i10++;
            i3++;
        }
        this.f17489d = f10;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putDoubleArray("x_array", this.f17487a);
        bundle.putDoubleArray("y_array", this.f17488b);
        bundle.putDoubleArray("z_array", this.c);
        bundle.putFloat("max_intentity", this.f17489d);
        return bundle;
    }
}
