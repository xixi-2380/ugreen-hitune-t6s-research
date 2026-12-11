package com.google.android.material.appbar;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends p240t0.b {
    public static final Parcelable.Creator<d> CREATOR = new c();
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f21044f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21045g;

    public d(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.c = parcel.readByte() != 0;
        this.f21042d = parcel.readByte() != 0;
        this.f21043e = parcel.readInt();
        this.f21044f = parcel.readFloat();
        this.f21045g = parcel.readByte() != 0;
    }

    @Override // p240t0.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f21042d ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f21043e);
        parcel.writeFloat(this.f21044f);
        parcel.writeByte(this.f21045g ? (byte) 1 : (byte) 0);
    }
}
