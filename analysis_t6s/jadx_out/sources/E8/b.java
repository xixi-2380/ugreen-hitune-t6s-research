package E8;

import Nb.p;
import Nb.q;
import kotlin.reflect.jvm.internal.impl.load.java.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p161m8.d f1324b;
    public final /* synthetic */ p149l8.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f1325d;

    public /* synthetic */ b(p161m8.d dVar, p149l8.a aVar, z zVar, int i3) {
        this.f1323a = i3;
        this.f1324b = dVar;
        this.c = aVar;
        this.f1325d = zVar;
    }

    @Override // Nb.q
    public final void o(p pVar) {
        switch (this.f1323a) {
            case 0:
                p161m8.d fcProtocolQueue = this.f1324b;
                kotlin.jvm.internal.h.g(fcProtocolQueue, "$fcProtocolQueue");
                fcProtocolQueue.e(this.c, this.f1325d);
                pVar.onComplete();
                break;
            default:
                p161m8.d fcProtocolQueue2 = this.f1324b;
                kotlin.jvm.internal.h.g(fcProtocolQueue2, "$fcProtocolQueue");
                fcProtocolQueue2.e(this.c, this.f1325d);
                pVar.onComplete();
                break;
        }
    }
}
