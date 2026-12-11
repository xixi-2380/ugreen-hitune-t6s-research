package p132k1;

import H4.j;
import bolts.ExecutorException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.unisdk.h6magic.custom.ota.e f33722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f33723b;
    public final /* synthetic */ Executor c;

    public e(com.ugreen.unisdk.h6magic.custom.ota.e eVar, d dVar, Executor executor) {
        this.f33722a = eVar;
        this.f33723b = dVar;
        this.c = executor;
    }

    @Override // p132k1.d
    public final void a(f fVar) {
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = this.f33722a;
        d dVar = this.f33723b;
        try {
            this.c.execute(new j(eVar, dVar, fVar, 9, false));
        } catch (Exception e10) {
            eVar.o(new ExecutorException(e10));
        }
    }
}
