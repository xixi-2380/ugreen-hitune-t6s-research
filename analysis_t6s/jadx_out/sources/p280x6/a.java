package p280x6;

import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import p134k4.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new f(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38419b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f38420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ParcelUuid f38421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ParcelUuid f38422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ParcelUuid f38423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ParcelUuid f38424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ParcelUuid f38425i;
    public final byte[] j;
    public final byte[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f38426l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final byte[] f38427m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final byte[] f38428n;

    public a(String str, String str2, ParcelUuid parcelUuid, ParcelUuid parcelUuid2, ParcelUuid parcelUuid3, ParcelUuid parcelUuid4, ParcelUuid parcelUuid5, byte[] bArr, byte[] bArr2, int i3, byte[] bArr3, byte[] bArr4, int i10, byte[] bArr5) {
        this.f38418a = str;
        this.f38421e = parcelUuid;
        this.f38422f = parcelUuid2;
        this.f38423g = parcelUuid3;
        this.f38424h = parcelUuid4;
        this.f38419b = str2;
        this.f38425i = parcelUuid5;
        this.j = bArr;
        this.k = bArr2;
        this.f38426l = i3;
        this.f38427m = bArr3;
        this.f38428n = bArr4;
        this.c = i10;
        this.f38420d = bArr5;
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
            if (Objects.equals(this.f38418a, aVar.f38418a) && Objects.equals(this.f38419b, aVar.f38419b) && this.f38426l == aVar.f38426l && Objects.deepEquals(this.f38427m, aVar.f38427m) && Objects.deepEquals(this.f38428n, aVar.f38428n) && Objects.equals(this.f38425i, aVar.f38425i) && Objects.deepEquals(this.j, aVar.j) && Objects.deepEquals(this.k, aVar.k) && Objects.equals(this.f38421e, aVar.f38421e) && Objects.equals(this.f38422f, aVar.f38422f) && Objects.equals(this.f38423g, aVar.f38423g) && Objects.equals(this.f38424h, aVar.f38424h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f38418a, this.f38419b, Integer.valueOf(this.f38426l), Integer.valueOf(Arrays.hashCode(this.f38427m)), Integer.valueOf(Arrays.hashCode(this.f38428n)), this.f38425i, Integer.valueOf(Arrays.hashCode(this.j)), Integer.valueOf(Arrays.hashCode(this.k)), this.f38421e, this.f38422f, this.f38423g, this.f38424h);
    }

    public final String toString() {
        return "BluetoothLeScanFilter [mDeviceName=" + this.f38418a + ", mDeviceAddress=" + p058e3.a.j(this.f38419b) + ", mUuid=" + this.f38421e + ", mUuidMask=" + this.f38422f + ", mServiceSolicitationUuid=" + this.f38423g + ", mServiceSolicitationUuidMask=" + this.f38424h + ", mServiceDataUuid=" + Objects.toString(this.f38425i) + ", mServiceData=" + Arrays.toString(this.j) + ", mServiceDataMask=" + Arrays.toString(this.k) + ", mManufacturerId=" + this.f38426l + ", mManufacturerData=" + Arrays.toString(this.f38427m) + ", mManufacturerDataMask=" + Arrays.toString(this.f38428n) + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        String str = this.f38418a;
        parcel.writeInt(str == null ? 0 : 1);
        if (str != null) {
            parcel.writeString(str);
        }
        String str2 = this.f38419b;
        parcel.writeInt(str2 == null ? 0 : 1);
        if (str2 != null) {
            parcel.writeString(str2);
        }
        ParcelUuid parcelUuid = this.f38421e;
        parcel.writeInt(parcelUuid == null ? 0 : 1);
        if (parcelUuid != null) {
            parcel.writeParcelable(parcelUuid, i3);
            ParcelUuid parcelUuid2 = this.f38422f;
            parcel.writeInt(parcelUuid2 == null ? 0 : 1);
            if (parcelUuid2 != null) {
                parcel.writeParcelable(parcelUuid2, i3);
            }
        }
        ParcelUuid parcelUuid3 = this.f38423g;
        parcel.writeInt(parcelUuid3 == null ? 0 : 1);
        if (parcelUuid3 != null) {
            parcel.writeParcelable(parcelUuid3, i3);
            ParcelUuid parcelUuid4 = this.f38424h;
            parcel.writeInt(parcelUuid4 == null ? 0 : 1);
            if (parcelUuid4 != null) {
                parcel.writeParcelable(parcelUuid4, i3);
            }
        }
        ParcelUuid parcelUuid5 = this.f38425i;
        parcel.writeInt(parcelUuid5 == null ? 0 : 1);
        if (parcelUuid5 != null) {
            parcel.writeParcelable(parcelUuid5, i3);
            byte[] bArr = this.j;
            parcel.writeInt(bArr == null ? 0 : 1);
            if (bArr != null) {
                parcel.writeInt(bArr.length);
                parcel.writeByteArray(bArr);
                byte[] bArr2 = this.k;
                parcel.writeInt(bArr2 == null ? 0 : 1);
                if (bArr2 != null) {
                    parcel.writeInt(bArr2.length);
                    parcel.writeByteArray(bArr2);
                }
            }
        }
        parcel.writeInt(this.f38426l);
        byte[] bArr3 = this.f38427m;
        parcel.writeInt(bArr3 == null ? 0 : 1);
        if (bArr3 != null) {
            parcel.writeInt(bArr3.length);
            parcel.writeByteArray(bArr3);
            byte[] bArr4 = this.f38428n;
            parcel.writeInt(bArr4 == null ? 0 : 1);
            if (bArr4 != null) {
                parcel.writeInt(bArr4.length);
                parcel.writeByteArray(bArr4);
            }
        }
        if (str2 != null) {
            parcel.writeInt(this.c);
            byte[] bArr5 = this.f38420d;
            parcel.writeInt(bArr5 == null ? 0 : 1);
            if (bArr5 != null) {
                parcel.writeByteArray(bArr5);
            }
        }
    }
}
