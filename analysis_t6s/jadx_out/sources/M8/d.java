package M8;

import com.topstep.wearkit.base.connector.ConnectorState;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Ob.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f3422b;
    public final /* synthetic */ int c;

    public /* synthetic */ d(j jVar, int i3, int i10) {
        this.f3421a = i10;
        this.f3422b = jVar;
        this.c = i3;
    }

    @Override // Ob.g
    public final void accept(Object obj) {
        switch (this.f3421a) {
            case 0:
                p115i8.b it = (p115i8.b) obj;
                kotlin.jvm.internal.h.g(it, "it");
                Ne.b bVar = Ne.d.f3853a;
                bVar.o(this.f3422b.f3443i);
                bVar.e("connectPrepared (Thread:%s)", Thread.currentThread().getName());
                j jVar = this.f3422b;
                int i3 = this.c;
                synchronized (jVar) {
                    try {
                        if (i3 == jVar.f3453u) {
                            jVar.f3454v = it;
                            jVar.a(ConnectorState.CONNECTED);
                            jVar.f3448p.set(0);
                            jVar.f3449q.set(0L);
                            jVar.f3455y = false;
                        } else {
                            bVar.o(jVar.f3443i);
                            bVar.l("connectPrepared connectId except:%d , but:%d", Integer.valueOf(i3), Integer.valueOf(jVar.f3453u));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                Throwable it2 = (Throwable) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                if ((it2 instanceof L8.j) || !this.f3422b.j.canRetryContinue()) {
                    j jVar2 = this.f3422b;
                    int i10 = this.c;
                    synchronized (jVar2) {
                        try {
                            if (i10 == jVar2.f3453u) {
                                jVar2.e(null);
                            } else {
                                Ne.b bVar2 = Ne.d.f3853a;
                                bVar2.o(jVar2.f3443i);
                                bVar2.l("connectError connectId except:%d , but:%d", Integer.valueOf(i10), Integer.valueOf(jVar2.f3453u));
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
