package Y6;

import android.bluetooth.BluetoothDevice;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends ve.a {
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X6.b f6318d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(X6.b bVar, int i3) {
        super(25);
        this.c = i3;
        this.f6318d = bVar;
    }

    @Override // ve.a
    public final void N(p270w6.d dVar) {
        switch (this.c) {
            case 0:
                if (((f) this.f6318d).f6320f0) {
                    ((f) this.f6318d).Y(dVar);
                    return;
                } else {
                    if (((f) this.f6318d).f5328a) {
                        F6.b.d("is already stop the scan, do nothing");
                        return;
                    }
                    return;
                }
            default:
                if (!((p114i7.c) this.f6318d).f31119f0) {
                    if (((p114i7.c) this.f6318d).f5328a) {
                        F6.b.d("is already stop the scan, do nothing");
                        return;
                    }
                    return;
                }
                p114i7.c cVar = (p114i7.c) this.f6318d;
                BluetoothDevice bluetoothDevice = dVar.f38170a;
                if (cVar.f5346v != 515) {
                    B.k(new StringBuilder("ignore process state: "), cVar.f5346v);
                    return;
                }
                String str = cVar.f5310G;
                if (str == null || !str.equals(bluetoothDevice.getAddress())) {
                    return;
                }
                cVar.f5308E = dVar.f38171b;
                cVar.f5309F = bluetoothDevice.getAddress();
                if (cVar.f5328a) {
                    F6.b.d("find target device: name=" + cVar.f5308E + " address=" + p058e3.a.j(cVar.f5309F));
                }
                cVar.f31119f0 = false;
                p270w6.a aVar = cVar.f31118e0;
                if (aVar != null) {
                    aVar.l();
                }
                synchronized (cVar.f5747b0) {
                    cVar.f5748c0 = true;
                    cVar.f5747b0.notifyAll();
                    break;
                }
                return;
        }
    }

    @Override // ve.a
    public final void O(int i3) {
        switch (this.c) {
            case 0:
                if (((f) this.f6318d).f5329b) {
                    F6.b.i("state= " + i3);
                }
                break;
            default:
                if (((p114i7.c) this.f6318d).f5329b) {
                    F6.b.i("state= " + i3);
                }
                break;
        }
    }
}
