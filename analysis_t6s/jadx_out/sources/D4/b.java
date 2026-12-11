package D4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.BuildConfig;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new B8.a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f820b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f822e;

    public b(int i3, int i10, int i11, byte[] bArr) {
        this.f819a = i3;
        this.f820b = i10;
        this.c = i11;
        this.f821d = bArr;
    }

    public static int a(int i3) {
        if (i3 == 1) {
            return 1;
        }
        if (i3 != 9) {
            return (i3 == 4 || i3 == 5 || i3 == 6 || i3 == 7) ? 2 : -1;
        }
        return 6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f819a == bVar.f819a && this.f820b == bVar.f820b && this.c == bVar.c && Arrays.equals(this.f821d, bVar.f821d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f822e == 0) {
            this.f822e = Arrays.hashCode(this.f821d) + ((((((BuildConfig.VERSION_CODE + this.f819a) * 31) + this.f820b) * 31) + this.c) * 31);
        }
        return this.f822e;
    }

    public final String toString() {
        boolean z10 = this.f821d != null;
        StringBuilder sb2 = new StringBuilder(55);
        sb2.append("ColorInfo(");
        sb2.append(this.f819a);
        sb2.append(", ");
        sb2.append(this.f820b);
        sb2.append(", ");
        sb2.append(this.c);
        sb2.append(", ");
        sb2.append(z10);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f819a);
        parcel.writeInt(this.f820b);
        parcel.writeInt(this.c);
        byte[] bArr = this.f821d;
        int i10 = bArr != null ? 1 : 0;
        int i11 = G.f575a;
        parcel.writeInt(i10);
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }

    public b(Parcel parcel) {
        this.f819a = parcel.readInt();
        this.f820b = parcel.readInt();
        this.c = parcel.readInt();
        int i3 = G.f575a;
        this.f821d = parcel.readInt() != 0 ? parcel.createByteArray() : null;
    }
}
