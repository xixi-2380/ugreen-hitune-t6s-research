package U2;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.bumptech.glide.load.resource.bitmap.y;
import com.facebook.imagepipeline.core.DownsampleMode;
import com.facebook.imagepipeline.producers.U;
import com.facebook.imagepipeline.producers.Z;
import com.google.common.reflect.x;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentResolver f5145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f5146b;
    public final AssetManager c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b3.n f5147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final X2.a f5148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G1.d f5149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DownsampleMode f5150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f5151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f5152i;
    public final X1.b j;
    public final p242t2.f k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final y f5153l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final y f5154m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.g f5155n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final S2.b f5156o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Ac.e f5157p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f5158q;

    public l(Context context, b3.n nVar, x xVar, G1.d dVar, DownsampleMode downsampleMode, boolean z10, a aVar, X1.b bVar, y yVar, y yVar2, p242t2.f fVar, com.facebook.imagepipeline.cache.g gVar, S2.b bVar2, Ac.e eVar) {
        this.f5145a = context.getApplicationContext().getContentResolver();
        this.f5146b = context.getApplicationContext().getResources();
        this.c = context.getApplicationContext().getAssets();
        this.f5147d = nVar;
        this.f5148e = xVar;
        this.f5149f = dVar;
        this.f5150g = downsampleMode;
        this.f5151h = z10;
        this.f5152i = aVar;
        this.j = bVar;
        this.f5154m = yVar;
        this.f5153l = yVar2;
        this.k = fVar;
        this.f5155n = gVar;
        this.f5156o = bVar2;
        new w2.c();
        new w2.c();
        this.f5158q = 2048;
        this.f5157p = eVar;
    }

    public final Z a(U u3, boolean z10, p072f3.b bVar) {
        return new Z((ExecutorService) this.f5152i.f5076d, this.j, u3, z10, bVar);
    }
}
