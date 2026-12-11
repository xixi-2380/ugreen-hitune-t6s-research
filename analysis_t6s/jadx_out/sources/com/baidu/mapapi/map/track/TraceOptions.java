package com.baidu.mapapi.map.track;

import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.model.LatLng;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class TraceOptions {
    private List<LatLng> c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17881f;
    private BitmapDescriptor k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17877a = -15794282;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17878b = 14;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17879d = 300;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f17880e = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17882g = TraceAnimateType.TraceOverlayAnimationEasingCurveLinear.ordinal();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f17883h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f17884i = true;
    private boolean j = false;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum TraceAnimateType {
        TraceOverlayAnimationEasingCurveLinear,
        TraceOverlayAnimationEasingCurveEaseIn,
        TraceOverlayAnimationEasingCurveEaseOut,
        TraceOverlayAnimationEasingCurveEaseInOut
    }

    public TraceOptions animate(boolean z10) {
        this.f17880e = z10;
        return this;
    }

    public TraceOptions animationDuration(int i3) {
        this.f17881f = i3;
        return this;
    }

    public TraceOptions animationTime(int i3) {
        if (i3 < 300) {
            throw new IllegalArgumentException("BDMapSDKException: Not less than 300 milliseconds");
        }
        this.f17879d = i3;
        return this;
    }

    public TraceOptions animationType(TraceAnimateType traceAnimateType) {
        if (traceAnimateType == null) {
            traceAnimateType = TraceAnimateType.TraceOverlayAnimationEasingCurveLinear;
        }
        this.f17882g = traceAnimateType.ordinal();
        return this;
    }

    public TraceOptions color(int i3) {
        this.f17877a = i3;
        return this;
    }

    public TraceAnimateType getAnimateType() {
        int i3 = this.f17882g;
        if (i3 == 1) {
            return TraceAnimateType.TraceOverlayAnimationEasingCurveEaseIn;
        }
        if (i3 != 2) {
            return i3 != 3 ? TraceAnimateType.TraceOverlayAnimationEasingCurveLinear : TraceAnimateType.TraceOverlayAnimationEasingCurveEaseInOut;
        }
        return TraceAnimateType.TraceOverlayAnimationEasingCurveEaseOut;
    }

    public int getAnimationDuration() {
        return this.f17881f;
    }

    public int getAnimationTime() {
        return this.f17879d;
    }

    public int getColor() {
        return this.f17877a;
    }

    public BitmapDescriptor getIcon() {
        return this.k;
    }

    public TraceOverlay getOverlay() {
        TraceOverlay traceOverlay = new TraceOverlay();
        traceOverlay.f17886a = this.f17877a;
        traceOverlay.f17887b = this.f17878b;
        traceOverlay.c = this.c;
        traceOverlay.f17888d = this.f17879d;
        traceOverlay.f17890f = this.f17880e;
        traceOverlay.f17889e = this.f17881f;
        traceOverlay.f17891g = this.f17882g;
        traceOverlay.f17892h = this.f17883h;
        traceOverlay.f17893i = this.f17884i;
        traceOverlay.j = this.j;
        traceOverlay.k = this.k;
        return traceOverlay;
    }

    public List<LatLng> getPoints() {
        return this.c;
    }

    public int getWidth() {
        return this.f17878b;
    }

    public TraceOptions icon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: trace's icon can not be null");
        }
        this.k = bitmapDescriptor;
        return this;
    }

    public boolean isAnimation() {
        return this.f17880e;
    }

    public boolean isPointMove() {
        return this.j;
    }

    public boolean isRotateWhenTrack() {
        return this.f17884i;
    }

    public boolean isTrackMove() {
        return this.f17883h;
    }

    public TraceOptions points(List<LatLng> list) {
        if (list == null) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
        }
        if (list.size() < 2) {
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than 2");
        }
        if (list.contains(null)) {
            throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
        }
        this.c = list;
        return this;
    }

    public TraceOptions setPointMove(boolean z10) {
        this.j = z10;
        return this;
    }

    public TraceOptions setRotateWhenTrack(boolean z10) {
        this.f17884i = z10;
        return this;
    }

    public TraceOptions setTrackMove(boolean z10) {
        this.f17883h = z10;
        return this;
    }

    public TraceOptions width(int i3) {
        this.f17878b = i3;
        return this;
    }
}
