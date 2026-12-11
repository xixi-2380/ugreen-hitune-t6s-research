package p008a9;

import B8.a;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.jvm.internal.h;
import p022b9.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends c {
    public static final Parcelable.Creator<b> CREATOR = new a(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7373b;
    public final g c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f7375e;

    public b(String name, String bleMac, g productInfo, String str, String sn) {
        h.g(name, "name");
        h.g(bleMac, "bleMac");
        h.g(productInfo, "productInfo");
        h.g(sn, "sn");
        this.f7372a = name;
        this.f7373b = bleMac;
        this.c = productInfo;
        this.f7374d = str;
        this.f7375e = sn;
    }

    @Override // p008a9.c
    public final String a() {
        return this.f7373b;
    }

    @Override // p008a9.c
    public final String b() {
        return this.f7374d;
    }

    @Override // p008a9.c
    public final String c() {
        return this.f7372a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return h.b(this.f7372a, bVar.f7372a) && h.b(this.f7373b, bVar.f7373b) && h.b(this.c, bVar.c) && h.b(this.f7374d, bVar.f7374d) && h.b(this.f7375e, bVar.f7375e);
    }

    @Override // p008a9.c
    public final g f() {
        return this.c;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + o.d(this.f7372a.hashCode() * 31, 31, this.f7373b)) * 31;
        String str = this.f7374d;
        return this.f7375e.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbO = d.o("Ipc(name=", this.f7372a, ", bleMac=", this.f7373b, ", productInfo=");
        sbO.append(this.c);
        sbO.append(", localIcon=");
        sbO.append(this.f7374d);
        sbO.append(", sn=");
        return d1.p(this.f7375e, ")", sbO);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        h.g(dest, "dest");
        dest.writeString(this.f7372a);
        dest.writeString(this.f7373b);
        this.c.writeToParcel(dest, i3);
        dest.writeString(this.f7374d);
        dest.writeString(this.f7375e);
    }
}
