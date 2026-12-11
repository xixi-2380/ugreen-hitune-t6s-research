package F8;

import Nb.r;
import Nb.y;
import com.topstep.fitcloud.sdk.v2.ota.FcACKTypeInfo;
import com.topstep.fitcloud.sdk.v2.ota.FcOtaAckException;
import io.reactivex.rxjava3.internal.operators.flowable.w;
import io.reactivex.rxjava3.internal.operators.observable.C1873g;
import io.reactivex.rxjava3.internal.operators.observable.C1875i;
import io.reactivex.rxjava3.internal.operators.observable.C1880n;
import io.reactivex.rxjava3.internal.operators.observable.C1882p;
import io.reactivex.rxjava3.internal.operators.observable.C1889x;
import io.reactivex.rxjava3.internal.operators.observable.J;
import io.reactivex.rxjava3.internal.util.ErrorMode;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p045d6.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f1753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1754b;
    public Nb.o c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f1757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f1758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1759h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1760i;
    public final ArrayList j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1761l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f1762m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1763n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final io.reactivex.rxjava3.subjects.f f1764o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b f1765p;

    public o(x rxBleConnection, int i3) {
        kotlin.jvm.internal.h.g(rxBleConnection, "rxBleConnection");
        this.f1753a = rxBleConnection;
        this.f1754b = i3;
        this.f1757f = new byte[0];
        this.f1758g = new byte[0];
        this.j = new ArrayList();
        this.f1762m = new byte[0];
        this.f1764o = new io.reactivex.rxjava3.subjects.f();
        this.f1765p = new b(FcACKTypeInfo.OTA_UPGRADE_ING);
    }

    public final void a(int i3) {
        b bVar = this.f1765p;
        if (bVar.f1723b == i3) {
            return;
        }
        Ne.b bVar2 = Ne.d.f3853a;
        bVar2.o("Fc#OtaManager===");
        bVar2.e("progress===%s", Integer.valueOf(i3));
        bVar.f1723b = i3;
        q.f1771h.onNext(bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(byte[] bArr) {
        r c1873g;
        if (bArr.length == 0) {
            io.reactivex.rxjava3.subjects.c cVar = q.f1771h;
            FcACKTypeInfo fcACKTypeInfo = FcACKTypeInfo.OTA_ACK_FILE_SIZE_ERROR;
            cVar.onNext(new b(fcACKTypeInfo));
            throw new FcOtaAckException(fcACKTypeInfo);
        }
        int i3 = this.k;
        ArrayList arrayList = this.j;
        if ((i3 == 0 && this.f1760i == 0) || bArr.length <= i3) {
            c(bArr).f();
            arrayList.clear();
            return;
        }
        int size = arrayList.size();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        C1882p c1882p = new C1882p(Nb.o.i(0L, com.bumptech.glide.d.P() ? 10L : 0L, TimeUnit.MILLISECONDS, io.reactivex.rxjava3.schedulers.e.c), new A.n(atomicInteger, size, 3), 3);
        l lVar = new l(atomicInteger, size, this);
        io.reactivex.rxjava3.internal.functions.c.a(2, "bufferSize");
        if (c1882p instanceof io.reactivex.rxjava3.operators.e) {
            Object obj = ((io.reactivex.rxjava3.operators.e) c1882p).get();
            c1873g = obj == null ? C1889x.f32992a : new C1880n(1, obj, lVar);
        } else {
            c1873g = new C1873g(c1882p, lVar, 2, ErrorMode.IMMEDIATE);
        }
        new C1875i(c1873g, 3).n(io.reactivex.rxjava3.internal.functions.c.f32733d, io.reactivex.rxjava3.internal.functions.c.f32734e, io.reactivex.rxjava3.internal.functions.c.c);
    }

    public final io.reactivex.rxjava3.internal.operators.completable.a c(byte[] bArr) {
        p206q2.a aVar = io.reactivex.rxjava3.internal.functions.c.f32735f;
        int length = bArr.length;
        x xVar = this.f1753a;
        int i3 = this.f1754b;
        if (length <= i3) {
            return new io.reactivex.rxjava3.internal.operators.completable.a(new io.reactivex.rxjava3.internal.operators.completable.c(new w(new io.reactivex.rxjava3.internal.operators.completable.k(new io.reactivex.rxjava3.internal.operators.completable.c(xVar.d(bArr, q.f1769f), 5))), 4).d(g.f1732d), aVar, 3);
        }
        p045d6.n nVar = (p045d6.n) xVar.c.get();
        nVar.f30066h = bArr;
        UUID uuid = q.f1769f;
        y yVarA = nVar.f30061b.a();
        p045d6.m mVar = new p045d6.m(0, uuid);
        yVarA.getClass();
        nVar.f30062d = new io.reactivex.rxjava3.internal.operators.single.d(yVarA, mVar, 0);
        nVar.f30063e = new A3.e(i3, 8);
        nVar.f30065g = new g(5);
        return new io.reactivex.rxjava3.internal.operators.completable.a(new J(nVar.a()).d(g.f1733e), aVar, 3);
    }

    public final void d() {
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("Fc#OtaManager===");
        bVar.e("retry otaFileOffset===%s", Integer.valueOf(this.f1761l));
        ArrayList arrayList = this.j;
        arrayList.clear();
        arrayList.addAll(kotlin.collections.p.O0(this.f1762m));
        b(this.f1762m);
    }
}
