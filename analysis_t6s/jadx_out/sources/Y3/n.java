package Y3;

import android.bluetooth.BluetoothGattService;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements Ob.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f6139a;

    public n(UUID uuid) {
        this.f6139a = uuid;
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        return ((BluetoothGattService) obj).getUuid().equals(this.f6139a);
    }

    public n(UUID uuid, int i3, byte[] bArr) {
        this.f6139a = uuid;
    }
}
