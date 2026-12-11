package com.baidu.mapapi.map;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class BaiduMapOptions implements Parcelable {
    public static final Parcelable.Creator<BaiduMapOptions> CREATOR = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    MapStatus f17374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f17375b;
    int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f17376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f17377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f17378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f17379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f17380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f17381i;
    LogoPosition j;
    Point k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Point f17382l;

    public BaiduMapOptions() {
        this.f17374a = new MapStatus(CropImageView.DEFAULT_ASPECT_RATIO, new LatLng(39.914935d, 116.403119d), CropImageView.DEFAULT_ASPECT_RATIO, 12.0f, null, null);
        this.f17375b = false;
        this.c = 1;
        this.f17376d = true;
        this.f17377e = true;
        this.f17378f = true;
        this.f17379g = true;
        this.f17380h = true;
        this.f17381i = true;
    }

    public com.baidu.mapsdkplatform.comapi.map.v a() {
        return new com.baidu.mapsdkplatform.comapi.map.v().a(this.f17374a.c()).a(this.f17375b).a(this.c).b(this.f17376d).c(this.f17377e).d(this.f17378f).e(this.f17379g);
    }

    public BaiduMapOptions compassEnabled(boolean z10) {
        this.f17375b = z10;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BaiduMapOptions logoPosition(LogoPosition logoPosition) {
        this.j = logoPosition;
        return this;
    }

    public BaiduMapOptions mapStatus(MapStatus mapStatus) {
        if (mapStatus != null) {
            this.f17374a = mapStatus;
        }
        return this;
    }

    public BaiduMapOptions mapType(int i3) {
        this.c = i3;
        return this;
    }

    public BaiduMapOptions overlookingGesturesEnabled(boolean z10) {
        this.f17378f = z10;
        return this;
    }

    public BaiduMapOptions rotateGesturesEnabled(boolean z10) {
        this.f17376d = z10;
        return this;
    }

    public BaiduMapOptions scaleControlEnabled(boolean z10) {
        this.f17381i = z10;
        return this;
    }

    public BaiduMapOptions scaleControlPosition(Point point) {
        this.k = point;
        return this;
    }

    public BaiduMapOptions scrollGesturesEnabled(boolean z10) {
        this.f17377e = z10;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f17374a, i3);
        parcel.writeByte(this.f17375b ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.c);
        parcel.writeByte(this.f17376d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f17377e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f17378f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f17379g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f17380h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f17381i ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.k, i3);
        parcel.writeParcelable(this.f17382l, i3);
    }

    public BaiduMapOptions zoomControlsEnabled(boolean z10) {
        this.f17380h = z10;
        return this;
    }

    public BaiduMapOptions zoomControlsPosition(Point point) {
        this.f17382l = point;
        return this;
    }

    public BaiduMapOptions zoomGesturesEnabled(boolean z10) {
        this.f17379g = z10;
        return this;
    }

    public BaiduMapOptions(Parcel parcel) {
        this.f17374a = new MapStatus(CropImageView.DEFAULT_ASPECT_RATIO, new LatLng(39.914935d, 116.403119d), CropImageView.DEFAULT_ASPECT_RATIO, 12.0f, null, null);
        this.f17375b = false;
        this.c = 1;
        this.f17376d = true;
        this.f17377e = true;
        this.f17378f = true;
        this.f17379g = true;
        this.f17380h = true;
        this.f17381i = true;
        this.f17374a = (MapStatus) parcel.readParcelable(MapStatus.class.getClassLoader());
        this.f17375b = parcel.readByte() != 0;
        this.c = parcel.readInt();
        this.f17376d = parcel.readByte() != 0;
        this.f17377e = parcel.readByte() != 0;
        this.f17378f = parcel.readByte() != 0;
        this.f17379g = parcel.readByte() != 0;
        this.f17380h = parcel.readByte() != 0;
        this.f17381i = parcel.readByte() != 0;
        this.k = (Point) parcel.readParcelable(Point.class.getClassLoader());
        this.f17382l = (Point) parcel.readParcelable(Point.class.getClassLoader());
    }
}
