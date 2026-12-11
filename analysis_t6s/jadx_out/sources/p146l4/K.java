package p146l4;

import C4.AbstractC0166a;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.C1155y;
import com.jieli.jl_rcsp.BuildConfig;
import java.util.Arrays;
import p134k4.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class K implements Parcelable {
    public static final Parcelable.Creator<K> CREATOR = new f(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1155y[] f35555b;
    public int c;

    public K(C1155y... c1155yArr) {
        AbstractC0166a.i(c1155yArr.length > 0);
        this.f35555b = c1155yArr;
        this.f35554a = c1155yArr.length;
        String str = c1155yArr[0].c;
        str = (str == null || str.equals("und")) ? "" : str;
        int i3 = c1155yArr[0].f20964e | 16384;
        for (int i10 = 1; i10 < c1155yArr.length; i10++) {
            String str2 = c1155yArr[i10].c;
            if (!str.equals((str2 == null || str2.equals("und")) ? "" : str2)) {
                a(i10, "languages", c1155yArr[0].c, c1155yArr[i10].c);
                return;
            } else {
                if (i3 != (c1155yArr[i10].f20964e | 16384)) {
                    a(i10, "role flags", Integer.toBinaryString(c1155yArr[0].f20964e), Integer.toBinaryString(c1155yArr[i10].f20964e));
                    return;
                }
            }
        }
    }

    public static void a(int i3, String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(AbstractC1141j.b(str.length() + 78, str2), str3));
        sb2.append("Different ");
        sb2.append(str);
        sb2.append(" combined in one TrackGroup: '");
        sb2.append(str2);
        sb2.append("' (track 0) and '");
        sb2.append(str3);
        sb2.append("' (track ");
        sb2.append(i3);
        sb2.append(")");
        AbstractC0166a.l("TrackGroup", "", new IllegalStateException(sb2.toString()));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && K.class == obj.getClass()) {
            K k = (K) obj;
            if (this.f35554a == k.f35554a && Arrays.equals(this.f35555b, k.f35555b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.c == 0) {
            this.c = BuildConfig.VERSION_CODE + Arrays.hashCode(this.f35555b);
        }
        return this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int i10 = this.f35554a;
        parcel.writeInt(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            parcel.writeParcelable(this.f35555b[i11], 0);
        }
    }

    public K(Parcel parcel) {
        int i3 = parcel.readInt();
        this.f35554a = i3;
        this.f35555b = new C1155y[i3];
        for (int i10 = 0; i10 < this.f35554a; i10++) {
            this.f35555b[i10] = (C1155y) parcel.readParcelable(C1155y.class.getClassLoader());
        }
    }
}
