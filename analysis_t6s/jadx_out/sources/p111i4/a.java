package p111i4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.D;
import com.jieli.jl_rcsp.BuildConfig;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends i {
    public static final Parcelable.Creator<a> CREATOR = new p059e4.a(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31048b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f31050e;

    public a(String str, String str2, int i3, byte[] bArr) {
        super("APIC");
        this.f31048b = str;
        this.c = str2;
        this.f31049d = i3;
        this.f31050e = bArr;
    }

    @Override // p044d4.b
    public final void e(D d10) {
        d10.a(this.f31049d, this.f31050e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f31049d == aVar.f31049d && G.a(this.f31048b, aVar.f31048b) && G.a(this.c, aVar.c) && Arrays.equals(this.f31050e, aVar.f31050e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = (BuildConfig.VERSION_CODE + this.f31049d) * 31;
        String str = this.f31048b;
        int iHashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return Arrays.hashCode(this.f31050e) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // p111i4.i
    public final String toString() {
        String str = this.f31067a;
        int iB = AbstractC1141j.b(25, str);
        String str2 = this.f31048b;
        int iB2 = AbstractC1141j.b(iB, str2);
        String str3 = this.c;
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(iB2, str3));
        sb2.append(str);
        sb2.append(": mimeType=");
        sb2.append(str2);
        sb2.append(", description=");
        sb2.append(str3);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f31048b);
        parcel.writeString(this.c);
        parcel.writeInt(this.f31049d);
        parcel.writeByteArray(this.f31050e);
    }

    public a(Parcel parcel) {
        super("APIC");
        String string = parcel.readString();
        int i3 = G.f575a;
        this.f31048b = string;
        this.c = parcel.readString();
        this.f31049d = parcel.readInt();
        this.f31050e = parcel.createByteArray();
    }
}
