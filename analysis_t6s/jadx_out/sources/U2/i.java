package U2;

import Z1.p;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.ui.node.U;
import b3.s;
import b3.t;
import com.facebook.imagepipeline.core.DownsampleMode;
import com.facebook.imagepipeline.producers.A;
import com.facebook.imagepipeline.producers.AbstractC1080d;
import java.util.Set;
import kotlin.collections.EmptySet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.f f5111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p206q2.a f5112b;
    public final com.facebook.imagepipeline.cache.g c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f5113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DownsampleMode f5114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f5115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.h f5116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f5117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.m f5118i;
    public final com.facebook.datasource.e j;
    public final com.facebook.cache.disk.e k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final w2.c f5119l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AbstractC1080d f5120m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final U f5121n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final G1.d f5122o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Set f5123p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final EmptySet f5124q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final EmptySet f5125r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f5126s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final com.facebook.cache.disk.e f5127t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final E4.c f5128u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f5129v;
    public final p192p2.c w;
    public final p031c5.e x;

    public i(h hVar) {
        com.facebook.imagepipeline.cache.g gVar;
        com.facebook.imagepipeline.cache.m mVar;
        p058e3.a.s();
        p pVar = hVar.f5108g;
        pVar.getClass();
        this.f5128u = new E4.c(pVar);
        Object systemService = hVar.f5103a.getSystemService("activity");
        if (systemService == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f5111a = new com.facebook.imagepipeline.cache.f((ActivityManager) systemService);
        this.f5112b = new p206q2.a(14);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        synchronized (com.facebook.imagepipeline.cache.g.class) {
            try {
                if (com.facebook.imagepipeline.cache.g.f20047b == null) {
                    com.facebook.imagepipeline.cache.g.f20047b = new com.facebook.imagepipeline.cache.g(0);
                }
                gVar = com.facebook.imagepipeline.cache.g.f20047b;
            } catch (Throwable th) {
                throw th;
            }
        }
        kotlin.jvm.internal.h.f(gVar, "getInstance(...)");
        this.c = gVar;
        Context context = hVar.f5103a;
        if (context == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f5113d = context;
        this.f5114e = hVar.f5104b;
        this.f5116g = new com.facebook.imagepipeline.cache.h();
        synchronized (com.facebook.imagepipeline.cache.m.class) {
            try {
                if (com.facebook.imagepipeline.cache.m.f20061b == null) {
                    com.facebook.imagepipeline.cache.m.f20061b = new com.facebook.imagepipeline.cache.m(0);
                }
                mVar = com.facebook.imagepipeline.cache.m.f20061b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        kotlin.jvm.internal.h.f(mVar, "getInstance(...)");
        this.f5118i = mVar;
        this.j = p242t2.g.f37726a;
        Context context2 = hVar.f5103a;
        p058e3.a.s();
        com.facebook.cache.disk.e eVar = new com.facebook.cache.disk.e(new com.facebook.cache.disk.b(context2));
        this.k = eVar;
        w2.c cVarR = w2.c.r();
        kotlin.jvm.internal.h.f(cVarR, "getInstance(...)");
        this.f5119l = cVarR;
        int i3 = hVar.f5107f;
        i3 = i3 < 0 ? 30000 : i3;
        p058e3.a.s();
        AbstractC1080d abstractC1080d = hVar.c;
        this.f5120m = abstractC1080d == null ? new A(i3) : abstractC1080d;
        t tVar = new t(new com.facebook.imagepipeline.cache.g(12));
        this.f5121n = new U(tVar);
        this.f5122o = new G1.d(17);
        Set set = hVar.f5105d;
        this.f5123p = set == null ? EmptySet.INSTANCE : set;
        EmptySet emptySet = EmptySet.INSTANCE;
        this.f5124q = emptySet;
        this.f5125r = emptySet;
        this.f5126s = hVar.f5106e;
        this.f5127t = eVar;
        this.f5117h = new a(tVar.c.f13840d);
        this.f5129v = hVar.f5109h;
        this.w = hVar.f5110i;
        this.x = new p031c5.e();
        this.f5115f = new e(new s(6), this);
        p058e3.a.s();
    }
}
