package D4;

import android.os.Handler;
import com.google.android.exoplayer2.b0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f915b;

    public /* synthetic */ u(Handler handler, b0 b0Var) {
        this.f914a = handler;
        this.f915b = b0Var;
    }

    public void a(A3.e eVar) {
        synchronized (eVar) {
        }
        Handler handler = this.f914a;
        if (handler != null) {
            handler.post(new N3.j(this, eVar, 1));
        }
    }
}
