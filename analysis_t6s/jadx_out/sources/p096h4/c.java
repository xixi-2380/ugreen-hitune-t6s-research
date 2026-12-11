package p096h4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.google.android.exoplayer2.D;
import java.util.Arrays;
import p044d4.b;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements b {
    public static final Parcelable.Creator<c> CREATOR = new a(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f30794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30795b;
    public final String c;

    public c(String str, String str2, byte[] bArr) {
        this.f30794a = bArr;
        this.f30795b = str;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p044d4.b
    public final void e(D d10) {
        String str = this.f30795b;
        if (str != null) {
            d10.f20595a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f30794a, ((c) obj).f30794a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f30794a);
    }

    public final String toString() {
        return o.p(d.o("ICY: title=\"", this.f30795b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.f30794a.length, "\"");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByteArray(this.f30794a);
        parcel.writeString(this.f30795b);
        parcel.writeString(this.c);
    }

    public c(Parcel parcel) {
        byte[] bArrCreateByteArray = parcel.createByteArray();
        bArrCreateByteArray.getClass();
        this.f30794a = bArrCreateByteArray;
        this.f30795b = parcel.readString();
        this.c = parcel.readString();
    }
}
