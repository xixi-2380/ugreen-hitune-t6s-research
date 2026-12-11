package com.baidu.mapapi.map.track;

import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.map.a.b;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class TraceOverlay {
    List<LatLng> c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f17890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f17891g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f17892h;
    BitmapDescriptor k;
    public b mListener;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f17886a = -265058817;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f17887b = 14;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f17888d = 300;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f17889e = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f17893i = true;
    boolean j = false;

    public void clear() {
        this.mListener.c(this);
    }

    public int getAnimationDuration() {
        return this.f17889e;
    }

    public int getAnimationTime() {
        return this.f17888d;
    }

    public int getAnimationType() {
        return this.f17891g;
    }

    public int getColor() {
        return this.f17886a;
    }

    public BitmapDescriptor getIcon() {
        return this.k;
    }

    public LatLngBounds getLatLngBounds() {
        List<LatLng> list = this.c;
        if (list == null || list.size() == 0) {
            return null;
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        builder.include(this.c);
        return builder.build();
    }

    public List<LatLng> getPoints() {
        return this.c;
    }

    public int getWidth() {
        return this.f17887b;
    }

    public void icon(BitmapDescriptor bitmapDescriptor) {
        this.k = bitmapDescriptor;
    }

    public boolean isAnimate() {
        return this.f17890f;
    }

    public boolean isPointMove() {
        return this.j;
    }

    public boolean isRotateWhenTrack() {
        return this.f17893i;
    }

    public boolean isTrackMove() {
        return this.f17892h;
    }

    public void remove() {
        this.mListener.a(this);
    }

    public void setAnimate(boolean z10) {
        this.f17890f = z10;
    }

    public void setAnimationDuration(int i3) {
        this.f17889e = i3;
    }

    public void setAnimationTime(int i3) {
        if (i3 < 300) {
            throw new IllegalArgumentException("BDMapSDKException: Not less than 300 milliseconds");
        }
        this.f17888d = i3;
    }

    public void setColor(int i3) {
        this.f17886a = i3;
    }

    public void setPointMove(boolean z10) {
        this.j = z10;
    }

    public void setRotateWhenTrack(boolean z10) {
        this.f17893i = z10;
    }

    public void setTraceAnimationType(TraceOptions.TraceAnimateType traceAnimateType) {
        if (traceAnimateType == null) {
            traceAnimateType = TraceOptions.TraceAnimateType.TraceOverlayAnimationEasingCurveLinear;
        }
        this.f17891g = traceAnimateType.ordinal();
    }

    public void setTracePoints(List<LatLng> list) {
        this.c = list;
    }

    public void setTrackMove(boolean z10) {
        this.f17892h = z10;
    }

    public void setWidth(int i3) {
        this.f17887b = i3;
    }

    public void update() {
        this.mListener.b(this);
    }
}
