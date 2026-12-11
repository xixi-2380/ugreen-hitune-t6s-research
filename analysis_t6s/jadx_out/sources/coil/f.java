package coil;

import android.content.Context;
import android.graphics.Bitmap;
import coil.decode.ExifOrientationPolicy;
import coil.util.k;
import coil.util.n;
import coil.util.o;
import java.io.File;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.io.j;
import okhttp3.OkHttpClient;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final coil.request.b f14284b;
    public Lazy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Lazy f14285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Lazy f14286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f14287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f14288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n f14289h;

    public f(Context context) {
        this.f14283a = context.getApplicationContext();
        this.f14284b = coil.util.h.f14460a;
        this.c = null;
        this.f14285d = null;
        this.f14286e = null;
        this.f14287f = null;
        this.f14288g = null;
        this.f14289h = new n(true, true, true, 4, ExifOrientationPolicy.RESPECT_PERFORMANCE);
    }

    public final i a() {
        b bVar;
        Lazy lazyB = this.c;
        if (lazyB == null) {
            lazyB = kotlin.d.b(new p051dc.a() { // from class: coil.ImageLoader$Builder$build$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public final p191p1.d invoke() {
                    return new p191p1.a(this.this$0.f14283a).a();
                }
            });
        }
        Lazy lazy = lazyB;
        Lazy lazyB2 = this.f14285d;
        if (lazyB2 == null) {
            lazyB2 = kotlin.d.b(new p051dc.a() { // from class: coil.ImageLoader$Builder$build$2
                {
                    super(0);
                }

                @Override // p051dc.a
                public final coil.disk.b invoke() {
                    coil.disk.i iVarA;
                    o oVar = o.f14474a;
                    Context context = this.this$0.f14283a;
                    synchronized (oVar) {
                        try {
                            iVarA = o.f14475b;
                            if (iVarA == null) {
                                coil.disk.a aVar = new coil.disk.a();
                                Bitmap.Config[] configArr = k.f14464a;
                                File cacheDir = context.getCacheDir();
                                if (cacheDir == null) {
                                    throw new IllegalStateException("cacheDir == null");
                                }
                                cacheDir.mkdirs();
                                aVar.f14248a = Path.Companion.get$default(Path.INSTANCE, j.J0(cacheDir), false, 1, (Object) null);
                                iVarA = aVar.a();
                                o.f14475b = iVarA;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return iVarA;
                }
            });
        }
        Lazy lazy2 = lazyB2;
        Lazy lazyB3 = this.f14286e;
        if (lazyB3 == null) {
            lazyB3 = kotlin.d.b(new p051dc.a() { // from class: coil.ImageLoader$Builder$build$3
                @Override // p051dc.a
                public final OkHttpClient invoke() {
                    return new OkHttpClient();
                }
            });
        }
        Lazy lazy3 = lazyB3;
        d dVar = this.f14287f;
        if (dVar == null) {
            dVar = d.f14206a;
        }
        d dVar2 = dVar;
        b bVar2 = this.f14288g;
        if (bVar2 == null) {
            EmptyList emptyList = EmptyList.INSTANCE;
            bVar = new b(emptyList, emptyList, emptyList, emptyList, emptyList);
        } else {
            bVar = bVar2;
        }
        return new i(this.f14283a, this.f14284b, lazy, lazy2, lazy3, dVar2, bVar, this.f14289h);
    }

    public f(i iVar) {
        this.f14283a = iVar.f14311a.getApplicationContext();
        this.f14284b = iVar.f14312b;
        this.c = iVar.c;
        this.f14285d = iVar.f14313d;
        this.f14286e = iVar.f14314e;
        this.f14287f = iVar.f14315f;
        this.f14288g = iVar.f14316g;
        this.f14289h = iVar.f14317h;
    }
}
