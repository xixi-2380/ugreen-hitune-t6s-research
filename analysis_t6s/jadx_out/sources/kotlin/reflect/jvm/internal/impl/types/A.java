package kotlin.reflect.jvm.internal.impl.types;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class A extends W implements Pc.c, Pc.d {
    @Override // kotlin.reflect.jvm.internal.impl.types.W
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public abstract A y(boolean z10);

    @Override // kotlin.reflect.jvm.internal.impl.types.W
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public abstract A B(H h10);

    public String toString() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            String[] strArr = {"[", kotlin.reflect.jvm.internal.impl.renderer.i.f34574e.w((p177nc.b) it.next(), null), "] "};
            for (int i3 = 0; i3 < 3; i3++) {
                sb2.append(strArr[i3]);
            }
        }
        sb2.append(s());
        if (!p().isEmpty()) {
            kotlin.collections.s.H0(p(), sb2, ", ", "<", ">", null, 112);
        }
        if (t()) {
            sb2.append("?");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }
}
