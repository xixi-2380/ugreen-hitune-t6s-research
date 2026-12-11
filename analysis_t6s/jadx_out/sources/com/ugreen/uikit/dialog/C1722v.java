package com.ugreen.uikit.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: renamed from: com.ugreen.uikit.dialog.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1722v extends AbstractC1726z {
    public static final Parcelable.Creator<C1722v> CREATOR = new r(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Serializable f29786a;

    public C1722v(Serializable data) {
        kotlin.jvm.internal.h.g(data, "data");
        this.f29786a = data;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        kotlin.jvm.internal.h.g(dest, "dest");
        dest.writeSerializable(this.f29786a);
    }
}
