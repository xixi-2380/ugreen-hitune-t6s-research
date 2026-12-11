package p124j4;

import C4.AbstractC0166a;
import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.text.o;
import java.util.Arrays;
import java.util.Locale;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f33441b;
    public final int c;

    public c(long j, long j2, int i3) {
        AbstractC0166a.e(j < j2);
        this.f33440a = j;
        this.f33441b = j2;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f33440a == cVar.f33440a && this.f33441b == cVar.f33441b && this.c == cVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f33440a), Long.valueOf(this.f33441b), Integer.valueOf(this.c)});
    }

    public final String toString() {
        int i3 = G.f575a;
        Locale locale = Locale.US;
        StringBuilder sbV = o.v(this.f33440a, "Segment: startTimeMs=", ", endTimeMs=");
        sbV.append(this.f33441b);
        sbV.append(", speedDivisor=");
        sbV.append(this.c);
        return sbV.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f33440a);
        parcel.writeLong(this.f33441b);
        parcel.writeInt(this.c);
    }
}
