package p084g4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.text.o;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.D;
import com.jieli.jl_rcsp.BuildConfig;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements p044d4.b {
    public static final Parcelable.Creator<b> CREATOR = new a(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30486b;

    public b(String str, String str2) {
        this.f30485a = str;
        this.f30486b = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p044d4.b
    public final void e(D d10) {
        String str = this.f30485a;
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case 62359119:
                if (str.equals("ALBUM")) {
                    b10 = 0;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    b10 = 1;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    b10 = 2;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    b10 = 3;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    b10 = 4;
                }
                break;
        }
        String str2 = this.f30486b;
        switch (b10) {
            case 0:
                d10.c = str2;
                break;
            case 1:
                d10.f20595a = str2;
                break;
            case 2:
                d10.f20598e = str2;
                break;
            case 3:
                d10.f20597d = str2;
                break;
            case 4:
                d10.f20596b = str2;
                break;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f30485a.equals(bVar.f30485a) && this.f30486b.equals(bVar.f30486b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f30486b.hashCode() + o.d(BuildConfig.VERSION_CODE, 31, this.f30485a);
    }

    public final String toString() {
        String str = this.f30485a;
        int iB = AbstractC1141j.b(5, str);
        String str2 = this.f30486b;
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(iB, str2));
        sb2.append("VC: ");
        sb2.append(str);
        sb2.append("=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f30485a);
        parcel.writeString(this.f30486b);
    }

    public b(Parcel parcel) {
        String string = parcel.readString();
        int i3 = G.f575a;
        this.f30485a = string;
        this.f30486b = parcel.readString();
    }
}
