package N7;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f3770b;

    public /* synthetic */ i(b bVar, int i3) {
        this.f3769a = i3;
        this.f3770b = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f3769a) {
            case 0:
                e it = (e) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return Boolean.valueOf(it.f3766b == this.f3770b);
            default:
                Drawable drawable = (Drawable) obj;
                kotlin.jvm.internal.h.g(drawable, "drawable");
                new Handler(Looper.getMainLooper()).post(new A0.a(14, this.f3770b, drawable));
                return kotlin.m.f33901a;
        }
    }
}
