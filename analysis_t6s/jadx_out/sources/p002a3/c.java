package p002a3;

import com.facebook.imagepipeline.request.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p252u2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f7109a;

    public c(Set set) {
        this.f7109a = new ArrayList(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (eVar != null) {
                this.f7109a.add(eVar);
            }
        }
    }

    public static void a(String str, Exception exc) {
        a.g("ForwardingRequestListener", str, exc);
    }

    @Override // p002a3.e
    public final void onProducerEvent(String str, String str2, String str3) {
        ArrayList arrayList = this.f7109a;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                ((e) arrayList.get(i3)).onProducerEvent(str, "NetworkFetchProducer", "intermediate_result");
            } catch (Exception e10) {
                a("InternalListener exception in onIntermediateChunkStart", e10);
            }
        }
    }

    @Override // p002a3.e
    public final void onProducerFinishWithCancellation(String str, String str2, Map map) {
        ArrayList arrayList = this.f7109a;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                ((e) arrayList.get(i3)).onProducerFinishWithCancellation(str, str2, null);
            } catch (Exception e10) {
                a("InternalListener exception in onProducerFinishWithCancellation", e10);
            }
        }
    }

    @Override // p002a3.e
    public final void onProducerFinishWithFailure(String str, String str2, Throwable th, Map map) {
        ArrayList arrayList = this.f7109a;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                ((e) arrayList.get(i3)).onProducerFinishWithFailure(str, str2, th, map);
            } catch (Exception e10) {
                a("InternalListener exception in onProducerFinishWithFailure", e10);
            }
        }
    }

    @Override // p002a3.e
    public final void onProducerFinishWithSuccess(String str, String str2, Map map) {
        ArrayList arrayList = this.f7109a;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                ((e) arrayList.get(i3)).onProducerFinishWithSuccess(str, str2, map);
            } catch (Exception e10) {
                a("InternalListener exception in onProducerFinishWithSuccess", e10);
            }
        }
    }

    @Override // p002a3.e
    public final void onProducerStart(String str, String str2) {
        ArrayList arrayList = this.f7109a;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                ((e) arrayList.get(i3)).onProducerStart(str, str2);
            } catch (Exception e10) {
                a("InternalListener exception in onProducerStart", e10);
            }
        }
    }

    @Override // p002a3.e
    public final void onRequestCancellation(String str) {
        ArrayList arrayList = this.f7109a;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                ((e) arrayList.get(i3)).onRequestCancellation(str);
            } catch (Exception e10) {
                a("InternalListener exception in onRequestCancellation", e10);
            }
        }
    }

    @Override // p002a3.e
    public final void onRequestFailure(b bVar, String str, Throwable th, boolean z10) {
        ArrayList arrayList = this.f7109a;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                ((e) arrayList.get(i3)).onRequestFailure(bVar, str, th, z10);
            } catch (Exception e10) {
                a("InternalListener exception in onRequestFailure", e10);
            }
        }
    }

    @Override // p002a3.e
    public final void onRequestStart(b bVar, Object obj, String str, boolean z10) {
        ArrayList arrayList = this.f7109a;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                ((e) arrayList.get(i3)).onRequestStart(bVar, obj, str, z10);
            } catch (Exception e10) {
                a("InternalListener exception in onRequestStart", e10);
            }
        }
    }

    @Override // p002a3.e
    public final void onRequestSuccess(b bVar, String str, boolean z10) {
        ArrayList arrayList = this.f7109a;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                ((e) arrayList.get(i3)).onRequestSuccess(bVar, str, z10);
            } catch (Exception e10) {
                a("InternalListener exception in onRequestSuccess", e10);
            }
        }
    }

    @Override // p002a3.e
    public final void onUltimateProducerReached(String str, String str2, boolean z10) {
        ArrayList arrayList = this.f7109a;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                ((e) arrayList.get(i3)).onUltimateProducerReached(str, str2, z10);
            } catch (Exception e10) {
                a("InternalListener exception in onProducerFinishWithSuccess", e10);
            }
        }
    }

    @Override // p002a3.e
    public final boolean requiresExtraMap(String str) {
        ArrayList arrayList = this.f7109a;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((e) arrayList.get(i3)).requiresExtraMap(str)) {
                return true;
            }
        }
        return false;
    }

    public c(e... eVarArr) {
        this.f7109a = new ArrayList(eVarArr.length);
        for (e eVar : eVarArr) {
            if (eVar != null) {
                this.f7109a.add(eVar);
            }
        }
    }
}
