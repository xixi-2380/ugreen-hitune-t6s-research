package F8;

import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.topstep.fitcloud.sdk.exception.FcDfuException;
import com.topstep.fitcloud.sdk.v2.ota.FcACKTypeInfo;
import io.reactivex.rxjava3.internal.operators.flowable.C1866m;
import io.reactivex.rxjava3.internal.operators.flowable.E;
import io.reactivex.rxjava3.internal.operators.flowable.M;
import io.reactivex.rxjava3.internal.operators.flowable.t;
import io.reactivex.rxjava3.internal.operators.flowable.x;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Ob.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f1730b;
    public final /* synthetic */ Nb.p c;

    public /* synthetic */ f(h hVar, Nb.p pVar, int i3) {
        this.f1729a = i3;
        this.f1730b = hVar;
        this.c = pVar;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        C1866m c1866m;
        int i3 = this.f1729a;
        Nb.p pVar = this.c;
        h hVar = this.f1730b;
        int i10 = 0;
        switch (i3) {
            case 0:
                Pair pair = (Pair) obj;
                kotlin.jvm.internal.h.g(pair, "<name for destructuring parameter 0>");
                Throwable th = (Throwable) pair.component1();
                int iIntValue = ((Number) pair.component2()).intValue();
                Ne.b bVar = Ne.d.f3853a;
                bVar.o("Fc#OtaDfuProcess");
                bVar.l("error = " + th + "  retryCount = " + iIntValue, new Object[0]);
                if ((th instanceof BleDisconnectedException) && iIntValue < 12) {
                    q qVar = hVar.f1737b;
                    if (qVar != null) {
                        qVar.a();
                    }
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    int i11 = Nb.g.f3826a;
                    io.reactivex.rxjava3.internal.schedulers.d dVar = io.reactivex.rxjava3.schedulers.e.f33111b;
                    Objects.requireNonNull(timeUnit, "unit is null");
                    Objects.requireNonNull(dVar, "scheduler is null");
                    return new E(Math.max(0L, 5000L), dVar);
                }
                if (iIntValue >= 12) {
                    pVar.tryOnError(p021b8.c.d(FcDfuException.Companion, FcACKTypeInfo.OTA_UNKNOWN.getValue(), "OTA_UNKNOWN"));
                    int i12 = Nb.g.f3826a;
                    Objects.requireNonNull(th, "throwable is null");
                    c1866m = new C1866m(new io.reactivex.rxjava3.internal.functions.b(th), 1);
                } else {
                    pVar.tryOnError(p021b8.c.d(FcDfuException.Companion, FcACKTypeInfo.OTA_ACK_OTHER_ERROR.getValue(), "OTA_ACK_OTHER_ERROR"));
                    int i13 = Nb.g.f3826a;
                    Objects.requireNonNull(th, "throwable is null");
                    c1866m = new C1866m(new io.reactivex.rxjava3.internal.functions.b(th), 1);
                }
                return c1866m;
            default:
                Nb.g errors = (Nb.g) obj;
                kotlin.jvm.internal.h.g(errors, "errors");
                int i14 = Nb.g.f3826a;
                if (((long) 0) + ((long) 12) > 2147483647L) {
                    throw new IllegalArgumentException("Integer overflow");
                }
                t tVar = new t();
                p045d6.h hVar2 = new p045d6.h(12);
                int i15 = Nb.g.f3826a;
                Ae.b[] bVarArr = {errors, tVar};
                io.reactivex.rxjava3.internal.functions.c.a(i15, "bufferSize");
                return new x(new M(bVarArr, hVar2, i15).a(new f(hVar, pVar, i10)));
        }
    }
}
