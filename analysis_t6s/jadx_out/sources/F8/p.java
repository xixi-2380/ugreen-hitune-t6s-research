package F8;

import Nb.r;
import android.bluetooth.BluetoothGattCharacteristic;
import com.polidea.rxandroidble3.NotificationSetupMode;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import io.reactivex.rxjava3.internal.operators.observable.B;
import io.reactivex.rxjava3.internal.operators.observable.C1889x;
import io.reactivex.rxjava3.internal.operators.observable.i0;
import p045d6.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements Ob.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f1767b;

    public /* synthetic */ p(q qVar, int i3) {
        this.f1766a = i3;
        this.f1767b = qVar;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        i0 i0VarR;
        r rVar;
        switch (this.f1766a) {
            case 0:
                Nb.o notifyObservable = (Nb.o) obj;
                kotlin.jvm.internal.h.g(notifyObservable, "notifyObservable");
                o oVar = this.f1767b.f1773b;
                if (oVar != null) {
                    oVar.c = notifyObservable;
                }
                return kotlin.m.f33901a;
            default:
                BluetoothGattCharacteristic it = (BluetoothGattCharacteristic) obj;
                kotlin.jvm.internal.h.g(it, "it");
                q qVar = this.f1767b;
                x xVar = qVar.f1774d;
                if (xVar != null) {
                    B bK = xVar.b(it, NotificationSetupMode.DEFAULT).k(new p(qVar, 0));
                    o oVar2 = qVar.f1773b;
                    if (oVar2 == null || (rVar = oVar2.f1764o) == null) {
                        rVar = C1889x.f32992a;
                    }
                    i0VarR = bK.r(rVar);
                } else {
                    i0VarR = null;
                }
                return i0VarR == null ? Nb.o.f(new BleDisconnectedException()) : i0VarR;
        }
    }
}
