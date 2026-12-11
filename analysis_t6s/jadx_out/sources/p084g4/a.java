package p084g4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.text.o;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.D;
import com.jieli.jl_rcsp.BuildConfig;
import java.util.Arrays;
import p044d4.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements b {
    public static final Parcelable.Creator<a> CREATOR = new p059e4.a(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30479b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f30483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f30484h;

    public a(int i3, String str, String str2, int i10, int i11, int i12, int i13, byte[] bArr) {
        this.f30478a = i3;
        this.f30479b = str;
        this.c = str2;
        this.f30480d = i10;
        this.f30481e = i11;
        this.f30482f = i12;
        this.f30483g = i13;
        this.f30484h = bArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p044d4.b
    public final void e(D d10) {
        d10.a(this.f30478a, this.f30484h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f30478a == aVar.f30478a && this.f30479b.equals(aVar.f30479b) && this.c.equals(aVar.c) && this.f30480d == aVar.f30480d && this.f30481e == aVar.f30481e && this.f30482f == aVar.f30482f && this.f30483g == aVar.f30483g && Arrays.equals(this.f30484h, aVar.f30484h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f30484h) + ((((((((o.d(o.d((BuildConfig.VERSION_CODE + this.f30478a) * 31, 31, this.f30479b), 31, this.c) + this.f30480d) * 31) + this.f30481e) * 31) + this.f30482f) * 31) + this.f30483g) * 31);
    }

    public final String toString() {
        String str = this.f30479b;
        int iB = AbstractC1141j.b(32, str);
        String str2 = this.c;
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(iB, str2));
        sb2.append("Picture: mimeType=");
        sb2.append(str);
        sb2.append(", description=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f30478a);
        parcel.writeString(this.f30479b);
        parcel.writeString(this.c);
        parcel.writeInt(this.f30480d);
        parcel.writeInt(this.f30481e);
        parcel.writeInt(this.f30482f);
        parcel.writeInt(this.f30483g);
        parcel.writeByteArray(this.f30484h);
    }

    public a(Parcel parcel) {
        this.f30478a = parcel.readInt();
        String string = parcel.readString();
        int i3 = G.f575a;
        this.f30479b = string;
        this.c = parcel.readString();
        this.f30480d = parcel.readInt();
        this.f30481e = parcel.readInt();
        this.f30482f = parcel.readInt();
        this.f30483g = parcel.readInt();
        this.f30484h = parcel.createByteArray();
    }
}
