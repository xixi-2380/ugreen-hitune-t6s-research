package com.baidu.geofence;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class PoiItem implements Parcelable {
    public static final Parcelable.Creator<PoiItem> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f15941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f15942b;
    private String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f15943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f15944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f15945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f15946g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f15947h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f15948i;
    private String j;
    private String k;

    public PoiItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAdName() {
        return this.j;
    }

    public String getAddress() {
        return this.f15945f;
    }

    public String getCity() {
        return this.f15948i;
    }

    public double getLatitude() {
        return this.f15941a;
    }

    public double getLongitude() {
        return this.f15942b;
    }

    public String getPoiId() {
        return this.c;
    }

    public String getPoiName() {
        return this.k;
    }

    public String getPoiType() {
        return this.f15943d;
    }

    public String getPoiTypeCode() {
        return this.f15944e;
    }

    public String getProvince() {
        return this.f15947h;
    }

    public String getTel() {
        return this.f15946g;
    }

    public void setAdName(String str) {
        this.j = str;
    }

    public void setAddress(String str) {
        this.f15945f = str;
    }

    public void setCity(String str) {
        this.f15948i = str;
    }

    public void setLatitude(double d10) {
        this.f15941a = d10;
    }

    public void setLongitude(double d10) {
        this.f15942b = d10;
    }

    public void setPoiId(String str) {
        this.c = str;
    }

    public void setPoiName(String str) {
        this.k = str;
    }

    public void setPoiType(String str) {
        this.f15943d = str;
    }

    public void setPoiTypeCode(String str) {
        this.f15944e = str;
    }

    public void setProvince(String str) {
        this.f15947h = str;
    }

    public void setTel(String str) {
        this.f15946g = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.c);
        parcel.writeString(this.k);
        parcel.writeString(this.f15943d);
        parcel.writeString(this.f15944e);
        parcel.writeString(this.f15948i);
        parcel.writeString(this.f15945f);
        parcel.writeString(this.j);
        parcel.writeString(this.f15946g);
        parcel.writeString(this.f15947h);
        parcel.writeDouble(this.f15941a);
        parcel.writeDouble(this.f15942b);
    }

    private PoiItem(Parcel parcel) {
        this.c = parcel.readString();
        this.k = parcel.readString();
        this.f15943d = parcel.readString();
        this.f15944e = parcel.readString();
        this.f15948i = parcel.readString();
        this.f15945f = parcel.readString();
        this.j = parcel.readString();
        this.f15946g = parcel.readString();
        this.f15947h = parcel.readString();
        this.f15941a = parcel.readDouble();
        this.f15942b = parcel.readDouble();
    }

    public /* synthetic */ PoiItem(Parcel parcel, e eVar) {
        this(parcel);
    }
}
