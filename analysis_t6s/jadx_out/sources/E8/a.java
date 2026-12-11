package E8;

import Nb.InterfaceC0242b;
import java.util.Iterator;
import java.util.Set;
import p045d6.InterfaceC1747c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Ob.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1322b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f1321a = i3;
        this.f1322b = obj;
    }

    @Override // Ob.a
    public final void run() {
        switch (this.f1321a) {
            case 0:
                i iVar = (i) this.f1322b;
                synchronized (iVar) {
                    if (iVar.f1338b) {
                        iVar.f1338b = false;
                    }
                    break;
                }
                return;
            case 1:
                InterfaceC0242b interfaceC0242b = (InterfaceC0242b) this.f1322b;
                Ne.b bVar = Ne.d.f3853a;
                bVar.o("Fc#OtaManager===");
                bVar.e("disposable doFinally", new Object[0]);
                interfaceC0242b.onComplete();
                return;
            case 2:
                ((p019b6.d) this.f1322b).f13886d.set(false);
                return;
            case 3:
                Iterator it = ((Set) this.f1322b).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1747c) it.next()).a();
                }
                return;
            default:
                p235s8.g this$0 = (p235s8.g) this.f1322b;
                kotlin.jvm.internal.h.g(this$0, "this$0");
                this$0.f37659d.onNext(new p235s8.h(0));
                return;
        }
    }
}
