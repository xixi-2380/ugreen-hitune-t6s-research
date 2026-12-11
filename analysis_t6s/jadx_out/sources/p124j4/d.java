package p124j4;

import C4.AbstractC0166a;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p044d4.b;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements b {
    public static final Parcelable.Creator<d> CREATOR = new a(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f33442a;

    public d(ArrayList arrayList) {
        this.f33442a = arrayList;
        boolean z10 = false;
        if (!arrayList.isEmpty()) {
            long j = ((c) arrayList.get(0)).f33441b;
            for (int i3 = 1; i3 < arrayList.size(); i3++) {
                if (((c) arrayList.get(i3)).f33440a < j) {
                    z10 = true;
                    break;
                }
                j = ((c) arrayList.get(i3)).f33441b;
            }
        }
        AbstractC0166a.e(!z10);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        return this.f33442a.equals(((d) obj).f33442a);
    }

    public final int hashCode() {
        return this.f33442a.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f33442a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 21);
        sb2.append("SlowMotion: segments=");
        sb2.append(strValueOf);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeList(this.f33442a);
    }
}
