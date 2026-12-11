package p074f6;

import android.bluetooth.BluetoothGatt;
import com.polidea.rxandroidble3.RxBleConnection$RxBleConnectionState;
import com.polidea.rxandroidble3.exceptions.BleGattCallbackTimeoutException;
import java.util.concurrent.Callable;
import p005a6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f30354b;

    public /* synthetic */ e(f fVar, int i3) {
        this.f30353a = i3;
        this.f30354b = fVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f30353a) {
            case 0:
                throw new BleGattCallbackTimeoutException((BluetoothGatt) this.f30354b.f30357d.f30039a.get(), a.f7353b);
            default:
                f fVar = this.f30354b;
                p019b6.a aVar = fVar.f30360g;
                aVar.f13882a.accept(RxBleConnection$RxBleConnectionState.CONNECTED);
                return (BluetoothGatt) fVar.f30357d.f30039a.get();
        }
    }
}
