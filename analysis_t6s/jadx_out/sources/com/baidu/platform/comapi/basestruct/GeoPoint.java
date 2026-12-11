package com.baidu.platform.comapi.basestruct;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class GeoPoint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f18610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f18611b;

    public GeoPoint(int i3, int i10) {
        this.f18610a = i3;
        this.f18611b = i10;
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass() == getClass()) {
            GeoPoint geoPoint = (GeoPoint) obj;
            if (Math.abs(this.f18610a - geoPoint.f18610a) <= 1.0E-6d && Math.abs(this.f18611b - geoPoint.f18611b) <= 1.0E-6d) {
                return true;
            }
        }
        return false;
    }

    public double getLatitude() {
        return this.f18610a;
    }

    public double getLatitudeE6() {
        return this.f18610a;
    }

    public double getLongitude() {
        return this.f18611b;
    }

    public double getLongitudeE6() {
        return this.f18611b;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public void setLatitude(double d10) {
        this.f18610a = d10;
    }

    public void setLatitudeE6(double d10) {
        this.f18610a = d10;
    }

    public void setLongitude(double d10) {
        this.f18611b = d10;
    }

    public void setLongitudeE6(double d10) {
        this.f18611b = d10;
    }

    public String toString() {
        return "GeoPoint: Latitude: " + this.f18610a + ", Longitude: " + this.f18611b;
    }

    public void setLatitude(int i3) {
        this.f18610a = i3;
    }

    public void setLongitude(int i3) {
        this.f18611b = i3;
    }

    public GeoPoint(double d10, double d11) {
        this.f18610a = d10;
        this.f18611b = d11;
    }
}
