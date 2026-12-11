package p126j6;

import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import e6.b;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33447b;
    public final ParcelUuid c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ParcelUuid f33448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ParcelUuid f33449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ParcelUuid f33450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ParcelUuid f33451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f33452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f33453i;
    public final int j;
    public final byte[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final byte[] f33454l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f33445m = new a(null, null, null, null, null, null, null, null, null, -1, null, null);
    public static final Parcelable.Creator<a> CREATOR = new p059e4.a(26);

    public a(String str, String str2, ParcelUuid parcelUuid, ParcelUuid parcelUuid2, ParcelUuid parcelUuid3, ParcelUuid parcelUuid4, ParcelUuid parcelUuid5, byte[] bArr, byte[] bArr2, int i3, byte[] bArr3, byte[] bArr4) {
        this.f33446a = str;
        this.c = parcelUuid;
        this.f33448d = parcelUuid2;
        this.f33449e = parcelUuid3;
        this.f33450f = parcelUuid4;
        this.f33447b = str2;
        this.f33451g = parcelUuid5;
        this.f33452h = bArr;
        this.f33453i = bArr2;
        this.j = i3;
        this.k = bArr3;
        this.f33454l = bArr4;
    }

    public static boolean a(byte[] bArr, byte[] bArr2) {
        if (bArr != bArr2) {
            return (bArr == null || bArr2 == null || !Arrays.equals(bArr, bArr2)) ? false : true;
        }
        return true;
    }

    public static boolean b(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static boolean c(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr3 == null || bArr3.length < bArr.length) {
            return false;
        }
        if (bArr2 == null) {
            for (int i3 = 0; i3 < bArr.length; i3++) {
                if (bArr3[i3] != bArr[i3]) {
                    return false;
                }
            }
            return true;
        }
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr2[i10];
            if ((bArr3[i10] & b10) != (b10 & bArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public static boolean f(UUID uuid, UUID uuid2, UUID uuid3) {
        if (uuid2 == null) {
            return uuid.equals(uuid3);
        }
        if ((uuid.getLeastSignificantBits() & uuid2.getLeastSignificantBits()) != (uuid3.getLeastSignificantBits() & uuid2.getLeastSignificantBits())) {
            return false;
        }
        return (uuid.getMostSignificantBits() & uuid2.getMostSignificantBits()) == (uuid2.getMostSignificantBits() & uuid3.getMostSignificantBits());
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
            if (b(this.f33446a, aVar.f33446a) && b(this.f33447b, aVar.f33447b) && this.j == aVar.j && a(this.k, aVar.k) && a(this.f33454l, aVar.f33454l) && b(this.f33451g, aVar.f33451g) && a(this.f33452h, aVar.f33452h) && a(this.f33453i, aVar.f33453i) && b(this.c, aVar.c) && b(this.f33448d, aVar.f33448d) && b(this.f33449e, aVar.f33449e) && b(this.f33450f, aVar.f33450f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f33446a, this.f33447b, Integer.valueOf(this.j), Integer.valueOf(Arrays.hashCode(this.k)), Integer.valueOf(Arrays.hashCode(this.f33454l)), this.f33451g, Integer.valueOf(Arrays.hashCode(this.f33452h)), Integer.valueOf(Arrays.hashCode(this.f33453i)), this.c, this.f33448d, this.f33449e, this.f33450f});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BluetoothLeScanFilter [mDeviceName=");
        sb2.append(this.f33446a);
        sb2.append(", ");
        sb2.append(b.c(this.f33447b));
        sb2.append(", mUuid=");
        ParcelUuid parcelUuid = this.c;
        sb2.append(parcelUuid == null ? null : b.d(parcelUuid.getUuid()));
        sb2.append(", mUuidMask=");
        ParcelUuid parcelUuid2 = this.f33448d;
        sb2.append(parcelUuid2 == null ? null : b.d(parcelUuid2.getUuid()));
        sb2.append(", mSolicitedUuid=");
        ParcelUuid parcelUuid3 = this.f33449e;
        sb2.append(parcelUuid3 == null ? null : b.d(parcelUuid3.getUuid()));
        sb2.append(", mSolicitedUuidMask=");
        ParcelUuid parcelUuid4 = this.f33450f;
        sb2.append(parcelUuid4 == null ? null : b.d(parcelUuid4.getUuid()));
        sb2.append(", mServiceDataUuid=");
        ParcelUuid parcelUuid5 = this.f33451g;
        sb2.append(parcelUuid5 != null ? b.d(parcelUuid5.getUuid()) : null);
        sb2.append(", mServiceData=");
        sb2.append(Arrays.toString(this.f33452h));
        sb2.append(", mServiceDataMask=");
        sb2.append(Arrays.toString(this.f33453i));
        sb2.append(", mManufacturerId=");
        sb2.append(this.j);
        sb2.append(", mManufacturerData=");
        sb2.append(Arrays.toString(this.k));
        sb2.append(", mManufacturerDataMask=");
        sb2.append(Arrays.toString(this.f33454l));
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        String str = this.f33446a;
        parcel.writeInt(str == null ? 0 : 1);
        if (str != null) {
            parcel.writeString(str);
        }
        String str2 = this.f33447b;
        parcel.writeInt(str2 == null ? 0 : 1);
        if (str2 != null) {
            parcel.writeString(str2);
        }
        ParcelUuid parcelUuid = this.c;
        parcel.writeInt(parcelUuid == null ? 0 : 1);
        if (parcelUuid != null) {
            parcel.writeParcelable(parcelUuid, i3);
            ParcelUuid parcelUuid2 = this.f33448d;
            parcel.writeInt(parcelUuid2 == null ? 0 : 1);
            if (parcelUuid2 != null) {
                parcel.writeParcelable(parcelUuid2, i3);
            }
        }
        ParcelUuid parcelUuid3 = this.f33449e;
        parcel.writeInt(parcelUuid3 == null ? 0 : 1);
        if (parcelUuid3 != null) {
            parcel.writeParcelable(parcelUuid3, i3);
            ParcelUuid parcelUuid4 = this.f33450f;
            parcel.writeInt(parcelUuid4 == null ? 0 : 1);
            if (parcelUuid4 != null) {
                parcel.writeParcelable(parcelUuid4, i3);
            }
        }
        ParcelUuid parcelUuid5 = this.f33451g;
        parcel.writeInt(parcelUuid5 == null ? 0 : 1);
        if (parcelUuid5 != null) {
            parcel.writeParcelable(parcelUuid5, i3);
            byte[] bArr = this.f33452h;
            parcel.writeInt(bArr == null ? 0 : 1);
            if (bArr != null) {
                parcel.writeInt(bArr.length);
                parcel.writeByteArray(bArr);
                byte[] bArr2 = this.f33453i;
                parcel.writeInt(bArr2 == null ? 0 : 1);
                if (bArr2 != null) {
                    parcel.writeInt(bArr2.length);
                    parcel.writeByteArray(bArr2);
                }
            }
        }
        parcel.writeInt(this.j);
        byte[] bArr3 = this.k;
        parcel.writeInt(bArr3 == null ? 0 : 1);
        if (bArr3 != null) {
            parcel.writeInt(bArr3.length);
            parcel.writeByteArray(bArr3);
            byte[] bArr4 = this.f33454l;
            parcel.writeInt(bArr4 == null ? 0 : 1);
            if (bArr4 != null) {
                parcel.writeInt(bArr4.length);
                parcel.writeByteArray(bArr4);
            }
        }
    }
}
