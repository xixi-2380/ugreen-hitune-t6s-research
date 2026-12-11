package androidx.compose.ui.platform;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.semantics.p f11778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.semantics.k f11779b;
    public final LinkedHashSet c = new LinkedHashSet();

    public B(androidx.compose.ui.semantics.p pVar, Map map) {
        this.f11778a = pVar;
        this.f11779b = pVar.f12132d;
        List listG = pVar.g(false, true);
        int size = listG.size();
        for (int i3 = 0; i3 < size; i3++) {
            androidx.compose.ui.semantics.p pVar2 = (androidx.compose.ui.semantics.p) listG.get(i3);
            if (map.containsKey(Integer.valueOf(pVar2.f12135g))) {
                this.c.add(Integer.valueOf(pVar2.f12135g));
            }
        }
    }
}
