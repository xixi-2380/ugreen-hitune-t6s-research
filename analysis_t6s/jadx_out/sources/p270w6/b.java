package p270w6;

import D0.c;
import android.bluetooth.BluetoothAdapter;
import android.os.ParcelUuid;
import p195p6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f38143b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f38144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f38145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ParcelUuid f38146f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ParcelUuid f38147g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ParcelUuid f38148h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ParcelUuid f38149i;
    public ParcelUuid j;
    public byte[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte[] f38150l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f38151m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte[] f38152n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte[] f38153o;

    public b(int i3) {
        this.f38142a = i3;
        switch (i3) {
            case 1:
                this.f38144d = 0;
                this.f38151m = -1;
                break;
        }
    }

    public final void a(int i3, String str, byte[] bArr) {
        switch (this.f38142a) {
            case 0:
                if (!BluetoothAdapter.checkBluetoothAddress(str)) {
                    throw new IllegalArgumentException("invalid device address ".concat(str));
                }
                if (i3 < 0 || i3 > 1) {
                    throw new IllegalArgumentException("'addressType' is invalid!");
                }
                if (i3 == 1 && bArr != null && !p078fc.b.I(str) && !a.w(str)) {
                    throw new IllegalArgumentException("Invalid combination: IRK requires either a PUBLIC or RANDOM (STATIC) Address");
                }
                this.c = str;
                this.f38144d = i3;
                this.f38145e = bArr;
                return;
            default:
                if (!BluetoothAdapter.checkBluetoothAddress(str)) {
                    throw new IllegalArgumentException(c.k("invalid device address ", str));
                }
                if (i3 < 0 || i3 > 1) {
                    throw new IllegalArgumentException("'addressType' is invalid!");
                }
                if (i3 == 1 && bArr != null && !p078fc.b.I(str) && !a.w(str)) {
                    throw new IllegalArgumentException("Invalid combination: IRK requires either a PUBLIC or RANDOM (STATIC) Address");
                }
                this.c = str;
                this.f38144d = i3;
                this.f38145e = bArr;
                return;
        }
    }

    public p280x6.a b() {
        return new p280x6.a(this.f38143b, this.c, this.f38146f, this.f38147g, this.f38148h, this.f38149i, this.j, this.k, this.f38150l, this.f38151m, this.f38152n, this.f38153o, this.f38144d, this.f38145e);
    }
}
