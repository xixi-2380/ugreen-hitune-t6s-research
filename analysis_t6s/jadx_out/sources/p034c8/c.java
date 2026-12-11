package p034c8;

import Ne.b;
import Ne.d;
import Ob.g;
import Ob.i;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.topstep.wearkit.base.connector.ConnectorState;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements g, i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f14152b = new c(0);
    public static final c c = new c(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f14153d = new c(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f14154e = new c(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f14155f = new c(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14156a;

    public /* synthetic */ c(int i3) {
        this.f14156a = i3;
    }

    @Override // Ob.g
    public void accept(Object obj) {
        switch (this.f14156a) {
            case 0:
                Throwable it = (Throwable) obj;
                h.g(it, "it");
                b bVar = d.f3853a;
                bVar.o("Fc#Connector");
                bVar.n(it, "applyUserInfo error", new Object[0]);
                break;
            case 3:
                h.g((io.reactivex.rxjava3.disposables.b) obj, "it");
                b bVar2 = d.f3853a;
                bVar2.o("Fc#Connector");
                bVar2.e("applyUserInfo start", new Object[0]);
                break;
            default:
                h.g((Throwable) obj, "it");
                break;
        }
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        switch (this.f14156a) {
            case 1:
                ConnectorState it = (ConnectorState) obj;
                h.g(it, "it");
                if (it.compareTo(ConnectorState.PRE_CONNECTED) >= 0) {
                    return it == ConnectorState.CONNECTED;
                }
                throw new IllegalStateException();
            default:
                Throwable it2 = (Throwable) obj;
                h.g(it2, "it");
                return !(it2 instanceof BleDisconnectedException);
        }
    }
}
