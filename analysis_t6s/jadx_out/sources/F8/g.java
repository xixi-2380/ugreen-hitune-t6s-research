package F8;

import Nb.r;
import com.topstep.fitcloud.sdk.v2.ota.FcACKTypeInfo;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Ob.g, Z5.q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f1731b = new g(0);
    public static final g c = new g(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f1732d = new g(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f1733e = new g(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f1734f = new g(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1735a;

    public /* synthetic */ g(int i3) {
        this.f1735a = i3;
    }

    @Override // Ob.g
    public void accept(Object obj) {
        switch (this.f1735a) {
            case 0:
                Throwable it = (Throwable) obj;
                kotlin.jvm.internal.h.g(it, "it");
                Ne.b bVar = Ne.d.f3853a;
                bVar.o("Fc#OtaDfuProcess");
                bVar.m(it);
                break;
            case 1:
                Throwable error = (Throwable) obj;
                kotlin.jvm.internal.h.g(error, "error");
                Ne.b bVar2 = Ne.d.f3853a;
                bVar2.o("Fc#OtaManager===");
                bVar2.m(error);
                if (!(error instanceof TimeoutException)) {
                    q.f1771h.onNext(new b(FcACKTypeInfo.OTA_UNKNOWN));
                } else {
                    q.f1771h.onNext(new b(FcACKTypeInfo.OTA_ACK_TIMEOUT_ERROR));
                }
                break;
            case 2:
                Throwable it2 = (Throwable) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                Ne.b bVar3 = Ne.d.f3853a;
                bVar3.o("Fc#OtaManager===");
                bVar3.n(it2, "writeData", new Object[0]);
                break;
            case 3:
                Throwable it3 = (Throwable) obj;
                kotlin.jvm.internal.h.g(it3, "it");
                Ne.b bVar4 = Ne.d.f3853a;
                bVar4.o("Fc#OtaManager===");
                bVar4.n(it3, "writeData", new Object[0]);
                break;
            default:
                Throwable it4 = (Throwable) obj;
                kotlin.jvm.internal.h.g(it4, "it");
                Ne.b bVar5 = Ne.d.f3853a;
                bVar5.o("Fc#OtaManager===");
                bVar5.m(it4);
                break;
        }
    }

    @Override // Nb.s
    public r l(Nb.o oVar) {
        return oVar.g(n.f1750b, Integer.MAX_VALUE);
    }
}
