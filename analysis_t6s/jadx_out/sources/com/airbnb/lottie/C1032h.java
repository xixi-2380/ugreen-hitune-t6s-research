package com.airbnb.lottie;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: renamed from: com.airbnb.lottie.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1032h extends View.BaseSavedState {
    public static final Parcelable.Creator<C1032h> CREATOR = new androidx.activity.result.a(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f14596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14597b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f14599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14601g;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeString(this.f14596a);
        parcel.writeFloat(this.c);
        parcel.writeInt(this.f14598d ? 1 : 0);
        parcel.writeString(this.f14599e);
        parcel.writeInt(this.f14600f);
        parcel.writeInt(this.f14601g);
    }
}
