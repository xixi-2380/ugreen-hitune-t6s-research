package com.ugreen.uikit.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 implements Parcelable {
    public static final Parcelable.Creator<a0> CREATOR = new r(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f29721b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29722d;

    public a0(String mac, CharSequence name, String str, int i3) {
        kotlin.jvm.internal.h.g(mac, "mac");
        kotlin.jvm.internal.h.g(name, "name");
        this.f29720a = mac;
        this.f29721b = name;
        this.c = str;
        this.f29722d = i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return kotlin.jvm.internal.h.b(this.f29720a, a0Var.f29720a) && kotlin.jvm.internal.h.b(this.f29721b, a0Var.f29721b) && kotlin.jvm.internal.h.b(this.c, a0Var.c) && this.f29722d == a0Var.f29722d;
    }

    public final int hashCode() {
        int iHashCode = (this.f29721b.hashCode() + (this.f29720a.hashCode() * 31)) * 31;
        String str = this.c;
        return Integer.hashCode(this.f29722d) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "UDeviceItem(mac=" + this.f29720a + ", name=" + ((Object) this.f29721b) + ", imageSource=" + this.c + ", imageRes=" + this.f29722d + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        kotlin.jvm.internal.h.g(dest, "dest");
        dest.writeString(this.f29720a);
        TextUtils.writeToParcel(this.f29721b, dest, i3);
        dest.writeString(this.c);
        dest.writeInt(this.f29722d);
    }
}
