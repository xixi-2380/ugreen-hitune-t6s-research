package p002a3;

import com.facebook.imagepipeline.producers.V;
import com.facebook.imagepipeline.producers.a0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.h;
import p252u2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f7108a;

    public b(Set set) {
        if (set == null) {
            this.f7108a = new ArrayList();
            return;
        }
        ArrayList arrayList = new ArrayList(set.size());
        this.f7108a = arrayList;
        for (Object obj : set) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.W
    public final void a(V producerContext) {
        h.g(producerContext, "producerContext");
        Iterator it = this.f7108a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).a(producerContext);
            } catch (Exception e10) {
                a.g("ForwardingRequestListener2", "InternalListener exception in onIntermediateChunkStart", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.W
    public final void b(V producerContext, String producerName, boolean z10) {
        h.g(producerContext, "producerContext");
        h.g(producerName, "producerName");
        Iterator it = this.f7108a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).b(producerContext, producerName, z10);
            } catch (Exception e10) {
                a.g("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.W
    public final void c(V producerContext, String producerName) {
        h.g(producerContext, "producerContext");
        h.g(producerName, "producerName");
        Iterator it = this.f7108a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).c(producerContext, producerName);
            } catch (Exception e10) {
                a.g("ForwardingRequestListener2", "InternalListener exception in onProducerStart", e10);
            }
        }
    }

    @Override // p002a3.d
    public final void d(V producerContext) {
        h.g(producerContext, "producerContext");
        Iterator it = this.f7108a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).d(producerContext);
            } catch (Exception e10) {
                a.g("ForwardingRequestListener2", "InternalListener exception in onRequestSuccess", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.W
    public final boolean e(V producerContext, String producerName) {
        h.g(producerContext, "producerContext");
        h.g(producerName, "producerName");
        ArrayList arrayList = this.f7108a;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((d) it.next()).e(producerContext, producerName)) {
                return true;
            }
        }
        return false;
    }

    @Override // p002a3.d
    public final void f(V producerContext) {
        h.g(producerContext, "producerContext");
        Iterator it = this.f7108a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).f(producerContext);
            } catch (Exception e10) {
                a.g("ForwardingRequestListener2", "InternalListener exception in onRequestCancellation", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.W
    public final void g(V v3, String str) {
        Iterator it = this.f7108a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).g(v3, str);
            } catch (Exception e10) {
                a.g("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithCancellation", e10);
            }
        }
    }

    @Override // p002a3.d
    public final void h(V producerContext, Throwable throwable) {
        h.g(producerContext, "producerContext");
        h.g(throwable, "throwable");
        Iterator it = this.f7108a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).h(producerContext, throwable);
            } catch (Exception e10) {
                a.g("ForwardingRequestListener2", "InternalListener exception in onRequestFailure", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.W
    public final void i(V v3, String str, Map map) {
        Iterator it = this.f7108a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).i(v3, str, map);
            } catch (Exception e10) {
                a.g("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e10);
            }
        }
    }

    @Override // p002a3.d
    public final void j(a0 a0Var) {
        Iterator it = this.f7108a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).j(a0Var);
            } catch (Exception e10) {
                a.g("ForwardingRequestListener2", "InternalListener exception in onRequestStart", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.W
    public final void k(V v3, String str, Throwable th, Map map) {
        Iterator it = this.f7108a.iterator();
        while (it.hasNext()) {
            try {
                ((d) it.next()).k(v3, str, th, map);
            } catch (Exception e10) {
                a.g("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithFailure", e10);
            }
        }
    }
}
