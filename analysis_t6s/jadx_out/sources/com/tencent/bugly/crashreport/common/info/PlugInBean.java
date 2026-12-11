package com.tencent.bugly.crashreport.common.info;

import B8.a;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class PlugInBean implements Parcelable {
    public static final Parcelable.Creator<PlugInBean> CREATOR = new a(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26261b;
    public final String c;

    public PlugInBean(String str, String str2, String str3) {
        this.f26260a = str;
        this.f26261b = str2;
        this.c = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "plid:" + this.f26260a + " plV:" + this.f26261b + " plUUID:" + this.c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f26260a);
        parcel.writeString(this.f26261b);
        parcel.writeString(this.c);
    }

    public PlugInBean(Parcel parcel) {
        this.f26260a = parcel.readString();
        this.f26261b = parcel.readString();
        this.c = parcel.readString();
    }
}
