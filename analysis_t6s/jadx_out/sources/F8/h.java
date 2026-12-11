package F8;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import java.io.File;
import p210q8.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f1737b;

    public h(Context context, p034c8.e connector) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(connector, "connector");
        this.f1736a = context;
        this.f1737b = new q(connector);
    }

    @Override // p210q8.r
    public final C1869c a(File file, BluetoothDevice device, boolean z10) {
        kotlin.jvm.internal.h.g(file, "file");
        kotlin.jvm.internal.h.g(device, "device");
        return new C1869c(new d(0, this, file), 1);
    }

    @Override // p210q8.r
    public final void release() {
        io.reactivex.rxjava3.subjects.f fVar;
        q qVar = this.f1737b;
        if (qVar != null) {
            Ne.b bVar = Ne.d.f3853a;
            bVar.o("Fc#OtaManager===");
            bVar.l("release", new Object[0]);
            o oVar = qVar.f1773b;
            if (oVar != null && (fVar = oVar.f1764o) != null) {
                fVar.onNext(kotlin.m.f33901a);
            }
        }
        this.f1737b = null;
    }
}
