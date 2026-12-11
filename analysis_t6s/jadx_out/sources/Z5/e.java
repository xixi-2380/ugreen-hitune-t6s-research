package Z5;

import Nb.x;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattDescriptor;
import java.util.concurrent.ExecutorService;
import p045d6.A;
import p045d6.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements bleshadow.dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p123j1.a f6574b;
    public final p123j1.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p123j1.a f6575d;

    public /* synthetic */ e(p123j1.a aVar, p123j1.a aVar2, p123j1.a aVar3, int i3) {
        this.f6573a = i3;
        this.f6574b = aVar;
        this.c = aVar2;
        this.f6575d = aVar3;
    }

    @Override // p123j1.a
    public final Object get() {
        switch (this.f6573a) {
            case 0:
                return new a((ExecutorService) this.f6574b.get(), (x) this.c.get(), (ExecutorService) this.f6575d.get());
            default:
                b.f6568f.get();
                byte[] bArr = BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE;
                b.f6567e.get();
                byte[] bArr2 = BluetoothGattDescriptor.ENABLE_INDICATION_VALUE;
                b.f6566d.get();
                return new u(bArr, bArr2, BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE, (BluetoothGatt) this.f6574b.get(), (A) this.c.get(), (p045d6.e) this.f6575d.get());
        }
    }
}
