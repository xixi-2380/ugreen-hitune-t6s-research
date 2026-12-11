package J2;

import com.facebook.drawee.controller.AbstractDraweeControllerBuilder$CacheLevel;
import com.facebook.imagepipeline.request.ImageRequest$RequestLevel;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements p242t2.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G2.b f2885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2886b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractDraweeControllerBuilder$CacheLevel f2888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f2889f;

    public e(f fVar, G2.b bVar, String str, Object obj, Object obj2, AbstractDraweeControllerBuilder$CacheLevel abstractDraweeControllerBuilder$CacheLevel) {
        this.f2889f = fVar;
        this.f2885a = bVar;
        this.f2886b = str;
        this.c = obj;
        this.f2887d = obj2;
        this.f2888e = abstractDraweeControllerBuilder$CacheLevel;
    }

    @Override // p242t2.f
    public final Object get() {
        ImageRequest$RequestLevel imageRequest$RequestLevel;
        f fVar = this.f2889f;
        G2.b bVar = this.f2885a;
        String str = this.f2886b;
        Object obj = this.c;
        Object obj2 = this.f2887d;
        AbstractDraweeControllerBuilder$CacheLevel abstractDraweeControllerBuilder$CacheLevel = this.f2888e;
        com.facebook.imagepipeline.request.b bVar2 = (com.facebook.imagepipeline.request.b) obj;
        U2.g gVar = ((G2.d) fVar).j;
        int i3 = G2.c.f2120a[abstractDraweeControllerBuilder$CacheLevel.ordinal()];
        if (i3 == 1) {
            imageRequest$RequestLevel = ImageRequest$RequestLevel.FULL_FETCH;
        } else if (i3 == 2) {
            imageRequest$RequestLevel = ImageRequest$RequestLevel.DISK_CACHE;
        } else {
            if (i3 != 3) {
                throw new RuntimeException("Cache level" + abstractDraweeControllerBuilder$CacheLevel + "is not supported. ");
            }
            imageRequest$RequestLevel = ImageRequest$RequestLevel.BITMAP_MEMORY_CACHE;
        }
        ImageRequest$RequestLevel imageRequest$RequestLevel2 = imageRequest$RequestLevel;
        synchronized (bVar) {
        }
        return gVar.a(bVar2, obj2, imageRequest$RequestLevel2, null, str);
    }

    public final String toString() {
        J j = p242t2.g.j(this);
        j.f(this.c.toString(), "request");
        return j.toString();
    }
}
