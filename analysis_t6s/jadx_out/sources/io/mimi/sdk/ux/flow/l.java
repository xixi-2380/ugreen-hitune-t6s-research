package io.mimi.sdk.ux.flow;

import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.O;
import androidx.p011lifecycle.i0;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p082g1.a f32580b = new p082g1.a(9);

    public final void i(NavigationEvent event) {
        kotlin.jvm.internal.h.g(event, "event");
        a aVar = new a(event);
        Iterator it = ((p189p.f) this.f32580b.f30455b).iterator();
        while (true) {
            p189p.b bVar = (p189p.b) it;
            if (!bVar.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) bVar.next();
            if (((b) entry.getValue()).f32564a.getLifecycle().b().isAtLeast(Lifecycle$State.STARTED)) {
                ((O) entry.getKey()).a(aVar);
            }
        }
    }
}
