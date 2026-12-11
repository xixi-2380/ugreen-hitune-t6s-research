package p270w6;

import android.bluetooth.BluetoothDevice;
import android.os.ParcelUuid;
import com.bumptech.glide.load.engine.bitmap_recycle.f;
import p254u6.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ParcelUuid f38167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f38168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f38169h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BluetoothDevice f38170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f38171b;
    public byte[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f38172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f38173e;

    static {
        new ParcelUuid(b.b(65526));
        ParcelUuid.fromString("FFFFFFFF-FFFF-FFFF-FFFF-FFFFFFFFFFFF");
        f38167f = ParcelUuid.fromString("0000fff6-0000-1000-8000-00805f9b34fb");
        f38168g = new byte[]{0};
        f38169h = new byte[]{0};
    }

    public final boolean equals(Object obj) {
        return obj instanceof d ? this.f38170a.getAddress().equals(((d) obj).f38170a.getAddress()) : super.equals(obj);
    }
}
