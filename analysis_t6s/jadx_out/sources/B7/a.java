package B7;

import com.squareup.moshi.JsonReader$Token;
import com.squareup.moshi.k;
import com.squareup.moshi.n;
import com.squareup.moshi.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f339a;

    public a(k kVar) {
        this.f339a = kVar;
    }

    @Override // com.squareup.moshi.k
    public final Object a(n nVar) {
        if (nVar.B() != JsonReader$Token.NULL) {
            return this.f339a.a(nVar);
        }
        nVar.v();
        return null;
    }

    @Override // com.squareup.moshi.k
    public final void f(r rVar, Object obj) {
        if (obj == null) {
            rVar.m();
        } else {
            this.f339a.f(rVar, obj);
        }
    }

    public final String toString() {
        return this.f339a + ".nullSafe()";
    }
}
