package g6;

import android.bluetooth.BluetoothAdapter;
import com.polidea.rxandroidble3.exceptions.BleScanException;
import p113i6.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f30603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p113i6.l f30604b;

    public j(s sVar, p113i6.l lVar) {
        this.f30603a = sVar;
        this.f30604b = lVar;
    }

    @Override // g6.i
    public final void a(boolean z10) {
        BluetoothAdapter bluetoothAdapter = this.f30603a.f31112a;
        if (bluetoothAdapter == null) {
            throw new BleScanException(2);
        }
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
            throw new BleScanException(1);
        }
        p113i6.l lVar = this.f30604b;
        if (!lVar.b()) {
            throw new BleScanException(3);
        }
        if (z10 && !lVar.a()) {
            throw new BleScanException(4);
        }
    }
}
