package p019b6;

import G1.d;
import Z5.i;
import Z5.j;
import p032c6.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f13891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G1.b f13892b;

    public f(b bVar, G1.b bVar2) {
        this.f13891a = bVar;
        this.f13892b = bVar2;
    }

    public final d a(String str) {
        j jVar = this.f13891a.get(str);
        if (jVar != null) {
            return jVar.a();
        }
        synchronized (this.f13891a) {
            try {
                j jVar2 = this.f13891a.get(str);
                if (jVar2 != null) {
                    return jVar2.a();
                }
                d dVar = (d) this.f13892b.get();
                str.getClass();
                dVar.getClass();
                j jVar3 = new j((i) dVar.f2105b, str);
                d dVarA = jVar3.a();
                b bVar = this.f13891a;
                bVar.getClass();
                bVar.c(str, jVar3);
                return dVarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
