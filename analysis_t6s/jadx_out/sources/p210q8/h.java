package p210q8;

import Nb.AbstractC0241a;
import Nb.o;
import Nb.y;
import com.google.android.exoplayer2.P;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuMode;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuState;
import io.reactivex.rxjava3.internal.functions.c;
import io.reactivex.rxjava3.internal.operators.completable.d;
import io.reactivex.rxjava3.internal.operators.observable.C1880n;
import io.reactivex.rxjava3.internal.operators.observable.C1882p;
import io.reactivex.rxjava3.internal.operators.observable.C1884s;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import io.reactivex.rxjava3.internal.operators.observable.J;
import io.reactivex.rxjava3.schedulers.e;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import p045d6.m;
import p045d6.w;
import p045d6.x;
import p082g1.a;
import p115i8.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Ob.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f37443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FcDfuManager$DfuMode f37444b;
    public final /* synthetic */ boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f37445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f37446e;

    public h(i iVar, FcDfuManager$DfuMode fcDfuManager$DfuMode, boolean z10, boolean z11, boolean z12) {
        this.f37443a = iVar;
        this.f37444b = fcDfuManager$DfuMode;
        this.c = z10;
        this.f37445d = z11;
        this.f37446e = z12;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        AbstractC0241a abstractC0241aC;
        d fileDevice = (d) obj;
        kotlin.jvm.internal.h.g(fileDevice, "fileDevice");
        i iVar = this.f37443a;
        iVar.f37451f.onNext(new b(FcDfuManager$DfuState.DFU_ING, -1));
        o c1891z = new C1891z(iVar.a(this.f37444b).a(fileDevice.f37434a, fileDevice.f37435b, this.c), new a(iVar, 14), 0);
        if (!this.f37445d && !this.f37446e) {
            c1891z = new C1884s(new C1880n(0, c1891z, o.s(3500L, TimeUnit.MILLISECONDS, e.f33111b)), new P(iVar, 25), c.c);
        }
        J j = new J(new C1882p(c1891z, new a(iVar, 2), 0));
        b bVar = iVar.c.f14163f.f3454v;
        if (bVar == null) {
            abstractC0241aC = d.f32758a;
        } else {
            x xVar = bVar.f31127a;
            UUID uuidFromString = UUID.fromString("00006287-3c17-d293-8e48-14fe2e4da212");
            UUID uuidFromString2 = UUID.fromString("00006487-3c17-d293-8e48-14fe2e4da212");
            y yVarA = xVar.a();
            m mVar = new m(2, uuidFromString);
            yVarA.getClass();
            abstractC0241aC = new io.reactivex.rxjava3.internal.operators.completable.c(new io.reactivex.rxjava3.internal.operators.single.d(new io.reactivex.rxjava3.internal.operators.single.d(yVarA, mVar, 0).d(new m(3, uuidFromString2)), new w(xVar, new byte[]{7, 6, 0, 17, 0, 0, 0, -12, 1}, 1), 0), 5).c(new p161m8.a(1));
        }
        return new io.reactivex.rxjava3.internal.operators.completable.a(abstractC0241aC, g.f37442a, 3).b(j);
    }
}
