package Z5;

import android.content.Context;
import com.google.android.exoplayer2.P;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements Ob.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6617b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k(int i3, Object obj, Object obj2) {
        this.f6616a = i3;
        this.c = obj;
        this.f6617b = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0040  */
    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    @Override // Ob.f
    public final void cancel() {
        p019b6.c cVar;
        int i3 = this.f6616a;
        boolean zRemove = false;
        Object obj = this.f6617b;
        Object obj2 = this.c;
        switch (i3) {
            case 0:
                ((P1.d) obj2).f3997a.unregisterReceiver((B6.a) obj);
                break;
            case 1:
                p019b6.g.c("Scan operation is requested to stop.", new Object[0]);
                p074f6.k kVar = (p074f6.k) obj2;
                kVar.e(kVar.f30376a, obj);
                break;
            case 2:
                p095h3.c cVar2 = (p095h3.c) obj2;
                p098h6.g gVar = (p098h6.g) obj;
                PriorityBlockingQueue<p098h6.g> priorityBlockingQueue = (PriorityBlockingQueue) ((p098h6.e) cVar2.c).f30802d.f26121b;
                for (p098h6.g gVar2 : priorityBlockingQueue) {
                    if (gVar2 == gVar) {
                        zRemove = priorityBlockingQueue.remove(gVar2);
                        if (zRemove) {
                            cVar = (p019b6.c) cVar2.f30783b;
                            char[] cArr = e6.b.f30248a;
                            if (p019b6.g.d(3)) {
                                p019b6.g.a("REMOVED  %s(%d)", cVar.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(cVar)));
                            }
                        }
                        break;
                    }
                }
                if (zRemove) {
                    cVar = (p019b6.c) cVar2.f30783b;
                    char[] cArr2 = e6.b.f30248a;
                    if (p019b6.g.d(3)) {
                        p019b6.g.a("REMOVED  %s(%d)", cVar.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(cVar)));
                    }
                }
                break;
            default:
                ((Context) ((p095h3.c) ((P) obj2).f20693b).f30783b).unregisterReceiver((Q8.k) obj);
                break;
        }
    }
}
