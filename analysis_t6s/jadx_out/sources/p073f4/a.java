package p073f4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.d1;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.jieli.jl_rcsp.BuildConfig;
import java.util.Arrays;
import p044d4.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements b {
    public static final Parcelable.Creator<a> CREATOR;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1155y f30312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C1155y f30313h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30315b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f30316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f30317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30318f;

    static {
        C1154x c1154x = new C1154x();
        c1154x.k = "application/id3";
        f30312g = new C1155y(c1154x);
        C1154x c1154x2 = new C1154x();
        c1154x2.k = "application/x-scte35";
        f30313h = new C1155y(c1154x2);
        CREATOR = new p059e4.a(4);
    }

    public a(String str, String str2, long j, long j2, byte[] bArr) {
        this.f30314a = str;
        this.f30315b = str2;
        this.c = j;
        this.f30316d = j2;
        this.f30317e = bArr;
    }

    @Override // p044d4.b
    public final C1155y d() {
        String str = this.f30314a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f30313h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f30312g;
            default:
                return null;
        }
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
            if (this.c == aVar.c && this.f30316d == aVar.f30316d && G.a(this.f30314a, aVar.f30314a) && G.a(this.f30315b, aVar.f30315b) && Arrays.equals(this.f30317e, aVar.f30317e)) {
                return true;
            }
        }
        return false;
    }

    @Override // p044d4.b
    public final byte[] h() {
        if (d() != null) {
            return this.f30317e;
        }
        return null;
    }

    public final int hashCode() {
        if (this.f30318f == 0) {
            String str = this.f30314a;
            int iHashCode = (BuildConfig.VERSION_CODE + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f30315b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j = this.c;
            int i3 = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.f30316d;
            this.f30318f = Arrays.hashCode(this.f30317e) + ((i3 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        }
        return this.f30318f;
    }

    public final String toString() {
        String str = this.f30314a;
        int iB = AbstractC1141j.b(79, str);
        String str2 = this.f30315b;
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(iB, str2));
        sb2.append("EMSG: scheme=");
        sb2.append(str);
        sb2.append(", id=");
        sb2.append(this.f30316d);
        d1.C(sb2, ", durationMs=", this.c, ", value=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f30314a);
        parcel.writeString(this.f30315b);
        parcel.writeLong(this.c);
        parcel.writeLong(this.f30316d);
        parcel.writeByteArray(this.f30317e);
    }

    public a(Parcel parcel) {
        String string = parcel.readString();
        int i3 = G.f575a;
        this.f30314a = string;
        this.f30315b = parcel.readString();
        this.c = parcel.readLong();
        this.f30316d = parcel.readLong();
        this.f30317e = parcel.createByteArray();
    }
}
