package com.baidu.geofence.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class DPoint implements Parcelable {
    public static final Parcelable.Creator<DPoint> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f15985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f15986b;

    public DPoint(double d10, double d11) {
        this.f15985a = d10;
        this.f15986b = d11;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getLatitude() {
        return this.f15985a;
    }

    public double getLongitude() {
        return this.f15986b;
    }

    public void setLatitude(double d10) {
        this.f15985a = d10;
    }

    public void setLongitude(double d10) {
        this.f15986b = d10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeDouble(this.f15985a);
        parcel.writeDouble(this.f15986b);
    }

    private DPoint(Parcel parcel) {
        this.f15985a = parcel.readDouble();
        this.f15986b = parcel.readDouble();
    }

    public /* synthetic */ DPoint(Parcel parcel, a aVar) {
        this(parcel);
    }
}
