package com.realsil.sdk.core.bluetooth.connection;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new androidx.activity.result.a(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25830b;
    public int c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return String.format(Locale.US, "PHY: txPhy=0x%02X, rxPhy=0x%02X, txMtu=%d\n", Integer.valueOf(this.f25829a), Integer.valueOf(this.f25830b), Integer.valueOf(this.c));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f25829a);
        parcel.writeInt(this.f25830b);
        parcel.writeInt(this.c);
    }
}
