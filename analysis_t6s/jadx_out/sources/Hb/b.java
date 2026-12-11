package Hb;

import androidx.compose.foundation.text.o;
import io.mimi.sdk.ux.flow.n;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f2529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2530b;

    public b(n nVar) {
        this.f2529a = nVar;
        this.f2530b = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return h.b(this.f2529a, bVar.f2529a) && h.b(this.f2530b, bVar.f2530b);
    }

    public final int hashCode() {
        return this.f2530b.hashCode() + (this.f2529a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseSimpleStepData(data=");
        sb2.append(this.f2529a);
        sb2.append(", subtitle=");
        return o.t(sb2, this.f2530b, ')');
    }

    public b(n nVar, String str) {
        this.f2529a = nVar;
        this.f2530b = str;
    }
}
