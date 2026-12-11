package p199pa;

import android.bluetooth.BluetoothDevice;
import com.ugreen.unisdk.h6magic.custom.ota.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f37165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f37166e;

    public g(BluetoothDevice bluetoothDevice, byte[] bArr) {
        this.f37165d = bluetoothDevice;
        this.f37166e = bArr;
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final void U(a aVar) {
        aVar.b(this.f37165d, this.f37166e);
    }
}
