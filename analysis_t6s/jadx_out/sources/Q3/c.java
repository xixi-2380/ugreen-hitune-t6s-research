package Q3;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.text.o;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new b(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UUID f4194b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f4196e;

    public c(UUID uuid, String str, String str2, byte[] bArr) {
        uuid.getClass();
        this.f4194b = uuid;
        this.c = str;
        str2.getClass();
        this.f4195d = str2;
        this.f4196e = bArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        c cVar = (c) obj;
        return G.a(this.c, cVar.c) && G.a(this.f4195d, cVar.f4195d) && G.a(this.f4194b, cVar.f4194b) && Arrays.equals(this.f4196e, cVar.f4196e);
    }

    public final int hashCode() {
        if (this.f4193a == 0) {
            int iHashCode = this.f4194b.hashCode() * 31;
            String str = this.c;
            this.f4193a = Arrays.hashCode(this.f4196e) + o.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f4195d);
        }
        return this.f4193a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        UUID uuid = this.f4194b;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.c);
        parcel.writeString(this.f4195d);
        parcel.writeByteArray(this.f4196e);
    }

    public c(Parcel parcel) {
        this.f4194b = new UUID(parcel.readLong(), parcel.readLong());
        this.c = parcel.readString();
        String string = parcel.readString();
        int i3 = G.f575a;
        this.f4195d = string;
        this.f4196e = parcel.createByteArray();
    }
}
