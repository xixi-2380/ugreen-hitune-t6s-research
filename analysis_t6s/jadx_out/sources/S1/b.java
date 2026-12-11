package S1;

import C4.F;
import D4.t;
import R1.n;
import R1.r;
import R1.s;
import R1.x;
import android.content.Context;
import android.net.ConnectivityManager;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p071f2.g;
import p268w0.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements s, g, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4632a;

    public /* synthetic */ b(Context context, boolean z10) {
        this.f4632a = context;
    }

    @Override // R1.s
    public r C(x xVar) {
        return new n(this.f4632a, 2);
    }

    @Override // p268w0.h
    public void a(p078fc.b bVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new F("EmojiCompatInitializer", 1));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new t(22, this, bVar, threadPoolExecutor));
    }

    @Override // p071f2.g
    public Object get() {
        return (ConnectivityManager) this.f4632a.getSystemService("connectivity");
    }

    public b(Context context) {
        this.f4632a = context.getApplicationContext();
    }
}
