package p124j4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.text.o;
import com.jieli.jl_rcsp.BuildConfig;
import java.util.Arrays;
import p044d4.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements b {
    public static final Parcelable.Creator<a> CREATOR = new p059e4.a(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f33434b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33435d;

    public a(int i3, byte[] bArr, String str, int i10) {
        this.f33433a = str;
        this.f33434b = bArr;
        this.c = i3;
        this.f33435d = i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f33433a.equals(aVar.f33433a) && Arrays.equals(this.f33434b, aVar.f33434b) && this.c == aVar.c && this.f33435d == aVar.f33435d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f33434b) + o.d(BuildConfig.VERSION_CODE, 31, this.f33433a)) * 31) + this.c) * 31) + this.f33435d;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f33433a);
        return strValueOf.length() != 0 ? "mdta: key=".concat(strValueOf) : new String("mdta: key=");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f33433a);
        parcel.writeByteArray(this.f33434b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f33435d);
    }

    public a(Parcel parcel) {
        String string = parcel.readString();
        int i3 = G.f575a;
        this.f33433a = string;
        this.f33434b = parcel.createByteArray();
        this.c = parcel.readInt();
        this.f33435d = parcel.readInt();
    }
}
