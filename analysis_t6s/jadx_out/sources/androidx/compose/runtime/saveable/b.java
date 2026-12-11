package androidx.compose.runtime.saveable;

import androidx.compose.runtime.InterfaceC0710u0;
import androidx.compose.runtime.T;
import androidx.compose.runtime.snapshots.n;
import com.google.common.reflect.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements l, InterfaceC0710u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f10879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f10880b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f10881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f10882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f f10883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p051dc.a f10884g = new p051dc.a() { // from class: androidx.compose.runtime.saveable.SaveableHolder$valueProvider$1
        {
            super(0);
        }

        @Override // p051dc.a
        public final Object invoke() {
            b bVar = this.this$0;
            j jVar = bVar.f10879a;
            Object obj = bVar.f10881d;
            if (obj != null) {
                return jVar.e(bVar, obj);
            }
            throw new IllegalArgumentException("Value should be initialized");
        }
    };

    public b(j jVar, g gVar, String str, Object obj, Object[] objArr) {
        this.f10879a = jVar;
        this.f10880b = gVar;
        this.c = str;
        this.f10881d = obj;
        this.f10882e = objArr;
    }

    public final void a() {
        String strA;
        g gVar = this.f10880b;
        if (this.f10883f != null) {
            throw new IllegalArgumentException(("entry(" + this.f10883f + ") is not null").toString());
        }
        if (gVar != null) {
            p051dc.a aVar = this.f10884g;
            Object objInvoke = aVar.invoke();
            if (objInvoke == null || gVar.c(objInvoke)) {
                this.f10883f = gVar.e(this.c, aVar);
                return;
            }
            if (objInvoke instanceof n) {
                n nVar = (n) objInvoke;
                if (nVar.c() == T.c || nVar.c() == T.f10671f || nVar.c() == T.f10669d) {
                    strA = "MutableState containing " + nVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strA = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strA = a.a(objInvoke);
            }
            throw new IllegalArgumentException(strA);
        }
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void b() {
        a();
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void c() {
        f fVar = this.f10883f;
        if (fVar != null) {
            ((x) fVar).I();
        }
    }

    @Override // androidx.compose.runtime.InterfaceC0710u0
    public final void d() {
        f fVar = this.f10883f;
        if (fVar != null) {
            ((x) fVar).I();
        }
    }
}
