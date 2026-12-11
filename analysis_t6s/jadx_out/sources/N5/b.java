package N5;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new B8.a(5);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f3747f = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BluetoothDevice f3748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f3749b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3751e;

    public b(BluetoothDevice bluetoothDevice, int i3, byte[] bArr, long j) {
        new HashSet();
        this.f3748a = bluetoothDevice;
        this.f3749b = bArr;
        this.c = i3;
        this.f3750d = j;
        int i10 = f3747f;
        f3747f = i10 + 1;
        this.f3751e = i10 % 128;
    }

    public final String a() {
        BluetoothDevice bluetoothDevice = this.f3748a;
        if (bluetoothDevice != null) {
            return bluetoothDevice.getAddress();
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f3748a, i3);
        parcel.writeByteArray(this.f3749b);
        parcel.writeInt(this.c);
        parcel.writeLong(this.f3750d);
    }
}
