package p161m8;

import Ne.d;
import Ob.g;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f35897a = new b();

    @Override // Ob.g
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        h.g(it, "it");
        Ne.b bVar = d.f3853a;
        bVar.o("Fc#ProtocolQueue");
        bVar.k(it, "protocolRawChannel onError", new Object[0]);
    }
}
