package p111i4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.text.o;
import com.google.android.exoplayer2.AbstractC1141j;
import com.jieli.jl_rcsp.BuildConfig;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends i {
    public static final Parcelable.Creator<n> CREATOR = new a(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31076b;
    public final String c;

    public n(String str, String str2, String str3) {
        super(str);
        this.f31076b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (this.f31067a.equals(nVar.f31067a) && G.a(this.f31076b, nVar.f31076b) && G.a(this.c, nVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iD = o.d(BuildConfig.VERSION_CODE, 31, this.f31067a);
        String str = this.f31076b;
        int iHashCode = (iD + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p111i4.i
    public final String toString() {
        String str = this.f31067a;
        int iB = AbstractC1141j.b(6, str);
        String str2 = this.c;
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(iB, str2));
        sb2.append(str);
        sb2.append(": url=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f31067a);
        parcel.writeString(this.f31076b);
        parcel.writeString(this.c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public n(Parcel parcel) {
        String string = parcel.readString();
        int i3 = G.f575a;
        super(string);
        this.f31076b = parcel.readString();
        this.c = parcel.readString();
    }
}
