package p193p4;

import C4.AbstractC0166a;
import C4.G;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import p085g5.j;
import p182o4.f;
import p182o4.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f37043a = new ArrayDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f37044b;
    public final PriorityQueue c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f37045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f37046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f37047f;

    public i() {
        for (int i3 = 0; i3 < 10; i3++) {
            this.f37043a.add(new g(1));
        }
        this.f37044b = new ArrayDeque();
        for (int i10 = 0; i10 < 2; i10++) {
            ArrayDeque arrayDeque = this.f37044b;
            j jVar = new j(this, 9);
            h hVar = new h();
            hVar.f37042f = jVar;
            arrayDeque.add(hVar);
        }
        this.c = new PriorityQueue();
    }

    @Override // O3.b
    public final void a(h hVar) {
        AbstractC0166a.e(hVar == this.f37045d);
        g gVar = (g) hVar;
        if (gVar.b(Integer.MIN_VALUE)) {
            gVar.k();
            this.f37043a.add(gVar);
        } else {
            long j = this.f37047f;
            this.f37047f = 1 + j;
            gVar.j = j;
            this.c.add(gVar);
        }
        this.f37045d = null;
    }

    @Override // p182o4.f
    public final void b(long j) {
        this.f37046e = j;
    }

    @Override // O3.b
    public final Object d() {
        AbstractC0166a.i(this.f37045d == null);
        ArrayDeque arrayDeque = this.f37043a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        g gVar = (g) arrayDeque.pollFirst();
        this.f37045d = gVar;
        return gVar;
    }

    public abstract j e();

    public abstract void f(g gVar);

    @Override // O3.b
    public void flush() {
        ArrayDeque arrayDeque;
        this.f37047f = 0L;
        this.f37046e = 0L;
        while (true) {
            PriorityQueue priorityQueue = this.c;
            boolean zIsEmpty = priorityQueue.isEmpty();
            arrayDeque = this.f37043a;
            if (zIsEmpty) {
                break;
            }
            g gVar = (g) priorityQueue.poll();
            int i3 = G.f575a;
            gVar.k();
            arrayDeque.add(gVar);
        }
        g gVar2 = this.f37045d;
        if (gVar2 != null) {
            gVar2.k();
            arrayDeque.add(gVar2);
            this.f37045d = null;
        }
    }

    @Override // O3.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public p182o4.i c() {
        ArrayDeque arrayDeque = this.f37044b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            PriorityQueue priorityQueue = this.c;
            if (priorityQueue.isEmpty()) {
                return null;
            }
            g gVar = (g) priorityQueue.peek();
            int i3 = G.f575a;
            if (gVar.f3877f > this.f37046e) {
                return null;
            }
            g gVar2 = (g) priorityQueue.poll();
            boolean zB = gVar2.b(4);
            ArrayDeque arrayDeque2 = this.f37043a;
            if (zB) {
                p182o4.i iVar = (p182o4.i) arrayDeque.pollFirst();
                iVar.f3874b = 4 | iVar.f3874b;
                gVar2.k();
                arrayDeque2.add(gVar2);
                return iVar;
            }
            f(gVar2);
            if (h()) {
                j jVarE = e();
                p182o4.i iVar2 = (p182o4.i) arrayDeque.pollFirst();
                long j = gVar2.f3877f;
                iVar2.c = j;
                iVar2.f36275d = jVarE;
                iVar2.f36276e = j;
                gVar2.k();
                arrayDeque2.add(gVar2);
                return iVar2;
            }
            gVar2.k();
            arrayDeque2.add(gVar2);
        }
    }

    public abstract boolean h();

    @Override // O3.b
    public void release() {
    }
}
