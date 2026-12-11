package com.ugreen.uikit.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import com.google.android.exoplayer2.AbstractC1141j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class A implements Parcelable {
    public static final Parcelable.Creator<A> CREATOR = new r(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29652b;
    public final CharSequence c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29654e;

    public A(String itemId, int i3, CharSequence text, boolean z10, boolean z11) {
        kotlin.jvm.internal.h.g(itemId, "itemId");
        kotlin.jvm.internal.h.g(text, "text");
        this.f29651a = itemId;
        this.f29652b = i3;
        this.c = text;
        this.f29653d = z10;
        this.f29654e = z11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a2 = (A) obj;
        return kotlin.jvm.internal.h.b(this.f29651a, a2.f29651a) && this.f29652b == a2.f29652b && kotlin.jvm.internal.h.b(this.c, a2.c) && this.f29653d == a2.f29653d && this.f29654e == a2.f29654e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f29654e) + d1.e((this.c.hashCode() + androidx.compose.foundation.text.o.c(this.f29652b, this.f29651a.hashCode() * 31, 31)) * 31, 31, this.f29653d);
    }

    public final String toString() {
        StringBuilder sbQ = D0.c.q("UActionItem(itemId=", this.f29652b, this.f29651a, ", iconRes=", ", text=");
        sbQ.append((Object) this.c);
        sbQ.append(", selected=");
        sbQ.append(this.f29653d);
        sbQ.append(", selectAll=");
        return AbstractC1141j.q(sbQ, this.f29654e, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        kotlin.jvm.internal.h.g(dest, "dest");
        dest.writeString(this.f29651a);
        dest.writeInt(this.f29652b);
        TextUtils.writeToParcel(this.c, dest, i3);
        dest.writeInt(this.f29653d ? 1 : 0);
        dest.writeInt(this.f29654e ? 1 : 0);
    }

    public /* synthetic */ A(String str, int i3, String str2, boolean z10, int i10) {
        this(str, (i10 & 2) != 0 ? 0 : i3, str2, (i10 & 8) != 0 ? false : z10, (i10 & 16) == 0);
    }
}
