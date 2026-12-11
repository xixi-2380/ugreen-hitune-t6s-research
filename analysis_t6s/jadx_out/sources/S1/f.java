package S1;

import N1.g;
import R1.q;
import R1.r;
import android.content.Context;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f4644b;
    public final r c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class f4645d;

    public f(Context context, r rVar, r rVar2, Class cls) {
        this.f4643a = context.getApplicationContext();
        this.f4644b = rVar;
        this.c = rVar2;
        this.f4645d = cls;
    }

    @Override // R1.r
    public final boolean a(Object obj) {
        return Build.VERSION.SDK_INT >= 29 && p000a.a.T((Uri) obj);
    }

    @Override // R1.r
    public final q b(Object obj, int i3, int i10, g gVar) {
        Uri uri = (Uri) obj;
        return new q(new p057e2.b(uri), new e(this.f4643a, this.f4644b, this.c, uri, i3, i10, gVar, this.f4645d));
    }
}
