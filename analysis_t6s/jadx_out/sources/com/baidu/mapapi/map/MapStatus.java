package com.baidu.mapapi.map;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class MapStatus implements Parcelable {
    public static final Parcelable.Creator<MapStatus> CREATOR = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.baidu.mapsdkplatform.comapi.map.x f17514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f17515b;
    public final LatLngBounds bound;
    private double c;
    public final float overlook;
    public final float rotate;
    public final LatLng target;
    public final Point targetScreen;
    public WinRound winRound;
    public final float zoom;

    public MapStatus(float f10, LatLng latLng, float f11, float f12, Point point, LatLngBounds latLngBounds) {
        this.rotate = f10;
        this.target = latLng;
        this.overlook = f11;
        this.zoom = f12;
        this.targetScreen = point;
        if (latLng != null) {
            this.f17515b = CoordUtil.ll2mc(latLng).getLongitudeE6();
            this.c = CoordUtil.ll2mc(latLng).getLatitudeE6();
        }
        this.bound = latLngBounds;
    }

    public double a() {
        return this.f17515b;
    }

    public double b() {
        return this.c;
    }

    public com.baidu.mapsdkplatform.comapi.map.x c() {
        return b(new com.baidu.mapsdkplatform.comapi.map.x());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.target != null) {
            sb2.append("target lat: " + this.target.latitude + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sb2.append("target lng: " + this.target.longitude + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        if (this.targetScreen != null) {
            sb2.append("target screen x: " + this.targetScreen.x + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sb2.append("target screen y: " + this.targetScreen.y + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        sb2.append("zoom: " + this.zoom + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append("rotate: " + this.rotate + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append("overlook: " + this.overlook + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeFloat(this.rotate);
        parcel.writeParcelable(this.target, i3);
        parcel.writeFloat(this.overlook);
        parcel.writeFloat(this.zoom);
        parcel.writeParcelable(this.targetScreen, i3);
        parcel.writeParcelable(this.bound, i3);
        parcel.writeDouble(this.f17515b);
        parcel.writeDouble(this.c);
    }

    public static MapStatus a(com.baidu.mapsdkplatform.comapi.map.x xVar) {
        if (xVar == null) {
            return null;
        }
        float f10 = xVar.f18275b;
        double d10 = xVar.f18277e;
        double d11 = xVar.f18276d;
        LatLng latLngMc2ll = CoordUtil.mc2ll(new GeoPoint(d10, d11));
        float f11 = xVar.c;
        float f12 = xVar.f18274a;
        Point point = new Point(xVar.f18278f, xVar.f18279g);
        LatLng latLngMc2ll2 = CoordUtil.mc2ll(new GeoPoint(xVar.k.f18293e.getDoubleY(), xVar.k.f18293e.getDoubleX()));
        LatLng latLngMc2ll3 = CoordUtil.mc2ll(new GeoPoint(xVar.k.f18294f.getDoubleY(), xVar.k.f18294f.getDoubleX()));
        LatLng latLngMc2ll4 = CoordUtil.mc2ll(new GeoPoint(xVar.k.f18296h.getDoubleY(), xVar.k.f18296h.getDoubleX()));
        LatLng latLngMc2ll5 = CoordUtil.mc2ll(new GeoPoint(xVar.k.f18295g.getDoubleY(), xVar.k.f18295g.getDoubleX()));
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        builder.include(latLngMc2ll2);
        builder.include(latLngMc2ll3);
        builder.include(latLngMc2ll4);
        builder.include(latLngMc2ll5);
        WinRound winRound = xVar.j;
        LatLngBounds latLngBoundsBuild = builder.build();
        latLngBoundsBuild.setCenter(CoordUtil.mc2ll(new GeoPoint(xVar.k.f18293e.getDoubleY() + ((xVar.k.f18295g.getDoubleY() - xVar.k.f18293e.getDoubleY()) / 2.0d), xVar.k.f18293e.getDoubleX() + ((xVar.k.f18295g.getDoubleX() - xVar.k.f18293e.getDoubleX()) / 2.0d))));
        return new MapStatus(f10, latLngMc2ll, f11, f12, point, xVar, d11, d10, latLngBoundsBuild, winRound);
    }

    public com.baidu.mapsdkplatform.comapi.map.x b(com.baidu.mapsdkplatform.comapi.map.x xVar) {
        if (xVar == null) {
            return null;
        }
        float f10 = this.rotate;
        if (f10 != -2.14748365E9f) {
            xVar.f18275b = (int) f10;
        }
        float f11 = this.zoom;
        if (f11 != -2.14748365E9f) {
            xVar.f18274a = f11;
        }
        float f12 = this.overlook;
        if (f12 != -2.14748365E9f) {
            xVar.c = (int) f12;
        }
        if (this.target != null) {
            xVar.f18276d = this.f17515b;
            xVar.f18277e = this.c;
        }
        Point point = this.targetScreen;
        if (point != null) {
            xVar.f18278f = point.x;
            xVar.f18279g = point.y;
        }
        return xVar;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f17516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private LatLng f17517b;
        private float c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f17518d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Point f17519e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private LatLngBounds f17520f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private double f17521g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private double f17522h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float f17523i;

        public Builder() {
            this.f17516a = -2.14748365E9f;
            this.f17517b = null;
            this.c = -2.14748365E9f;
            this.f17518d = -2.14748365E9f;
            this.f17519e = null;
            this.f17520f = null;
            this.f17521g = 0.0d;
            this.f17522h = 0.0d;
            this.f17523i = 15.0f;
        }

        private float a(float f10) {
            if (15.0f == f10) {
                return 15.5f;
            }
            return f10;
        }

        public MapStatus build() {
            return new MapStatus(this.f17516a, this.f17517b, this.c, this.f17518d, this.f17519e, this.f17520f);
        }

        public Builder overlook(float f10) {
            this.c = f10;
            return this;
        }

        public Builder rotate(float f10) {
            this.f17516a = f10;
            return this;
        }

        public Builder target(LatLng latLng) {
            this.f17517b = latLng;
            return this;
        }

        public Builder targetScreen(Point point) {
            this.f17519e = point;
            return this;
        }

        public Builder zoom(float f10) {
            this.f17518d = a(f10);
            return this;
        }

        public Builder(MapStatus mapStatus) {
            this.f17516a = -2.14748365E9f;
            this.f17517b = null;
            this.c = -2.14748365E9f;
            this.f17518d = -2.14748365E9f;
            this.f17519e = null;
            this.f17520f = null;
            this.f17521g = 0.0d;
            this.f17522h = 0.0d;
            this.f17523i = 15.0f;
            this.f17516a = mapStatus.rotate;
            this.f17517b = mapStatus.target;
            this.c = mapStatus.overlook;
            this.f17518d = mapStatus.zoom;
            this.f17519e = mapStatus.targetScreen;
            this.f17521g = mapStatus.a();
            this.f17522h = mapStatus.b();
        }
    }

    public MapStatus(float f10, LatLng latLng, float f11, float f12, Point point, double d10, double d11, LatLngBounds latLngBounds) {
        this.rotate = f10;
        this.target = latLng;
        this.overlook = f11;
        this.zoom = f12;
        this.targetScreen = point;
        this.f17515b = d10;
        this.c = d11;
        this.bound = latLngBounds;
    }

    public MapStatus(float f10, LatLng latLng, float f11, float f12, Point point, com.baidu.mapsdkplatform.comapi.map.x xVar, double d10, double d11, LatLngBounds latLngBounds, WinRound winRound) {
        this.rotate = f10;
        this.target = latLng;
        this.overlook = f11;
        this.zoom = f12;
        this.targetScreen = point;
        this.f17514a = xVar;
        this.f17515b = d10;
        this.c = d11;
        this.bound = latLngBounds;
        this.winRound = winRound;
    }

    public MapStatus(Parcel parcel) {
        this.rotate = parcel.readFloat();
        this.target = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.overlook = parcel.readFloat();
        this.zoom = parcel.readFloat();
        this.targetScreen = (Point) parcel.readParcelable(Point.class.getClassLoader());
        this.bound = (LatLngBounds) parcel.readParcelable(LatLngBounds.class.getClassLoader());
        this.f17515b = parcel.readDouble();
        this.c = parcel.readDouble();
    }
}
