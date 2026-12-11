package Q3;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.AbstractC1137f;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements Comparator, Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c[] f4197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4198b;
    public final String c;

    public d(String str, boolean z10, c... cVarArr) {
        this.c = str;
        cVarArr = z10 ? (c[]) cVarArr.clone() : cVarArr;
        this.f4197a = cVarArr;
        int length = cVarArr.length;
        Arrays.sort(cVarArr, this);
    }

    public final d a(String str) {
        return G.a(this.c, str) ? this : new d(str, false, this.f4197a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        c cVar = (c) obj;
        c cVar2 = (c) obj2;
        UUID uuid = AbstractC1137f.f20783a;
        if (uuid.equals(cVar.f4194b)) {
            return uuid.equals(cVar2.f4194b) ? 0 : 1;
        }
        return cVar.f4194b.compareTo(cVar2.f4194b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (G.a(this.c, dVar.c) && Arrays.equals(this.f4197a, dVar.f4197a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f4198b == 0) {
            String str = this.c;
            this.f4198b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f4197a);
        }
        return this.f4198b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.c);
        parcel.writeTypedArray(this.f4197a, 0);
    }

    public d(Parcel parcel) {
        this.c = parcel.readString();
        c[] cVarArr = (c[]) parcel.createTypedArray(c.CREATOR);
        int i3 = G.f575a;
        this.f4197a = cVarArr;
        int length = cVarArr.length;
    }
}
