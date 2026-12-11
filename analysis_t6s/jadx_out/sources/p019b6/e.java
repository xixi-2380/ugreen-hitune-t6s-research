package p019b6;

import android.bluetooth.BluetoothDevice;
import bleshadow.dagger.internal.b;
import java.util.concurrent.ExecutorService;
import p045d6.d;
import p045d6.i;
import p045d6.n;
import p045d6.o;
import p045d6.x;
import p074f6.j;
import p113i6.f;
import p123j1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f13888b;
    public final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f13889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f13890e;

    public /* synthetic */ e(a aVar, a aVar2, a aVar3, a aVar4, int i3) {
        this.f13887a = i3;
        this.f13888b = aVar;
        this.c = aVar2;
        this.f13889d = aVar3;
        this.f13890e = aVar4;
    }

    @Override // p123j1.a
    public final Object get() {
        switch (this.f13887a) {
            case 0:
                BluetoothDevice bluetoothDevice = (BluetoothDevice) this.f13888b.get();
                d dVar = (d) this.c.get();
                return new d(bluetoothDevice, dVar, (f) this.f13890e.get());
            case 1:
                return new n((p098h6.e) this.f13888b.get(), (o) this.c.get(), (x) this.f13889d.get(), (j) this.f13890e.get());
            case 2:
                return new g6.b();
            default:
                return new p098h6.e((String) this.f13888b.get(), (i) this.c.get(), (ExecutorService) this.f13889d.get(), (Nb.x) this.f13890e.get());
        }
    }
}
