package R2;

import B4.RunnableC0163c;
import Z2.g;
import android.os.Looper;
import android.util.Pair;
import com.facebook.imagepipeline.producers.AbstractC1079c;
import com.facebook.imagepipeline.producers.AbstractC1082f;
import com.facebook.imagepipeline.producers.AbstractC1100y;
import com.facebook.imagepipeline.producers.C1081e;
import com.facebook.imagepipeline.producers.F;
import com.facebook.imagepipeline.producers.InterfaceC1088l;
import com.facebook.imagepipeline.producers.L;
import com.facebook.imagepipeline.producers.P;
import com.facebook.imagepipeline.producers.Q;
import com.facebook.imagepipeline.producers.Y;
import com.facebook.imagepipeline.producers.c0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.Future;
import kotlin.jvm.internal.h;
import okhttp3.Call;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends AbstractC1082f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4438b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(int i3, Object obj, Object obj2) {
        this.f4437a = i3;
        this.f4438b = obj;
        this.c = obj2;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1082f
    public final void a() {
        boolean zRemove;
        ArrayList arrayList;
        C1081e c1081e;
        ArrayList arrayListL;
        ArrayList arrayListJ;
        g gVar;
        switch (this.f4437a) {
            case 0:
                Call call = (Call) this.f4438b;
                if (h.b(Looper.myLooper(), Looper.getMainLooper())) {
                    ((d) this.c).cancellationExecutor.execute(new RunnableC0163c(call, 18));
                    return;
                } else {
                    call.cancel();
                    return;
                }
            case 1:
                if (((Future) this.f4438b).cancel(false)) {
                    AbstractC1100y abstractC1100y = (AbstractC1100y) ((Q) this.c).f20120a;
                    abstractC1100y.a().g(abstractC1100y.f20211b, "NetworkFetchProducer");
                    ((AbstractC1079c) abstractC1100y.f20210a).c();
                    return;
                }
                return;
            case 2:
                synchronized (((P) this.c)) {
                    try {
                        zRemove = ((P) this.c).f20114b.remove((Pair) this.f4438b);
                        arrayList = null;
                        if (!zRemove) {
                            c1081e = null;
                            arrayListL = null;
                        } else if (((P) this.c).f20114b.isEmpty()) {
                            c1081e = ((P) this.c).f20117f;
                            arrayListL = null;
                        } else {
                            ArrayList arrayListK = ((P) this.c).k();
                            arrayListL = ((P) this.c).l();
                            arrayListJ = ((P) this.c).j();
                            c1081e = null;
                            arrayList = arrayListK;
                        }
                        arrayListJ = arrayListL;
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                C1081e.c(arrayList);
                C1081e.d(arrayListL);
                C1081e.b(arrayListJ);
                if (c1081e != null) {
                    c1081e.e();
                }
                if (zRemove) {
                    ((AbstractC1079c) ((InterfaceC1088l) ((Pair) this.f4438b).first)).c();
                    return;
                }
                return;
            case 3:
                Y y6 = (Y) this.c;
                F f10 = y6.f20132g;
                synchronized (f10) {
                    gVar = f10.f20086e;
                    f10.f20086e = null;
                    f10.f20087f = 0;
                    break;
                }
                g.c(gVar);
                y6.f20131f = true;
                ((AbstractC1079c) ((InterfaceC1088l) this.f4438b)).c();
                return;
            default:
                ((L) this.f4438b).a();
                Q q3 = (Q) ((c0) this.c).c;
                L l3 = (L) this.f4438b;
                synchronized (q3) {
                    ((ArrayDeque) q3.f20121b).remove(l3);
                }
                return;
        }
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1082f
    public void b() {
        switch (this.f4437a) {
            case 2:
                C1081e.b(((P) this.c).j());
                break;
            case 3:
                Y y6 = (Y) this.c;
                if (((C1081e) y6.f20130e).f()) {
                    y6.f20132g.c();
                }
                break;
        }
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1082f
    public void c() {
        switch (this.f4437a) {
            case 2:
                C1081e.c(((P) this.c).k());
                break;
        }
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1082f
    public void d() {
        switch (this.f4437a) {
            case 2:
                C1081e.d(((P) this.c).l());
                break;
        }
    }

    public /* synthetic */ c(Object obj, int i3, Object obj2, boolean z10) {
        this.f4437a = i3;
        this.c = obj;
        this.f4438b = obj2;
    }
}
