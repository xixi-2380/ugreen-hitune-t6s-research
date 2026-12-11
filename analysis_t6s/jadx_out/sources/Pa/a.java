package Pa;

import Zc.e;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.L;
import kotlinx.coroutines.android.d;
import kotlinx.coroutines.internal.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2133w f4108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2133w f4109b;
    public final AbstractC2133w c;

    public a() {
        e eVar = L.f35054a;
        d Main = m.f35302a;
        Zc.d IO = L.f35055b;
        e Default = L.f35054a;
        h.g(Main, "Main");
        h.g(IO, "IO");
        h.g(Default, "Default");
        this.f4108a = Main;
        this.f4109b = IO;
        this.c = Default;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f4108a, aVar.f4108a) && h.b(this.f4109b, aVar.f4109b) && h.b(this.c, aVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f4109b.hashCode() + (this.f4108a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DispatcherProvider(Main=" + this.f4108a + ", IO=" + this.f4109b + ", Default=" + this.c + ')';
    }
}
