package p177nc;

import com.facebook.imagepipeline.nativecode.b;
import java.util.Iterator;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements g {
    @Override // p177nc.g
    public final b c(c fqName) {
        h.g(fqName, "fqName");
        return null;
    }

    @Override // p177nc.g
    public final boolean isEmpty() {
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return EmptyList.INSTANCE.iterator();
    }

    @Override // p177nc.g
    public final boolean m(c cVar) {
        return b.G(this, cVar);
    }

    public final String toString() {
        return "EMPTY";
    }
}
