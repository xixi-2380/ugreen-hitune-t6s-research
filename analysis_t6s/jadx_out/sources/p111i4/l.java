package p111i4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.AbstractC1141j;
import com.jieli.jl_rcsp.BuildConfig;
import java.util.Arrays;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends i {
    public static final Parcelable.Creator<l> CREATOR = new a(18);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31074b;
    public final byte[] c;

    public l(String str, byte[] bArr) {
        super("PRIV");
        this.f31074b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (G.a(this.f31074b, lVar.f31074b) && Arrays.equals(this.c, lVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f31074b;
        return Arrays.hashCode(this.c) + ((BuildConfig.VERSION_CODE + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // p111i4.i
    public final String toString() {
        String str = this.f31067a;
        int iB = AbstractC1141j.b(8, str);
        String str2 = this.f31074b;
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(iB, str2));
        sb2.append(str);
        sb2.append(": owner=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f31074b);
        parcel.writeByteArray(this.c);
    }

    public l(Parcel parcel) {
        super("PRIV");
        String string = parcel.readString();
        int i3 = G.f575a;
        this.f31074b = string;
        this.c = parcel.createByteArray();
    }
}
