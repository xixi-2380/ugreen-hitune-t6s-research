package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class BuildingInfo implements Parcelable {
    public static final Parcelable.Creator<BuildingInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17938b;
    private float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f17940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f17941f;

    public BuildingInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAccuracy() {
        return this.f17939d;
    }

    public String getCenter() {
        return this.f17941f;
    }

    public String getGeom() {
        return this.f17940e;
    }

    public float getHeight() {
        return this.c;
    }

    public int getLabel() {
        return this.f17938b;
    }

    public String getStructID() {
        return this.f17937a;
    }

    public void setHeight(float f10) {
        this.c = f10;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("BuidingInfo: \n; height = ");
        stringBuffer.append(this.c);
        stringBuffer.append("; accuracy = ");
        stringBuffer.append(this.f17939d);
        stringBuffer.append("; geom = ");
        stringBuffer.append(this.f17940e);
        stringBuffer.append("; center = ");
        stringBuffer.append(this.f17941f);
        return stringBuffer.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeFloat(this.c);
        parcel.writeInt(this.f17939d);
        parcel.writeString(this.f17940e);
        parcel.writeString(this.f17941f);
    }

    public BuildingInfo(Parcel parcel) {
        this.c = parcel.readFloat();
        this.f17939d = parcel.readInt();
        this.f17940e = parcel.readString();
        this.f17941f = parcel.readString();
    }
}
