package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f34988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f34989b;
    public final Function1 c;

    public i(j sequence, Function1 transformer, Function1 iterator) {
        kotlin.jvm.internal.h.g(sequence, "sequence");
        kotlin.jvm.internal.h.g(transformer, "transformer");
        kotlin.jvm.internal.h.g(iterator, "iterator");
        this.f34988a = sequence;
        this.f34989b = transformer;
        this.c = iterator;
    }

    @Override // kotlin.sequences.j
    public final Iterator iterator() {
        return new f(this);
    }
}
