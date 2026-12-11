package A7;

import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.k;
import com.squareup.moshi.n;
import com.squareup.moshi.o;
import com.squareup.moshi.r;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f127b;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.lottie.parser.moshi.a f129e = com.airbnb.lottie.parser.moshi.a.b("testType");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.airbnb.lottie.parser.moshi.a f130f;

    public c(List list, List list2, ArrayList arrayList, boolean z10) {
        this.f126a = list;
        this.f127b = list2;
        this.c = arrayList;
        this.f128d = z10;
        this.f130f = com.airbnb.lottie.parser.moshi.a.b((String[]) list.toArray(new String[0]));
    }

    @Override // com.squareup.moshi.k
    public final Object a(n nVar) throws IOException {
        o oVar = (o) nVar;
        oVar.getClass();
        o oVar2 = new o(oVar);
        oVar2.f25996f = false;
        try {
            int iG = g(oVar2);
            oVar2.close();
            if (iG != -1) {
                return ((k) this.c.get(iG)).a(nVar);
            }
            nVar.c0();
            return null;
        } catch (Throwable th) {
            oVar2.close();
            throw th;
        }
    }

    @Override // com.squareup.moshi.k
    public final void f(r rVar, Object obj) {
        Class<?> cls = obj.getClass();
        List list = this.f127b;
        int iIndexOf = list.indexOf(cls);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException("Expected one of " + list + " but found " + obj + ", a " + obj.getClass() + ". Register this subtype.");
        }
        k kVar = (k) this.c.get(iIndexOf);
        rVar.c();
        rVar.l("testType");
        rVar.v((String) this.f126a.get(iIndexOf));
        int iN = rVar.n();
        if (iN != 5 && iN != 3 && iN != 2 && iN != 1) {
            throw new IllegalStateException("Nesting problem.");
        }
        int i3 = rVar.f26014h;
        rVar.f26014h = rVar.f26008a;
        kVar.f(rVar, obj);
        rVar.f26014h = i3;
        rVar.d();
    }

    public final int g(o oVar) throws IOException {
        oVar.c();
        while (oVar.m()) {
            if (oVar.F(this.f129e) != -1) {
                int iJ = oVar.J(this.f130f);
                if (iJ != -1 || this.f128d) {
                    return iJ;
                }
                throw new JsonDataException("Expected one of " + this.f126a + " for key 'testType' but found '" + oVar.w() + "'. Register a subtype for this label.");
            }
            oVar.b0();
            oVar.c0();
        }
        throw new JsonDataException("Missing label for testType");
    }

    public final String toString() {
        return "PolymorphicJsonAdapter(testType)";
    }
}
