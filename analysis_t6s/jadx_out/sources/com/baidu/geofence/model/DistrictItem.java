package com.baidu.geofence.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class DistrictItem implements Parcelable {
    public static final Parcelable.Creator<DistrictItem> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15988b;
    private String c;

    private DistrictItem(Parcel parcel) {
        this.f15987a = parcel.readString();
        this.f15988b = parcel.readString();
        this.c = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f15987a);
        parcel.writeString(this.f15988b);
        parcel.writeString(this.c);
    }

    public /* synthetic */ DistrictItem(Parcel parcel, b bVar) {
        this(parcel);
    }
}
