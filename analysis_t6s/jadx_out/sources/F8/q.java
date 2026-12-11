package F8;

import java.util.UUID;
import p045d6.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final UUID f1768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final UUID f1769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final UUID f1770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static io.reactivex.rxjava3.subjects.c f1771h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p034c8.e f1772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o f1773b;
    public p115i8.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x f1774d;

    static {
        UUID uuidFromString = UUID.fromString("00009966-3c17-d293-8e48-14fe2e4da212");
        kotlin.jvm.internal.h.f(uuidFromString, "fromString(\"00009966-3c17-d293-8e48-14fe2e4da212\")");
        f1768e = uuidFromString;
        UUID uuidFromString2 = UUID.fromString("0000ffb1-0000-1000-8000-00805f9b34fb");
        kotlin.jvm.internal.h.f(uuidFromString2, "fromString(\"0000ffb1-0000-1000-8000-00805f9b34fb\")");
        f1769f = uuidFromString2;
        UUID uuidFromString3 = UUID.fromString("0000ffb2-0000-1000-8000-00805f9b34fb");
        kotlin.jvm.internal.h.f(uuidFromString3, "fromString(\"0000ffb2-0000-1000-8000-00805f9b34fb\")");
        f1770g = uuidFromString3;
        f1771h = io.reactivex.rxjava3.subjects.c.v();
    }

    public q(p034c8.e connector) {
        kotlin.jvm.internal.h.g(connector, "connector");
        this.f1772a = connector;
    }

    public final void a() {
        p115i8.b bVar;
        p115i8.b bVar2 = this.f1772a.f14163f.f3454v;
        this.c = bVar2;
        this.f1774d = bVar2 != null ? bVar2.f31127a : null;
        Ne.b bVar3 = Ne.d.f3853a;
        StringBuilder sbM = androidx.media3.common.d.m(bVar3, "Fc#OtaManager===", "mtuMaxBatchSize = ");
        p115i8.b bVar4 = this.c;
        sbM.append(bVar4 != null ? Integer.valueOf(bVar4.c) : null);
        bVar3.e(sbM.toString(), new Object[0]);
        x xVar = this.f1774d;
        if (xVar == null || (bVar = this.c) == null) {
            return;
        }
        this.f1773b = new o(xVar, bVar.c);
    }
}
