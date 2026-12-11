package M8;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import com.polidea.rxandroidble3.NotificationSetupMode;
import com.polidea.rxandroidble3.exceptions.BleCharacteristicNotFoundException;
import p045d6.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Ob.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3427a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f3428b;
    public final /* synthetic */ L8.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f3429d;

    public g(L8.d dVar, j jVar, x xVar) {
        this.c = dVar;
        this.f3428b = jVar;
        this.f3429d = xVar;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        switch (this.f3427a) {
            case 0:
                this.c.c = ((Number) obj).intValue();
                Ne.b bVar = Ne.d.f3853a;
                bVar.o(this.f3428b.f3443i);
                bVar.e("rxPrepare mtuMaxBatchSize:%d (Thread:%s)", Integer.valueOf(this.c.c), Thread.currentThread().getName());
                return this.f3429d.a();
            default:
                BluetoothGattService it = (BluetoothGattService) obj;
                kotlin.jvm.internal.h.g(it, "it");
                Ne.b bVar2 = Ne.d.f3853a;
                bVar2.o(this.f3428b.f3443i);
                bVar2.e("rxPrepare setupNotification (Thread:%s)", Thread.currentThread().getName());
                L8.d dVar = this.c;
                BluetoothGattCharacteristic characteristic = it.getCharacteristic(this.f3428b.f3440f);
                if (characteristic == null) {
                    throw new BleCharacteristicNotFoundException(this.f3428b.f3440f);
                }
                dVar.f3214d = characteristic;
                BluetoothGattCharacteristic characteristic2 = it.getCharacteristic(this.f3428b.f3441g);
                if (characteristic2 != null) {
                    return this.f3429d.b(characteristic2, NotificationSetupMode.DEFAULT);
                }
                throw new BleCharacteristicNotFoundException(this.f3428b.f3441g);
        }
    }

    public g(j jVar, L8.d dVar, x xVar) {
        this.f3428b = jVar;
        this.c = dVar;
        this.f3429d = xVar;
    }
}
