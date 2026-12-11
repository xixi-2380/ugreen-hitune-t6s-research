package Q8;

import android.content.Context;
import com.google.common.reflect.x;
import okhttp3.Call;
import p210q8.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Ob.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4297b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(int i3, Object obj, Object obj2) {
        this.f4296a = i3;
        this.f4297b = obj;
        this.c = obj2;
    }

    @Override // Ob.f
    public final void cancel() {
        switch (this.f4296a) {
            case 0:
                x this$0 = (x) this.f4297b;
                k broadcastReceiver = (k) this.c;
                kotlin.jvm.internal.h.g(this$0, "this$0");
                kotlin.jvm.internal.h.g(broadcastReceiver, "$broadcastReceiver");
                ((Context) this$0.f22065b).unregisterReceiver(broadcastReceiver);
                break;
            case 1:
                Context context = (Context) this.f4297b;
                h receiver = (h) this.c;
                kotlin.jvm.internal.h.g(context, "$context");
                kotlin.jvm.internal.h.g(receiver, "$receiver");
                context.unregisterReceiver(receiver);
                break;
            case 2:
                Context context2 = (Context) this.f4297b;
                h receiver2 = (h) this.c;
                kotlin.jvm.internal.h.g(context2, "$context");
                kotlin.jvm.internal.h.g(receiver2, "$receiver");
                context2.unregisterReceiver(receiver2);
                break;
            case 3:
                String url = (String) this.f4297b;
                Call call = (Call) this.c;
                kotlin.jvm.internal.h.g(url, "$url");
                kotlin.jvm.internal.h.g(call, "$call");
                Ne.d.f3853a.e("cancel download:".concat(url), new Object[0]);
                call.cancel();
                break;
            default:
                q qVar = (q) this.f4297b;
                Oe.b bVar = (Oe.b) this.c;
                Ne.b bVar2 = Ne.d.f3853a;
                bVar2.o("Fc#DfuProcess8762C");
                bVar2.l("dfuAdapter cancel", new Object[0]);
                p127j7.b bVar3 = qVar.f37464a;
                if (kotlin.jvm.internal.h.b(bVar3.f33483f, bVar)) {
                    bVar3.f33483f = null;
                    bVar3.d();
                    V6.a aVar = bVar3.f33489n;
                    if (aVar != null) {
                        aVar.g();
                    }
                }
                break;
        }
    }
}
