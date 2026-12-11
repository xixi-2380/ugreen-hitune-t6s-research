package G2;

import B4.C0165e;
import U2.g;
import U2.i;
import U2.j;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import p242t2.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f2122b;
    public final He.d c;

    public e(Context context, C0165e c0165e) {
        I2.b bVar;
        j jVar = j.f5130o;
        p242t2.g.d(jVar, "ImagePipelineFactory was not initialized!");
        this.f2121a = context;
        g gVarE = jVar.e();
        this.f2122b = gVarE;
        He.d dVar = new He.d();
        this.c = dVar;
        Resources resources = context.getResources();
        synchronized (I2.b.class) {
            try {
                if (I2.b.f2612f == null) {
                    I2.b.f2612f = new I2.b(0);
                }
                bVar = I2.b.f2612f;
            } catch (Throwable th) {
                throw th;
            }
        }
        jVar.a();
        com.facebook.imagepipeline.cache.g gVar = ((i) jVar.f5133b).f5128u.f1245a ? new com.facebook.imagepipeline.cache.g(20) : null;
        if (p219r2.d.f37504b == null) {
            p219r2.d.f37504b = new p219r2.d(new Handler(Looper.getMainLooper()));
        }
        p219r2.d dVar2 = p219r2.d.f37504b;
        com.facebook.imagepipeline.cache.j jVar2 = gVarE.f5099f;
        com.facebook.datasource.e eVar = (com.facebook.datasource.e) c0165e.f234b;
        dVar.f2552a = resources;
        dVar.f2553b = bVar;
        dVar.c = gVar;
        dVar.f2554d = dVar2;
        dVar.f2555e = jVar2;
        dVar.f2556f = eVar;
    }

    @Override // p242t2.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final d get() {
        return new d(this.f2121a, this.c, this.f2122b);
    }
}
