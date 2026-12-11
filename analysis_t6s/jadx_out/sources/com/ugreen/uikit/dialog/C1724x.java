package com.ugreen.uikit.dialog;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.ugreen.uikit.dialog.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1724x extends AbstractC1726z {
    public static final Parcelable.Creator<C1724x> CREATOR = new r(5);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        kotlin.jvm.internal.h.g(dest, "dest");
        dest.writeInt(1);
    }
}
