package L2;

import J2.g;
import android.graphics.drawable.Animatable;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K2.a f3170b;
    public long c = -1;

    public a(K2.a aVar) {
        this.f3170b = aVar;
    }

    @Override // J2.g, J2.h
    public final void onFinalImageSet(String id2, Object obj, Animatable animatable) {
        h.g(id2, "id");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
        K2.a aVar = this.f3170b;
        aVar.f3052s = jCurrentTimeMillis;
        aVar.invalidateSelf();
    }

    @Override // J2.g, J2.h
    public final void onSubmit(String id2, Object obj) {
        h.g(id2, "id");
        this.c = System.currentTimeMillis();
    }
}
