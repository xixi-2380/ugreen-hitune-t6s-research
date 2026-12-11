package p235s8;

import Nb.o;
import Nb.r;
import Ob.h;
import android.bluetooth.BluetoothGattCharacteristic;
import com.google.android.exoplayer2.P;
import com.polidea.rxandroidble3.NotificationSetupMode;
import com.swmansion.rnscreens.Y;
import io.reactivex.rxjava3.internal.functions.c;
import io.reactivex.rxjava3.internal.operators.observable.g0;
import io.reactivex.rxjava3.internal.operators.observable.l0;
import io.reactivex.rxjava3.internal.schedulers.d;
import io.reactivex.rxjava3.schedulers.e;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p115i8.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37652a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f37653b;
    public final /* synthetic */ g c;

    public f(b bVar, g gVar) {
        this.f37653b = bVar;
        this.c = gVar;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        switch (this.f37652a) {
            case 0:
                o observable = (o) obj;
                kotlin.jvm.internal.h.g(observable, "observable");
                TimeUnit timeUnit = TimeUnit.SECONDS;
                d dVar = e.f33111b;
                Objects.requireNonNull(timeUnit, "unit is null");
                Objects.requireNonNull(dVar, "scheduler is null");
                l0 l0Var = new l0(observable, 5L, dVar, (r) null);
                b bVar = this.f37653b;
                g gVar = this.c;
                return l0Var.n(new Y(gVar, bVar), new P(gVar, 27), c.c);
            default:
                BluetoothGattCharacteristic it = (BluetoothGattCharacteristic) obj;
                kotlin.jvm.internal.h.g(it, "it");
                it.setWriteType(1);
                b bVar2 = this.f37653b;
                g0 g0VarP = bVar2.f31127a.b(it, NotificationSetupMode.COMPAT).p(e.c);
                g gVar2 = this.c;
                return g0VarP.k(new f(gVar2, bVar2)).r(gVar2.c);
        }
    }

    public f(g gVar, b bVar) {
        this.c = gVar;
        this.f37653b = bVar;
    }
}
