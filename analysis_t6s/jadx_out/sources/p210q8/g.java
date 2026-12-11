package p210q8;

import Ne.b;
import Ne.d;
import Ob.i;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f37442a = new g();

    @Override // Ob.i
    public final boolean test(Object obj) {
        Throwable it = (Throwable) obj;
        h.g(it, "it");
        b bVar = d.f3853a;
        bVar.o("Fc#DfuManager");
        bVar.n(it, "sendPreOtaCommand failed, ignore", new Object[0]);
        return true;
    }
}
