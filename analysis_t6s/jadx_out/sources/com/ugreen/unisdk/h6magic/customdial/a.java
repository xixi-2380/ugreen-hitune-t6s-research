package com.ugreen.unisdk.h6magic.customdial;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new androidx.activity.result.a(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f29896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f29897b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f29898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f29899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f29900f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.c);
        parcel.writeString(this.f29898d);
        parcel.writeString(this.f29899e);
        parcel.writeString(this.f29896a);
        parcel.writeString(this.f29897b);
        parcel.writeLong(this.f29900f);
    }
}
