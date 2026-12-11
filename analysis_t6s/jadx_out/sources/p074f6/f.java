package p074f6;

import Nb.p;
import Nb.y;
import R1.z;
import android.bluetooth.BluetoothDevice;
import android.os.DeadObjectException;
import androidx.appcompat.widget.d1;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.polidea.rxandroidble3.exceptions.BleException;
import com.ugreen.aiaudio.vendor.joygem.s;
import io.reactivex.rxjava3.internal.operators.single.b;
import java.util.concurrent.TimeUnit;
import p019b6.a;
import p019b6.c;
import p045d6.A;
import p045d6.C1745a;
import p045d6.g;
import p113i6.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BluetoothDevice f30355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f30356b;
    public final A c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1745a f30357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f30358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f30359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f30360g;

    public f(BluetoothDevice bluetoothDevice, z zVar, A a2, C1745a c1745a, o oVar, boolean z10, a aVar) {
        this.f30355a = bluetoothDevice;
        this.f30356b = zVar;
        this.c = a2;
        this.f30357d = c1745a;
        this.f30358e = oVar;
        this.f30359f = z10;
        this.f30360g = aVar;
    }

    @Override // p019b6.c
    public final void a(p pVar, s sVar) {
        g gVar = new g(sVar, 1);
        y bVar = new b(new com.ugreen.unisdk.h6magic.utlis.f(this, 4), 0);
        boolean z10 = this.f30359f;
        if (!z10) {
            o oVar = this.f30358e;
            bVar = bVar.h(oVar.f30385a, TimeUnit.SECONDS, oVar.f30386b, new b(new e(this, 0), 4));
        }
        io.reactivex.rxjava3.internal.operators.single.c cVar = new io.reactivex.rxjava3.internal.operators.single.c(bVar, gVar, 2);
        k kVar = new k(pVar, 1);
        cVar.e(kVar);
        pVar.setDisposable(kVar);
        if (z10) {
            sVar.b();
        }
    }

    @Override // p019b6.c
    public final BleException b(DeadObjectException deadObjectException) {
        return new BleDisconnectedException(deadObjectException, this.f30355a.getAddress(), -1);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ConnectOperation{");
        sb2.append(e6.b.c(this.f30355a.getAddress()));
        sb2.append(", autoConnect=");
        return d1.u(sb2, this.f30359f, '}');
    }
}
