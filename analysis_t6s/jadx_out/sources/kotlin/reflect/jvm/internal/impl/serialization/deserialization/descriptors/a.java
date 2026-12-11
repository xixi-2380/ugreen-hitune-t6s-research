package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class a implements p177nc.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ y[] f34664b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34665a;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f34664b = new y[]{lVar.h(new PropertyReference1Impl(lVar.b(a.class), "annotations", "getAnnotations()Ljava/util/List;"))};
    }

    public a(kotlin.reflect.jvm.internal.impl.storage.n storageManager, p051dc.a aVar) {
        kotlin.jvm.internal.h.g(storageManager, "storageManager");
        this.f34665a = new kotlin.reflect.jvm.internal.impl.storage.i((kotlin.reflect.jvm.internal.impl.storage.k) storageManager, aVar);
    }

    @Override // p177nc.g
    public final p177nc.b c(kotlin.reflect.jvm.internal.impl.name.c cVar) {
        return com.facebook.imagepipeline.nativecode.b.y(this, cVar);
    }

    @Override // p177nc.g
    public boolean isEmpty() {
        return ((List) ve.a.G(this.f34665a, f34664b[0])).isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return ((List) ve.a.G(this.f34665a, f34664b[0])).iterator();
    }

    @Override // p177nc.g
    public final boolean m(kotlin.reflect.jvm.internal.impl.name.c cVar) {
        return com.facebook.imagepipeline.nativecode.b.G(this, cVar);
    }
}
