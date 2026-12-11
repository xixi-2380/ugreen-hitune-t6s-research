package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f34978b;
    public final Function1 c;

    public /* synthetic */ c(j jVar, Function1 function1, int i3) {
        this.f34977a = i3;
        this.f34978b = jVar;
        this.c = function1;
    }

    @Override // kotlin.sequences.j
    public final Iterator iterator() {
        switch (this.f34977a) {
            case 0:
                return new b(this.f34978b.iterator(), this.c);
            case 1:
                return new f(this);
            default:
                return new f(this, (byte) 0);
        }
    }

    public c(j sequence, Function1 function1) {
        this.f34977a = 2;
        kotlin.jvm.internal.h.g(sequence, "sequence");
        this.f34978b = sequence;
        this.c = function1;
    }
}
