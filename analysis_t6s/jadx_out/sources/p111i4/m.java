package p111i4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.text.o;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.D;
import com.jieli.jl_rcsp.BuildConfig;
import java.util.ArrayList;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends i {
    public static final Parcelable.Creator<m> CREATOR = new a(19);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31075b;
    public final String c;

    public m(String str, String str2, String str3) {
        super(str);
        this.f31075b = str2;
        this.c = str3;
    }

    public static ArrayList a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    @Override // p044d4.b
    public final void e(D d10) {
        byte b10;
        String str = this.f31067a;
        str.getClass();
        switch (str) {
            case "TAL":
                b10 = 0;
                break;
            case "TCM":
                b10 = 1;
                break;
            case "TDA":
                b10 = 2;
                break;
            case "TP1":
                b10 = 3;
                break;
            case "TP2":
                b10 = 4;
                break;
            case "TP3":
                b10 = 5;
                break;
            case "TRK":
                b10 = 6;
                break;
            case "TT2":
                b10 = 7;
                break;
            case "TXT":
                b10 = 8;
                break;
            case "TYE":
                b10 = 9;
                break;
            case "TALB":
                b10 = 10;
                break;
            case "TCOM":
                b10 = 11;
                break;
            case "TDAT":
                b10 = 12;
                break;
            case "TDRC":
                b10 = 13;
                break;
            case "TDRL":
                b10 = 14;
                break;
            case "TEXT":
                b10 = 15;
                break;
            case "TIT2":
                b10 = 16;
                break;
            case "TPE1":
                b10 = 17;
                break;
            case "TPE2":
                b10 = 18;
                break;
            case "TPE3":
                b10 = 19;
                break;
            case "TRCK":
                b10 = 20;
                break;
            case "TYER":
                b10 = 21;
                break;
            default:
                b10 = -1;
                break;
        }
        String str2 = this.c;
        try {
            switch (b10) {
                case 0:
                case 10:
                    d10.c = str2;
                    break;
                case 1:
                case 11:
                    d10.f20608q = str2;
                    break;
                case 2:
                case 12:
                    int i3 = Integer.parseInt(str2.substring(2, 4));
                    int i10 = Integer.parseInt(str2.substring(0, 2));
                    d10.k = Integer.valueOf(i3);
                    d10.f20603l = Integer.valueOf(i10);
                    break;
                case 3:
                case 17:
                    d10.f20596b = str2;
                    break;
                case 4:
                case 18:
                    d10.f20597d = str2;
                    break;
                case 5:
                case 19:
                    d10.f20609r = str2;
                    break;
                case 6:
                case 20:
                    int i11 = G.f575a;
                    String[] strArrSplit = str2.split("/", -1);
                    int i12 = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    d10.f20601h = Integer.valueOf(i12);
                    d10.f20602i = numValueOf;
                    break;
                case 7:
                case 16:
                    d10.f20595a = str2;
                    break;
                case 8:
                case 15:
                    d10.f20607p = str2;
                    break;
                case 9:
                case 21:
                    d10.j = Integer.valueOf(Integer.parseInt(str2));
                    break;
                case 13:
                    ArrayList arrayListA = a(str2);
                    int size = arrayListA.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                d10.f20603l = (Integer) arrayListA.get(2);
                            }
                        }
                        d10.k = (Integer) arrayListA.get(1);
                    }
                    d10.j = (Integer) arrayListA.get(0);
                    break;
                case 14:
                    ArrayList arrayListA2 = a(str2);
                    int size2 = arrayListA2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                d10.f20606o = (Integer) arrayListA2.get(2);
                            }
                        }
                        d10.f20605n = (Integer) arrayListA2.get(1);
                    }
                    d10.f20604m = (Integer) arrayListA2.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (G.a(this.f31067a, mVar.f31067a) && G.a(this.f31075b, mVar.f31075b) && G.a(this.c, mVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iD = o.d(BuildConfig.VERSION_CODE, 31, this.f31067a);
        String str = this.f31075b;
        int iHashCode = (iD + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p111i4.i
    public final String toString() {
        String str = this.f31067a;
        int iB = AbstractC1141j.b(22, str);
        String str2 = this.f31075b;
        int iB2 = AbstractC1141j.b(iB, str2);
        String str3 = this.c;
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(iB2, str3));
        sb2.append(str);
        sb2.append(": description=");
        sb2.append(str2);
        sb2.append(": value=");
        sb2.append(str3);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f31067a);
        parcel.writeString(this.f31075b);
        parcel.writeString(this.c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m(Parcel parcel) {
        String string = parcel.readString();
        int i3 = G.f575a;
        super(string);
        this.f31075b = parcel.readString();
        this.c = parcel.readString();
    }
}
