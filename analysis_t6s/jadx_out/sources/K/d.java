package K;

import T.o;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.collections.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f3030a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f3031b = new c();
    public long c = F.c.f1550b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3032d;

    public final void a(long j, long j2) {
        this.f3030a.a(F.c.d(j2), j);
        this.f3031b.a(F.c.e(j2), j);
    }

    public final long b(long j) {
        if (o.b(j) > CropImageView.DEFAULT_ASPECT_RATIO && o.c(j) > CropImageView.DEFAULT_ASPECT_RATIO) {
            return J.c.a(this.f3030a.b(o.b(j)), this.f3031b.b(o.c(j)));
        }
        throw new IllegalStateException(("maximumVelocity should be a positive value. You specified=" + ((Object) o.f(j))).toString());
    }

    public final void c() {
        c cVar = this.f3030a;
        a[] aVarArr = (a[]) cVar.f3026d;
        p.p0(0, aVarArr.length, null, aVarArr);
        cVar.f3025b = 0;
        c cVar2 = this.f3031b;
        a[] aVarArr2 = (a[]) cVar2.f3026d;
        p.p0(0, aVarArr2.length, null, aVarArr2);
        cVar2.f3025b = 0;
        this.f3032d = 0L;
    }
}
