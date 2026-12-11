package p111i4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.text.o;
import com.google.android.exoplayer2.AbstractC1141j;
import com.jieli.jl_rcsp.BuildConfig;
import java.util.Arrays;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends i {
    public static final Parcelable.Creator<f> CREATOR = new a(15);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31063b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f31065e;

    public f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f31063b = str;
        this.c = str2;
        this.f31064d = str3;
        this.f31065e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (G.a(this.f31063b, fVar.f31063b) && G.a(this.c, fVar.c) && G.a(this.f31064d, fVar.f31064d) && Arrays.equals(this.f31065e, fVar.f31065e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f31063b;
        int iHashCode = (BuildConfig.VERSION_CODE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f31064d;
        return Arrays.hashCode(this.f31065e) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // p111i4.i
    public final String toString() {
        String str = this.f31067a;
        int iB = AbstractC1141j.b(36, str);
        String str2 = this.f31063b;
        int iB2 = AbstractC1141j.b(iB, str2);
        String str3 = this.c;
        int iB3 = AbstractC1141j.b(iB2, str3);
        String str4 = this.f31064d;
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(iB3, str4));
        sb2.append(str);
        sb2.append(": mimeType=");
        sb2.append(str2);
        sb2.append(", filename=");
        return o.u(sb2, str3, ", description=", str4);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f31063b);
        parcel.writeString(this.c);
        parcel.writeString(this.f31064d);
        parcel.writeByteArray(this.f31065e);
    }

    public f(Parcel parcel) {
        super("GEOB");
        String string = parcel.readString();
        int i3 = G.f575a;
        this.f31063b = string;
        this.c = parcel.readString();
        this.f31064d = parcel.readString();
        this.f31065e = parcel.createByteArray();
    }
}
