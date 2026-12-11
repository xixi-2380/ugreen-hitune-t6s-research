package Z5;

import Nb.x;
import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements bleshadow.dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p123j1.a f6577b;

    public /* synthetic */ f(p123j1.a aVar, int i3) {
        this.f6576a = i3;
        this.f6577b = aVar;
    }

    @Override // p123j1.a
    public final Object get() {
        switch (this.f6576a) {
            case 0:
                return Boolean.valueOf(Integer.valueOf(Build.VERSION.SDK_INT).intValue() >= 20 && ((Context) this.f6577b.get()).getPackageManager().hasSystemFeature("android.hardware.type.watch"));
            case 1:
                return new g6.d((p019b6.f) this.f6577b.get());
            default:
                return new p098h6.c((x) this.f6577b.get());
        }
    }
}
