package com.baidu.mapapi.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class LatLngBounds implements Parcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f17906a;
    public final LatLng northeast;
    public final LatLng southwest;

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        this.northeast = latLng;
        this.southwest = latLng2;
    }

    public boolean contains(LatLng latLng) {
        if (latLng == null) {
            return false;
        }
        LatLng latLng2 = this.southwest;
        double d10 = latLng2.latitude;
        LatLng latLng3 = this.northeast;
        double d11 = latLng3.latitude;
        double d12 = latLng2.longitude;
        double d13 = latLng3.longitude;
        double d14 = latLng.latitude;
        double d15 = latLng.longitude;
        return d14 >= d10 && d14 <= d11 && d15 >= d12 && d15 <= d13;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLng getCenter() {
        LatLng latLng = this.f17906a;
        if (latLng != null) {
            return latLng;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.northeast);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.southwest);
        LatLng latLngMc2ll = CoordUtil.mc2ll(new GeoPoint(geoPointLl2mc2.getLatitudeE6() + ((geoPointLl2mc.getLatitudeE6() - geoPointLl2mc2.getLatitudeE6()) / 2.0d), geoPointLl2mc2.getLongitudeE6() + ((geoPointLl2mc.getLongitudeE6() - geoPointLl2mc2.getLongitudeE6()) / 2.0d)));
        this.f17906a = latLngMc2ll;
        return latLngMc2ll;
    }

    public void setCenter(LatLng latLng) {
        this.f17906a = latLng;
    }

    public String toString() {
        return "southwest: " + this.southwest.latitude + ", " + this.southwest.longitude + "\nnortheast: " + this.northeast.latitude + ", " + this.northeast.longitude;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.northeast, i3);
        parcel.writeParcelable(this.southwest, i3);
    }

    public LatLngBounds(Parcel parcel) {
        this.northeast = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.southwest = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private double f17907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private double f17908b;
        private double c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private double f17909d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private double f17910e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private double f17911f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f17912g = true;

        private void a(LatLng latLng) {
            if (latLng == null) {
                return;
            }
            double d10 = latLng.latitude;
            double d11 = latLng.longitude;
            if (d10 < this.f17907a) {
                this.f17907a = d10;
            }
            if (d10 > this.f17908b) {
                this.f17908b = d10;
            }
            if (d11 < 0.0d) {
                if (d11 < this.f17911f) {
                    this.f17911f = d11;
                }
                if (d11 > this.f17910e) {
                    this.f17910e = d11;
                    return;
                }
                return;
            }
            if (d11 < this.c) {
                this.c = d11;
            }
            if (d11 > this.f17909d) {
                this.f17909d = d11;
                if (this.c == 0.0d) {
                    this.c = d11;
                }
            }
            if (d11 == 0.0d) {
                this.f17910e = d11;
            }
        }

        public LatLngBounds build() {
            double d10 = this.f17910e;
            if (d10 != 0.0d || this.f17911f != 0.0d) {
                double d11 = this.f17909d;
                if (d11 == 0.0d && this.c == 0.0d) {
                    this.f17909d = d10;
                    this.c = this.f17911f;
                } else {
                    double d12 = this.f17911f + 360.0d;
                    this.c = d12;
                    if (d12 > d11) {
                        this.f17909d = d12;
                        this.c = d11;
                    }
                }
            }
            double d13 = this.f17909d;
            if (d13 > 180.0d) {
                double d14 = d13 - 360.0d;
                this.f17909d = d14;
                double d15 = this.c;
                if (d14 < d15) {
                    this.f17909d = d15;
                    this.c = d14;
                }
            }
            return new LatLngBounds(new LatLng(this.f17908b, this.f17909d), new LatLng(this.f17907a, this.c));
        }

        public Builder include(LatLng latLng) {
            if (latLng == null) {
                return this;
            }
            if (this.f17912g) {
                this.f17912g = false;
                double d10 = latLng.longitude;
                if (d10 >= 0.0d) {
                    this.c = d10;
                    this.f17909d = d10;
                } else {
                    this.f17911f = d10;
                    this.f17910e = d10;
                }
                double d11 = latLng.latitude;
                this.f17907a = d11;
                this.f17908b = d11;
            }
            a(latLng);
            return this;
        }

        public Builder include(List<LatLng> list) {
            if (list != null && list.size() != 0) {
                if (list.get(0) != null && this.f17912g) {
                    this.f17912g = false;
                    if (list.get(0).longitude >= 0.0d) {
                        double d10 = list.get(0).longitude;
                        this.c = d10;
                        this.f17909d = d10;
                    } else {
                        double d11 = list.get(0).longitude;
                        this.f17911f = d11;
                        this.f17910e = d11;
                    }
                    double d12 = list.get(0).latitude;
                    this.f17907a = d12;
                    this.f17908b = d12;
                }
                Iterator<LatLng> it = list.iterator();
                while (it.hasNext()) {
                    a(it.next());
                }
            }
            return this;
        }
    }
}
