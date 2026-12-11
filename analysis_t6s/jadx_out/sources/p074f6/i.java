package p074f6;

import Nb.y;
import android.bluetooth.BluetoothGatt;
import e6.b;
import io.reactivex.rxjava3.internal.operators.observable.C1876j;
import java.util.concurrent.TimeUnit;
import p005a6.a;
import p019b6.h;
import p045d6.A;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30370e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(BluetoothGatt bluetoothGatt, A a2, a aVar, o oVar, int i3) {
        super(bluetoothGatt, a2, aVar, oVar);
        this.f30370e = i3;
    }

    @Override // p019b6.h
    public final y c(A a2) {
        switch (this.f30370e) {
            case 0:
                return new C1876j(a2.b(a2.f30028m).c(0L, TimeUnit.SECONDS, a2.f30019a), 1);
            default:
                return new C1876j(a2.b(a2.f30027l).c(0L, TimeUnit.SECONDS, a2.f30019a), 1);
        }
    }

    @Override // p019b6.h
    public final boolean d(BluetoothGatt bluetoothGatt) {
        switch (this.f30370e) {
            case 0:
                return bluetoothGatt.requestMtu(515);
            default:
                return bluetoothGatt.readRemoteRssi();
        }
    }

    public final String toString() {
        switch (this.f30370e) {
            case 0:
                return "MtuRequestOperation{" + b.b(this.f13895a) + ", mtu=515}";
            default:
                return "ReadRssiOperation{" + b.b(this.f13895a) + '}';
        }
    }
}
