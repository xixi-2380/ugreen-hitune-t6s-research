package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Type;
import java.util.Collection;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class u extends w implements yc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f34120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EmptyList f34121b = EmptyList.INSTANCE;

    public u(Class cls) {
        this.f34120a = cls;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w
    public final Type b() {
        return this.f34120a;
    }

    @Override // yc.b
    public final Collection getAnnotations() {
        return this.f34121b;
    }
}
