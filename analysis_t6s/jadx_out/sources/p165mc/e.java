package p165mc;

import Lc.h;
import com.bumptech.glide.d;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.full.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends h {
    @Override // Lc.h
    public final List h() {
        c cVar = (c) this.f3254b;
        k kVar = cVar.f35952g;
        if (kotlin.jvm.internal.h.b(kVar, g.c)) {
            return a.H(d.t(cVar, false));
        }
        return kotlin.jvm.internal.h.b(kVar, j.c) ? a.H(d.t(cVar, true)) : EmptyList.INSTANCE;
    }
}
