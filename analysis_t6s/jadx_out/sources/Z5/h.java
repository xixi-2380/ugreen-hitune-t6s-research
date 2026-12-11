package Z5;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements bleshadow.dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p123j1.a f6581b;

    @Override // p123j1.a
    public final Object get() {
        int i3;
        switch (this.f6580a) {
            case 0:
                Context context = (Context) this.f6581b.get();
                try {
                    i3 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion;
                    break;
                } catch (Throwable unused) {
                    i3 = Integer.MAX_VALUE;
                }
                return Integer.valueOf(i3);
            case 1:
                p123j1.a aVar = this.f6581b;
                if (aVar != null) {
                    return aVar.get();
                }
                throw new IllegalStateException();
            default:
                return new g6.c(new p113i6.t(), (g6.e) this.f6581b.get());
        }
    }

    public /* synthetic */ h(p123j1.a aVar, int i3) {
        this.f6580a = i3;
        this.f6581b = aVar;
    }
}
