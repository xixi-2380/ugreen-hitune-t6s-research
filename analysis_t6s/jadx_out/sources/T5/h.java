package T5;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f4846d = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f4847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f4848b;
    public final j c;

    public h(Context context, j jVar) {
        this.f4848b = context;
        this.c = jVar;
        jVar.getClass();
        this.f4847a = new g(this);
        new Thread(new M5.b(1)).start();
    }

    public static void a(h hVar, String str) {
        hVar.getClass();
        com.th3rdwave.safeareacontext.g.c0("MixpanelAPI.Messages", str + " (Thread " + Thread.currentThread().getId() + ")");
    }

    public static void b(h hVar, String str, Exception exc) {
        StringBuilder sbR = D0.c.r(str, " (Thread ");
        sbR.append(Thread.currentThread().getId());
        sbR.append(")");
        String string = sbR.toString();
        if (com.th3rdwave.safeareacontext.g.T(2)) {
            Log.v("MixpanelAPI.Messages", string, exc);
        }
    }
}
