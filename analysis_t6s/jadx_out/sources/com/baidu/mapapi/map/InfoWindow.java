package com.baidu.mapapi.map;

import android.view.View;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class InfoWindow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f17490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    BitmapDescriptor f17491b;
    View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    LatLng f17492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    OnInfoWindowClickListener f17493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    a f17494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f17495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f17496h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f17497i;
    boolean j;
    boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f17498l;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnInfoWindowClickListener {
        void onInfoWindowClick();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface a {
        void a(InfoWindow infoWindow);

        void b(InfoWindow infoWindow);
    }

    public InfoWindow(View view, LatLng latLng, int i3) {
        this.f17490a = "";
        this.f17496h = false;
        this.f17497i = SysOSUtil.getDensityDpi();
        this.j = false;
        this.k = false;
        this.f17498l = false;
        if (view == null || latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: view and position can not be null");
        }
        this.c = view;
        this.f17492d = latLng;
        this.f17495g = i3;
        this.k = true;
    }

    public BitmapDescriptor getBitmapDescriptor() {
        return this.f17491b;
    }

    public LatLng getPosition() {
        return this.f17492d;
    }

    public String getTag() {
        return this.f17490a;
    }

    public View getView() {
        return this.c;
    }

    public int getYOffset() {
        return this.f17495g;
    }

    public void setBitmapDescriptor(BitmapDescriptor bitmapDescriptor) {
        a aVar;
        if (bitmapDescriptor == null || (aVar = this.f17494f) == null) {
            return;
        }
        this.f17491b = bitmapDescriptor;
        aVar.b(this);
    }

    public void setPosition(LatLng latLng) {
        a aVar;
        if (latLng == null || (aVar = this.f17494f) == null) {
            return;
        }
        this.f17492d = latLng;
        aVar.b(this);
    }

    public void setTag(String str) {
        this.f17490a = str;
    }

    public void setView(View view) {
        a aVar;
        if (view == null || (aVar = this.f17494f) == null) {
            return;
        }
        this.c = view;
        aVar.b(this);
    }

    public void setYOffset(int i3) {
        a aVar = this.f17494f;
        if (aVar == null) {
            return;
        }
        this.f17495g = i3;
        aVar.b(this);
    }

    public InfoWindow(BitmapDescriptor bitmapDescriptor, LatLng latLng, int i3, OnInfoWindowClickListener onInfoWindowClickListener) {
        this.f17490a = "";
        this.f17496h = false;
        this.f17497i = SysOSUtil.getDensityDpi();
        this.j = false;
        this.k = false;
        this.f17498l = false;
        if (bitmapDescriptor != null && latLng != null) {
            this.f17491b = bitmapDescriptor;
            this.f17492d = latLng;
            this.f17493e = onInfoWindowClickListener;
            this.f17495g = i3;
            this.f17498l = true;
            return;
        }
        throw new IllegalArgumentException("BDMapSDKException: bitmapDescriptor and position can not be null");
    }

    public InfoWindow(View view, LatLng latLng, int i3, boolean z10, int i10) {
        this.f17490a = "";
        this.f17496h = false;
        this.f17497i = SysOSUtil.getDensityDpi();
        this.j = false;
        this.k = false;
        this.f17498l = false;
        if (view != null && latLng != null) {
            this.c = view;
            this.f17492d = latLng;
            this.f17495g = i3;
            this.f17496h = z10;
            this.f17497i = i10;
            this.k = true;
            return;
        }
        throw new IllegalArgumentException("BDMapSDKException: view and position can not be null");
    }
}
