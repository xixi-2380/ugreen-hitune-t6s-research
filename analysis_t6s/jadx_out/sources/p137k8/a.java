package p137k8;

import D4.t;
import Nb.p;
import Nb.x;
import Ne.b;
import Ne.d;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Comparable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicLong f33772d = new AtomicLong(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j8.a f33773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f33774b;
    public final long c;

    public a(j8.a operation, p pVar) {
        h.g(operation, "operation");
        this.f33773a = operation;
        this.f33774b = pVar;
        this.c = f33772d.getAndIncrement();
    }

    public final void a(z zVar, x subscribeScheduler) {
        h.g(subscribeScheduler, "subscribeScheduler");
        if (!this.f33774b.isDisposed()) {
            subscribeScheduler.c(new t(20, this, zVar, subscribeScheduler));
            return;
        }
        j8.a operation = this.f33773a;
        h.g(operation, "operation");
        b bVar = d.f3853a;
        bVar.o("Fc#Operation");
        bVar.b("SKIPPED  %s(%d) just before running — is disposed", operation.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(operation)));
        zVar.l0();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a other = (a) obj;
        h.g(other, "other");
        j8.a aVar = other.f33773a;
        j8.a aVar2 = this.f33773a;
        int iCompareTo = aVar2.compareTo(aVar);
        if (iCompareTo != 0 || aVar == aVar2) {
            return iCompareTo;
        }
        return this.c < other.c ? -1 : 1;
    }
}
