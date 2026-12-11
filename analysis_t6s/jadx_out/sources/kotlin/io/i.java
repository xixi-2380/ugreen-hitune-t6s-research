package kotlin.io;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements kotlin.sequences.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33880a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f33881b;
    public final Object c;

    public i(File file, FileWalkDirection direction) {
        kotlin.jvm.internal.h.g(direction, "direction");
        this.f33881b = file;
        this.c = direction;
    }

    @Override // kotlin.sequences.j
    public final Iterator iterator() {
        switch (this.f33880a) {
            case 0:
                return new g(this);
            case 1:
                return new C.c(this);
            default:
                kotlin.sequences.j jVar = (kotlin.sequences.j) this.f33881b;
                ArrayList arrayList = new ArrayList();
                Iterator it = jVar.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                x.k0(arrayList, (Comparator) this.c);
                return arrayList.iterator();
        }
    }

    public i(p051dc.a getInitialValue, Function1 getNextValue) {
        kotlin.jvm.internal.h.g(getInitialValue, "getInitialValue");
        kotlin.jvm.internal.h.g(getNextValue, "getNextValue");
        this.f33881b = getInitialValue;
        this.c = getNextValue;
    }

    public i(kotlin.sequences.j jVar, Comparator comparator) {
        this.f33881b = jVar;
        this.c = comparator;
    }
}
