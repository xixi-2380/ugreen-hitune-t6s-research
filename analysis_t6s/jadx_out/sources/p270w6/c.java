package p270w6;

import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import p134k4.f;
import p195p6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new f(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f38154a = a.f37125d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38155b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f38156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f38157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ParcelUuid f38158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ParcelUuid f38159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ParcelUuid f38160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ParcelUuid f38161i;
    public final ParcelUuid j;
    public final byte[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final byte[] f38162l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f38163m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final byte[] f38164n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final byte[] f38165o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ParcelUuid[] f38166p;

    public c(String str, String str2, ParcelUuid parcelUuid, ParcelUuid parcelUuid2, ParcelUuid parcelUuid3, ParcelUuid parcelUuid4, ParcelUuid parcelUuid5, byte[] bArr, byte[] bArr2, int i3, byte[] bArr3, byte[] bArr4, int i10, byte[] bArr5, ParcelUuid[] parcelUuidArr) {
        this.f38155b = str;
        this.f38158f = parcelUuid;
        this.f38159g = parcelUuid2;
        this.f38160h = parcelUuid3;
        this.f38161i = parcelUuid4;
        this.c = str2;
        this.j = parcelUuid5;
        this.k = bArr;
        this.f38162l = bArr2;
        this.f38163m = i3;
        this.f38164n = bArr3;
        this.f38165o = bArr4;
        this.f38156d = i10;
        this.f38157e = bArr5;
        this.f38166p = parcelUuidArr;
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
            if (Objects.equals(this.f38155b, cVar.f38155b) && Objects.equals(this.c, cVar.c) && this.f38163m == cVar.f38163m && Objects.deepEquals(this.f38164n, cVar.f38164n) && Objects.deepEquals(this.f38165o, cVar.f38165o) && Objects.equals(this.j, cVar.j) && Objects.deepEquals(this.k, cVar.k) && Objects.deepEquals(this.f38162l, cVar.f38162l) && Objects.equals(this.f38158f, cVar.f38158f) && Objects.equals(this.f38159g, cVar.f38159g) && Objects.equals(this.f38160h, cVar.f38160h) && Objects.equals(this.f38161i, cVar.f38161i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f38155b, this.c, Integer.valueOf(this.f38163m), Integer.valueOf(Arrays.hashCode(this.f38164n)), Integer.valueOf(Arrays.hashCode(this.f38165o)), this.j, Integer.valueOf(Arrays.hashCode(this.k)), Integer.valueOf(Arrays.hashCode(this.f38162l)), this.f38158f, this.f38159g, this.f38160h, this.f38161i);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DispatcherFilter {");
        sb2.append("\n\tmDeviceName=" + this.f38155b + ", mDeviceAddress=" + p058e3.a.j(this.c) + ", mUuid=" + this.f38158f + ", mUuidMask=" + this.f38159g + ", mServiceSolicitationUuid=" + this.f38160h + ", mServiceSolicitationUuidMask=" + this.f38161i + ", mServiceDataUuid=" + Objects.toString(this.j) + ", mServiceData=" + Arrays.toString(this.k) + ", mServiceDataMask=" + Arrays.toString(this.f38162l) + ", mManufacturerId=" + this.f38163m + ", mManufacturerData=" + Arrays.toString(this.f38164n) + ", mManufacturerDataMask=" + Arrays.toString(this.f38165o) + "]");
        ParcelUuid[] parcelUuidArr = this.f38166p;
        if (parcelUuidArr != null && parcelUuidArr.length > 0) {
            sb2.append(String.format(Locale.US, "\n\tfilterUuids=" + Arrays.toString(parcelUuidArr), new Object[0]));
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        String str = this.f38155b;
        parcel.writeInt(str == null ? 0 : 1);
        if (str != null) {
            parcel.writeString(str);
        }
        String str2 = this.c;
        parcel.writeInt(str2 == null ? 0 : 1);
        if (str2 != null) {
            parcel.writeString(str2);
        }
        ParcelUuid parcelUuid = this.f38158f;
        parcel.writeInt(parcelUuid == null ? 0 : 1);
        if (parcelUuid != null) {
            parcel.writeParcelable(parcelUuid, i3);
            ParcelUuid parcelUuid2 = this.f38159g;
            parcel.writeInt(parcelUuid2 == null ? 0 : 1);
            if (parcelUuid2 != null) {
                parcel.writeParcelable(parcelUuid2, i3);
            }
        }
        ParcelUuid parcelUuid3 = this.f38160h;
        parcel.writeInt(parcelUuid3 == null ? 0 : 1);
        if (parcelUuid3 != null) {
            parcel.writeParcelable(parcelUuid3, i3);
            ParcelUuid parcelUuid4 = this.f38161i;
            parcel.writeInt(parcelUuid4 == null ? 0 : 1);
            if (parcelUuid4 != null) {
                parcel.writeParcelable(parcelUuid4, i3);
            }
        }
        ParcelUuid parcelUuid5 = this.j;
        parcel.writeInt(parcelUuid5 == null ? 0 : 1);
        if (parcelUuid5 != null) {
            parcel.writeParcelable(parcelUuid5, i3);
            byte[] bArr = this.k;
            parcel.writeInt(bArr == null ? 0 : 1);
            if (bArr != null) {
                parcel.writeInt(bArr.length);
                parcel.writeByteArray(bArr);
                byte[] bArr2 = this.f38162l;
                parcel.writeInt(bArr2 == null ? 0 : 1);
                if (bArr2 != null) {
                    parcel.writeInt(bArr2.length);
                    parcel.writeByteArray(bArr2);
                }
            }
        }
        parcel.writeInt(this.f38163m);
        byte[] bArr3 = this.f38164n;
        parcel.writeInt(bArr3 == null ? 0 : 1);
        if (bArr3 != null) {
            parcel.writeInt(bArr3.length);
            parcel.writeByteArray(bArr3);
            byte[] bArr4 = this.f38165o;
            parcel.writeInt(bArr4 == null ? 0 : 1);
            if (bArr4 != null) {
                parcel.writeInt(bArr4.length);
                parcel.writeByteArray(bArr4);
            }
        }
        if (str2 != null) {
            parcel.writeInt(this.f38156d);
            byte[] bArr5 = this.f38157e;
            parcel.writeInt(bArr5 == null ? 0 : 1);
            if (bArr5 != null) {
                parcel.writeByteArray(bArr5);
            }
        }
        parcel.writeTypedArray(this.f38166p, i3);
    }
}
