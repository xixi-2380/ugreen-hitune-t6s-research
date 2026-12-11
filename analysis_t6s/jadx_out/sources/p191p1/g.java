package p191p1;

import androidx.collection.m;
import kotlin.reflect.jvm.internal.impl.load.java.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z f36964h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i3, z zVar) {
        super(i3);
        this.f36964h = zVar;
    }

    @Override // androidx.collection.m
    public final void c(Object obj, Object obj2, Object obj3) {
        f fVar = (f) obj2;
        ((j) this.f36964h.f34331b).m((b) obj, fVar.f36962a, fVar.f36963b, fVar.c);
    }

    @Override // androidx.collection.m
    public final int m(Object obj, Object obj2) {
        return ((f) obj2).c;
    }
}
