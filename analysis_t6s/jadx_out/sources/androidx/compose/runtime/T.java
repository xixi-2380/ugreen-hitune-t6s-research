package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class T implements kotlin.coroutines.g, L0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ T f10668b = new T(0);
    public static final T c = new T(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final T f10669d = new T(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final T f10670e = new T(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final T f10671f = new T(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10672a;

    public /* synthetic */ T(int i3) {
        this.f10672a = i3;
    }

    public static final void b(T t3) {
        kotlinx.coroutines.flow.U0 u3;
        p296z.e eVar;
        C.b bVar;
        kotlinx.coroutines.flow.U0 u5 = C0701s0.x;
        do {
            u3 = C0701s0.x;
            eVar = (p296z.e) u3.getValue();
            bVar = (C.b) eVar;
            A.c cVarG = bVar.c;
            C.a aVar = (C.a) cVarG.get(t3);
            if (aVar != null) {
                Object obj = aVar.f513a;
                Object obj2 = aVar.f514b;
                A.o oVar = cVarG.c;
                A.o oVarV = oVar.v(t3 != null ? t3.hashCode() : 0, 0, t3);
                if (oVar != oVarV) {
                    cVarG = oVarV == null ? A.c.f9e : new A.c(oVarV, cVarG.f10d - 1);
                }
                D.b bVar2 = D.b.f789a;
                if (obj != bVar2) {
                    Object obj3 = cVarG.get(obj);
                    kotlin.jvm.internal.h.d(obj3);
                    cVarG = cVarG.g(obj, new C.a(((C.a) obj3).f513a, obj2));
                }
                if (obj2 != bVar2) {
                    Object obj4 = cVarG.get(obj2);
                    kotlin.jvm.internal.h.d(obj4);
                    cVarG = cVarG.g(obj2, new C.a(obj, ((C.a) obj4).f514b));
                }
                Object obj5 = obj != bVar2 ? bVar.f516a : obj2;
                if (obj2 != bVar2) {
                    obj = bVar.f517b;
                }
                bVar = new C.b(obj5, obj, cVarG);
            }
            if (eVar == bVar) {
                return;
            }
        } while (!u3.j(eVar, bVar));
    }

    @Override // androidx.compose.runtime.L0
    public boolean a(Object obj, Object obj2) {
        switch (this.f10672a) {
            case 1:
                return false;
            case 2:
                return obj == obj2;
            default:
                return kotlin.jvm.internal.h.b(obj, obj2);
        }
    }

    public String toString() {
        switch (this.f10672a) {
            case 1:
                return "NeverEqualPolicy";
            case 2:
                return "ReferentialEqualityPolicy";
            case 3:
            default:
                return super.toString();
            case 4:
                return "StructuralEqualityPolicy";
            case 5:
                return "Empty";
        }
    }
}
