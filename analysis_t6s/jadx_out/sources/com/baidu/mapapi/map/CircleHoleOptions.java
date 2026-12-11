package com.baidu.mapapi.map;

import android.util.Log;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class CircleHoleOptions extends HoleOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f17398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17399b;

    public CircleHoleOptions() {
        this.mHoleType = "circle";
    }

    public CircleHoleOptions center(LatLng latLng) {
        if (latLng == null) {
            Log.e("baidumapsdk", "CircleHole center can not be null");
            return this;
        }
        this.f17398a = latLng;
        return this;
    }

    public LatLng getHoleCenter() {
        return this.f17398a;
    }

    public int getHoleRadius() {
        return this.f17399b;
    }

    public CircleHoleOptions radius(int i3) {
        if (i3 <= 0) {
            Log.e("baidumapsdk", "CircleHole's radius can not be less than zero");
            return this;
        }
        this.f17399b = i3;
        return this;
    }
}
