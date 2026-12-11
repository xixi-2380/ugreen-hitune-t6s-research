package com.baidu.mapapi.map;

import android.graphics.Point;
import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class MarkerOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f17605a;
    Bundle c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LatLng f17607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BitmapDescriptor f17608e;
    private float j;
    private String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f17613l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f17614m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ArrayList<BitmapDescriptor> f17616o;
    private Point w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private InfoWindow f17624y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f17609f = 0.5f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f17610g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f17611h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f17612i = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f17615n = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f17617p = 20;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f17618q = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f17619r = 1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f17620s = 1.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f17621t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f17622u = MarkerAnimateType.none.ordinal();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f17623v = false;
    private boolean x = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f17625z = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f17601A = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f17602B = 4;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f17603C = 22;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f17604D = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f17606b = true;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum MarkerAnimateType {
        none,
        drop,
        grow,
        jump
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay a() {
        Marker marker = new Marker();
        marker.f17648I = this.f17606b;
        marker.f17647H = this.f17605a;
        marker.f17649J = this.c;
        LatLng latLng = this.f17607d;
        if (latLng == null) {
            throw new IllegalStateException("BDMapSDKException: when you add marker, you must set the position");
        }
        marker.f17580a = latLng;
        BitmapDescriptor bitmapDescriptor = this.f17608e;
        if (bitmapDescriptor == null && this.f17616o == null) {
            throw new IllegalStateException("BDMapSDKException: when you add marker, you must set the icon or icons");
        }
        marker.f17581b = bitmapDescriptor;
        marker.c = this.f17609f;
        marker.f17582d = this.f17610g;
        marker.f17583e = this.f17611h;
        marker.f17584f = this.f17612i;
        marker.f17585g = this.j;
        marker.f17586h = this.k;
        marker.f17587i = this.f17613l;
        marker.j = this.f17614m;
        marker.k = this.f17615n;
        marker.f17596t = this.f17616o;
        marker.f17597u = this.f17617p;
        marker.f17589m = this.f17620s;
        marker.f17595s = this.f17621t;
        marker.w = this.f17618q;
        marker.x = this.f17619r;
        marker.f17590n = this.f17622u;
        marker.f17591o = this.f17623v;
        marker.f17574A = this.f17624y;
        marker.f17592p = this.x;
        marker.f17577D = this.f17625z;
        marker.f17594r = this.f17601A;
        marker.f17578E = this.f17602B;
        marker.f17579F = this.f17603C;
        marker.f17593q = this.f17604D;
        Point point = this.w;
        if (point != null) {
            marker.f17600z = point;
        }
        return marker;
    }

    public MarkerOptions alpha(float f10) {
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO || f10 > 1.0f) {
            this.f17620s = 1.0f;
            return this;
        }
        this.f17620s = f10;
        return this;
    }

    public MarkerOptions anchor(float f10, float f11) {
        if (f10 >= CropImageView.DEFAULT_ASPECT_RATIO && f10 <= 1.0f && f11 >= CropImageView.DEFAULT_ASPECT_RATIO && f11 <= 1.0f) {
            this.f17609f = f10;
            this.f17610g = f11;
        }
        return this;
    }

    public MarkerOptions animateType(MarkerAnimateType markerAnimateType) {
        if (markerAnimateType == null) {
            markerAnimateType = MarkerAnimateType.none;
        }
        this.f17622u = markerAnimateType.ordinal();
        return this;
    }

    public MarkerOptions clickable(boolean z10) {
        this.x = z10;
        return this;
    }

    public MarkerOptions draggable(boolean z10) {
        this.f17612i = z10;
        return this;
    }

    public MarkerOptions endLevel(int i3) {
        this.f17603C = i3;
        return this;
    }

    public MarkerOptions extraInfo(Bundle bundle) {
        this.c = bundle;
        return this;
    }

    public MarkerOptions fixedScreenPosition(Point point) {
        this.w = point;
        this.f17623v = true;
        return this;
    }

    public MarkerOptions flat(boolean z10) {
        this.f17615n = z10;
        return this;
    }

    public float getAlpha() {
        return this.f17620s;
    }

    public float getAnchorX() {
        return this.f17609f;
    }

    public float getAnchorY() {
        return this.f17610g;
    }

    public MarkerAnimateType getAnimateType() {
        int i3 = this.f17622u;
        if (i3 == 1) {
            return MarkerAnimateType.drop;
        }
        if (i3 != 2) {
            return i3 != 3 ? MarkerAnimateType.none : MarkerAnimateType.jump;
        }
        return MarkerAnimateType.grow;
    }

    public int getEndLevel() {
        return this.f17603C;
    }

    public Bundle getExtraInfo() {
        return this.c;
    }

    public boolean getForceDisPlay() {
        return this.f17601A;
    }

    public int getHeight() {
        return this.f17621t;
    }

    public BitmapDescriptor getIcon() {
        return this.f17608e;
    }

    public ArrayList<BitmapDescriptor> getIcons() {
        return this.f17616o;
    }

    public boolean getIsClickable() {
        return this.x;
    }

    public boolean getJoinCollision() {
        return this.f17604D;
    }

    public int getPeriod() {
        return this.f17617p;
    }

    public LatLng getPosition() {
        return this.f17607d;
    }

    public int getPriority() {
        return this.f17625z;
    }

    public float getRotate() {
        return this.j;
    }

    public int getStartLevel() {
        return this.f17602B;
    }

    @Deprecated
    public String getTitle() {
        return this.k;
    }

    public int getZIndex() {
        return this.f17605a;
    }

    public MarkerOptions height(int i3) {
        if (i3 < 0) {
            this.f17621t = 0;
            return this;
        }
        this.f17621t = i3;
        return this;
    }

    public MarkerOptions icon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's icon can not be null");
        }
        this.f17608e = bitmapDescriptor;
        return this;
    }

    public MarkerOptions icons(ArrayList<BitmapDescriptor> arrayList) {
        if (arrayList == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's icons can not be null");
        }
        if (arrayList.size() != 0) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (arrayList.get(i3) != null && arrayList.get(i3).f17383a != null) {
                }
            }
            this.f17616o = arrayList;
            return this;
        }
        return this;
    }

    public MarkerOptions infoWindow(InfoWindow infoWindow) {
        this.f17624y = infoWindow;
        return this;
    }

    public boolean isDraggable() {
        return this.f17612i;
    }

    public boolean isFlat() {
        return this.f17615n;
    }

    public MarkerOptions isForceDisPlay(boolean z10) {
        this.f17601A = z10;
        return this;
    }

    public MarkerOptions isJoinCollision(boolean z10) {
        this.f17604D = z10;
        return this;
    }

    public boolean isPerspective() {
        return this.f17611h;
    }

    public boolean isVisible() {
        return this.f17606b;
    }

    public MarkerOptions period(int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException("BDMapSDKException: marker's period must be greater than zero ");
        }
        this.f17617p = i3;
        return this;
    }

    public MarkerOptions perspective(boolean z10) {
        this.f17611h = z10;
        return this;
    }

    public MarkerOptions position(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's position can not be null");
        }
        this.f17607d = latLng;
        return this;
    }

    public MarkerOptions priority(int i3) {
        this.f17625z = i3;
        return this;
    }

    public MarkerOptions rotate(float f10) {
        while (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            f10 += 360.0f;
        }
        this.j = f10 % 360.0f;
        return this;
    }

    public MarkerOptions scaleX(float f10) {
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            return this;
        }
        this.f17618q = f10;
        return this;
    }

    public MarkerOptions scaleY(float f10) {
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            return this;
        }
        this.f17619r = f10;
        return this;
    }

    public MarkerOptions startLevel(int i3) {
        this.f17602B = i3;
        return this;
    }

    @Deprecated
    public MarkerOptions title(String str) {
        this.k = str;
        return this;
    }

    public MarkerOptions visible(boolean z10) {
        this.f17606b = z10;
        return this;
    }

    public MarkerOptions xOffset(int i3) {
        this.f17614m = i3;
        return this;
    }

    public MarkerOptions yOffset(int i3) {
        this.f17613l = i3;
        return this;
    }

    public MarkerOptions zIndex(int i3) {
        this.f17605a = i3;
        return this;
    }
}
