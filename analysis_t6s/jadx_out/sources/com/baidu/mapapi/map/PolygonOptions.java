package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class PolygonOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f17660a;
    Bundle c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Stroke f17662d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<LatLng> f17664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<HoleOptions> f17665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HoleOptions f17666h;
    private String j;
    private EncodePointType k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17663e = -16777216;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f17667i = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f17668l = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f17661b = true;

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay a() {
        Polygon polygon = new Polygon();
        polygon.f17648I = this.f17661b;
        polygon.f17647H = this.f17660a;
        polygon.f17649J = this.c;
        List<LatLng> list = this.f17664f;
        if (list == null || list.size() < 2) {
            String str = this.j;
            if (str == null || str.length() <= 0) {
                throw new IllegalStateException("BDMapSDKException: when you add polyline, you must at least supply 2 points");
            }
            polygon.f17656g = this.j;
            polygon.f17657h = this.k;
        }
        polygon.c = this.f17664f;
        polygon.f17652b = this.f17663e;
        polygon.f17651a = this.f17662d;
        polygon.f17653d = this.f17665g;
        polygon.f17654e = this.f17666h;
        polygon.f17655f = this.f17667i;
        polygon.f17658i = this.f17668l;
        return polygon;
    }

    public PolygonOptions addHoleOption(HoleOptions holeOptions) {
        this.f17666h = holeOptions;
        return this;
    }

    public PolygonOptions addHoleOptions(List<HoleOptions> list) {
        this.f17665g = list;
        return this;
    }

    public PolygonOptions dottedStroke(boolean z10) {
        this.f17667i = z10;
        return this;
    }

    public PolygonOptions dottedStrokeType(PolylineDottedLineType polylineDottedLineType) {
        this.f17668l = polylineDottedLineType.ordinal();
        return this;
    }

    public PolygonOptions extraInfo(Bundle bundle) {
        this.c = bundle;
        return this;
    }

    public PolygonOptions fillColor(int i3) {
        this.f17663e = i3;
        return this;
    }

    public Bundle getExtraInfo() {
        return this.c;
    }

    public int getFillColor() {
        return this.f17663e;
    }

    public List<LatLng> getPoints() {
        return this.f17664f;
    }

    public Stroke getStroke() {
        return this.f17662d;
    }

    public int getZIndex() {
        return this.f17660a;
    }

    public boolean isVisible() {
        return this.f17661b;
    }

    public PolygonOptions points(String str, EncodePointType encodePointType) {
        this.j = str;
        this.k = encodePointType;
        return this;
    }

    public PolygonOptions stroke(Stroke stroke) {
        this.f17662d = stroke;
        return this;
    }

    public PolygonOptions visible(boolean z10) {
        this.f17661b = z10;
        return this;
    }

    public PolygonOptions zIndex(int i3) {
        this.f17660a = i3;
        return this;
    }

    public PolygonOptions points(List<LatLng> list) {
        if (list != null) {
            if (list.size() > 2) {
                if (!list.contains(null)) {
                    int i3 = 0;
                    while (i3 < list.size()) {
                        int i10 = i3 + 1;
                        for (int i11 = i10; i11 < list.size(); i11++) {
                            if (list.get(i3) == list.get(i11)) {
                                throw new IllegalArgumentException("BDMapSDKException: points list can not has same points");
                            }
                        }
                        i3 = i10;
                    }
                    this.f17664f = list;
                    return this;
                }
                throw new IllegalArgumentException("BDMapSDKException: points list can not contains null");
            }
            throw new IllegalArgumentException("BDMapSDKException: points count can not less than three");
        }
        throw new IllegalArgumentException("BDMapSDKException: points list can not be null");
    }
}
