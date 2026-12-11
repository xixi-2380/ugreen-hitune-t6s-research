package kotlin.sequences;

import java.util.HashSet;
import java.util.Iterator;
import kotlin.collections.AbstractC1932b;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends AbstractC1932b {
    public final Iterator c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f34975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f34976e;

    public b(Iterator source, Function1 function1) {
        kotlin.jvm.internal.h.g(source, "source");
        this.c = source;
        this.f34975d = function1;
        this.f34976e = new HashSet();
    }

    @Override // kotlin.collections.AbstractC1932b
    public final void a() {
        Object next;
        do {
            Iterator it = this.c;
            if (!it.hasNext()) {
                this.f33838a = 2;
                return;
            } else {
                next = it.next();
            }
        } while (!this.f34976e.add(this.f34975d.invoke(next)));
        this.f33839b = next;
        this.f33838a = 1;
    }
}
