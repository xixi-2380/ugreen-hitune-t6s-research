package p098h6;

import Ob.a;
import java.util.Iterator;
import java.util.concurrent.PriorityBlockingQueue;
import p019b6.g;
import p095h3.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f30796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f30797b;

    public b(c cVar, g gVar) {
        this.f30797b = cVar;
        this.f30796a = gVar;
    }

    @Override // Ob.a
    public final void run() {
        boolean zRemove;
        c cVar = this.f30797b;
        PriorityBlockingQueue priorityBlockingQueue = (PriorityBlockingQueue) ((c) cVar.c).f30798a.f26121b;
        Iterator it = priorityBlockingQueue.iterator();
        while (true) {
            if (!it.hasNext()) {
                zRemove = false;
                break;
            }
            g gVar = (g) it.next();
            if (gVar == this.f30796a) {
                zRemove = priorityBlockingQueue.remove(gVar);
                break;
            }
        }
        if (zRemove) {
            p019b6.c cVar2 = (p019b6.c) cVar.f30783b;
            char[] cArr = e6.b.f30248a;
            if (g.d(3)) {
                g.a("REMOVED  %s(%d)", cVar2.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(cVar2)));
            }
        }
    }
}
