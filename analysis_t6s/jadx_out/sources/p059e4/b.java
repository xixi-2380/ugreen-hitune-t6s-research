package p059e4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.AbstractC1141j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements p044d4.b {
    public static final Parcelable.Creator<b> CREATOR = new a(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30201b;

    public b(int i3, String str) {
        this.f30200a = i3;
        this.f30201b = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String str = this.f30201b;
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(33, str));
        sb2.append("Ait(controlCode=");
        sb2.append(this.f30200a);
        sb2.append(",url=");
        sb2.append(str);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f30201b);
        parcel.writeInt(this.f30200a);
    }
}
