package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;

/* JADX INFO: renamed from: kotlinx.coroutines.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2058c extends j0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35078h = AtomicReferenceFieldUpdater.newUpdater(C2058c.class, Object.class, "_disposer$volatile");
    private volatile /* synthetic */ Object _disposer$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2122k f35079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public N f35080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C2062e f35081g;

    public C2058c(C2062e c2062e, C2122k c2122k) {
        this.f35081g = c2062e;
        this.f35079e = c2122k;
    }

    @Override // kotlinx.coroutines.InterfaceC2063e0
    public final void a(Throwable th) {
        C2122k c2122k = this.f35079e;
        if (th != null) {
            c2122k.getClass();
            com.ugreen.unisdk.h6magic.custom.ota.e eVarE = c2122k.E(null, new C2130t(th, false));
            if (eVarE != null) {
                c2122k.u(eVarE);
                C2060d c2060d = (C2060d) f35078h.get(this);
                if (c2060d != null) {
                    c2060d.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C2062e.f35148b;
        C2062e c2062e = this.f35081g;
        if (atomicIntegerFieldUpdater.decrementAndGet(c2062e) == 0) {
            G[] gArr = c2062e.f35149a;
            ArrayList arrayList = new ArrayList(gArr.length);
            for (G g3 : gArr) {
                arrayList.add(g3.c());
            }
            c2122k.resumeWith(Result.m708constructorimpl(arrayList));
        }
    }
}
