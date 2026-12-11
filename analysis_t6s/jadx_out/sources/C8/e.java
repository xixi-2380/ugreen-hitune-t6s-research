package C8;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new B8.a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f707b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f708d;

    public e(int i3, int i10, int i11, int i12) {
        this.f706a = i3;
        this.f707b = i10;
        this.c = i11;
        this.f708d = i12;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f706a == eVar.f706a && this.f707b == eVar.f707b && this.c == eVar.c && this.f708d == eVar.f708d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f708d) + G2.a.a(this.c, G2.a.a(this.f707b, Integer.hashCode(this.f706a) * 31));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FcShape(shape=");
        sb2.append(this.f706a);
        sb2.append(", width=");
        sb2.append(this.f707b);
        sb2.append(", height=");
        sb2.append(this.c);
        sb2.append(", corners=");
        return D0.c.m(sb2, this.f708d, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        h.g(parcel, "parcel");
        parcel.writeInt(this.f706a);
        parcel.writeInt(this.f707b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f708d);
    }
}
