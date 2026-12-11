package p096h4;

import C4.AbstractC0166a;
import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.exoplayer2.AbstractC1141j;
import com.jieli.jl_rcsp.BuildConfig;
import java.util.List;
import java.util.Map;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements p044d4.b {
    public static final Parcelable.Creator<b> CREATOR = new a(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30790b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f30791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30793f;

    public b(String str, String str2, String str3, int i3, int i10, boolean z10) {
        AbstractC0166a.e(i10 == -1 || i10 > 0);
        this.f30789a = i3;
        this.f30790b = str;
        this.c = str2;
        this.f30791d = str3;
        this.f30792e = z10;
        this.f30793f = i10;
    }

    public static b a(Map map) {
        boolean z10;
        int i3;
        String str;
        String str2;
        boolean zEquals;
        int i10;
        List list = (List) map.get("icy-br");
        boolean z11 = true;
        int i11 = -1;
        if (list != null) {
            String str3 = (String) list.get(0);
            try {
                i10 = Integer.parseInt(str3) * 1000;
                if (i10 > 0) {
                    z10 = true;
                } else {
                    try {
                        String strValueOf = String.valueOf(str3);
                        Log.w("IcyHeaders", strValueOf.length() != 0 ? "Invalid bitrate: ".concat(strValueOf) : new String("Invalid bitrate: "));
                        z10 = false;
                        i10 = -1;
                    } catch (NumberFormatException unused) {
                        String strValueOf2 = String.valueOf(str3);
                        Log.w("IcyHeaders", strValueOf2.length() != 0 ? "Invalid bitrate header: ".concat(strValueOf2) : new String("Invalid bitrate header: "));
                        z10 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i10 = -1;
            }
            i3 = i10;
        } else {
            z10 = false;
            i3 = -1;
        }
        List list2 = (List) map.get("icy-genre");
        String str4 = null;
        if (list2 != null) {
            str4 = (String) list2.get(0);
            z10 = true;
        }
        List list3 = (List) map.get("icy-name");
        if (list3 != null) {
            str = (String) list3.get(0);
            z10 = true;
        } else {
            str = str4;
        }
        List list4 = (List) map.get("icy-url");
        if (list4 != null) {
            str2 = (String) list4.get(0);
            z10 = true;
        } else {
            str2 = str4;
        }
        List list5 = (List) map.get("icy-pub");
        if (list5 != null) {
            zEquals = ((String) list5.get(0)).equals("1");
            z10 = true;
        } else {
            zEquals = false;
        }
        List list6 = (List) map.get("icy-metaint");
        if (list6 != null) {
            String str5 = (String) list6.get(0);
            try {
                int i12 = Integer.parseInt(str5);
                if (i12 > 0) {
                    i11 = i12;
                } else {
                    try {
                        String strValueOf3 = String.valueOf(str5);
                        Log.w("IcyHeaders", strValueOf3.length() != 0 ? "Invalid metadata interval: ".concat(strValueOf3) : new String("Invalid metadata interval: "));
                        z11 = z10;
                    } catch (NumberFormatException unused3) {
                        i11 = i12;
                        String strValueOf4 = String.valueOf(str5);
                        Log.w("IcyHeaders", strValueOf4.length() != 0 ? "Invalid metadata interval: ".concat(strValueOf4) : new String("Invalid metadata interval: "));
                    }
                }
                z10 = z11;
            } catch (NumberFormatException unused4) {
            }
        }
        return z10 ? new b(str4, str, str2, i3, i11, zEquals) : null;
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
            if (this.f30789a == bVar.f30789a && G.a(this.f30790b, bVar.f30790b) && G.a(this.c, bVar.c) && G.a(this.f30791d, bVar.f30791d) && this.f30792e == bVar.f30792e && this.f30793f == bVar.f30793f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = (BuildConfig.VERSION_CODE + this.f30789a) * 31;
        String str = this.f30790b;
        int iHashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f30791d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f30792e ? 1 : 0)) * 31) + this.f30793f;
    }

    public final String toString() {
        String str = this.c;
        int iB = AbstractC1141j.b(80, str);
        String str2 = this.f30790b;
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(iB, str2));
        sb2.append("IcyHeaders: name=\"");
        sb2.append(str);
        sb2.append("\", genre=\"");
        sb2.append(str2);
        sb2.append("\", bitrate=");
        sb2.append(this.f30789a);
        sb2.append(", metadataInterval=");
        sb2.append(this.f30793f);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f30789a);
        parcel.writeString(this.f30790b);
        parcel.writeString(this.c);
        parcel.writeString(this.f30791d);
        int i10 = G.f575a;
        parcel.writeInt(this.f30792e ? 1 : 0);
        parcel.writeInt(this.f30793f);
    }

    public b(Parcel parcel) {
        this.f30789a = parcel.readInt();
        this.f30790b = parcel.readString();
        this.c = parcel.readString();
        this.f30791d = parcel.readString();
        int i3 = G.f575a;
        this.f30792e = parcel.readInt() != 0;
        this.f30793f = parcel.readInt();
    }
}
