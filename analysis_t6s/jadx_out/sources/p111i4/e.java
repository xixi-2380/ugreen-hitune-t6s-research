package p111i4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.AbstractC1141j;
import com.jieli.jl_rcsp.BuildConfig;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends i {
    public static final Parcelable.Creator<e> CREATOR = new a(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31061b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31062d;

    public e(String str, String str2, String str3) {
        super("COMM");
        this.f31061b = str;
        this.c = str2;
        this.f31062d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (G.a(this.c, eVar.c) && G.a(this.f31061b, eVar.f31061b) && G.a(this.f31062d, eVar.f31062d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f31061b;
        int iHashCode = (BuildConfig.VERSION_CODE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f31062d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p111i4.i
    public final String toString() {
        String str = this.f31067a;
        int iB = AbstractC1141j.b(25, str);
        String str2 = this.f31061b;
        int iB2 = AbstractC1141j.b(iB, str2);
        String str3 = this.c;
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(iB2, str3));
        sb2.append(str);
        sb2.append(": language=");
        sb2.append(str2);
        sb2.append(", description=");
        sb2.append(str3);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f31067a);
        parcel.writeString(this.f31061b);
        parcel.writeString(this.f31062d);
    }

    public e(Parcel parcel) {
        super("COMM");
        String string = parcel.readString();
        int i3 = G.f575a;
        this.f31061b = string;
        this.c = parcel.readString();
        this.f31062d = parcel.readString();
    }
}
