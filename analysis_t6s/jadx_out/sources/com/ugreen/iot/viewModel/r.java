package com.ugreen.iot.viewModel;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements Parcelable {
    public static final Parcelable.Creator<r> CREATOR = new C1633q(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29262b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29263d;

    public r(String id2, int i3, String content, boolean z10) {
        kotlin.jvm.internal.h.g(id2, "id");
        kotlin.jvm.internal.h.g(content, "content");
        this.f29261a = id2;
        this.f29262b = i3;
        this.c = content;
        this.f29263d = z10;
    }

    public static r a(r rVar, boolean z10, int i3) {
        String id2 = rVar.f29261a;
        int i10 = rVar.f29262b;
        String content = rVar.c;
        if ((i3 & 8) != 0) {
            z10 = rVar.f29263d;
        }
        rVar.getClass();
        kotlin.jvm.internal.h.g(id2, "id");
        kotlin.jvm.internal.h.g(content, "content");
        return new r(id2, i10, content, z10);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.h.b(this.f29261a, rVar.f29261a) && this.f29262b == rVar.f29262b && kotlin.jvm.internal.h.b(this.c, rVar.c) && this.f29263d == rVar.f29263d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f29263d) + androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.c(this.f29262b, this.f29261a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbQ = D0.c.q("DeviceTypeItem(id=", this.f29262b, this.f29261a, ", contentId=", ", content=");
        sbQ.append(this.c);
        sbQ.append(", checked=");
        sbQ.append(this.f29263d);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        kotlin.jvm.internal.h.g(dest, "dest");
        dest.writeString(this.f29261a);
        dest.writeInt(this.f29262b);
        dest.writeString(this.c);
        dest.writeInt(this.f29263d ? 1 : 0);
    }
}
