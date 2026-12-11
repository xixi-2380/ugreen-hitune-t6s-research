package p152lc;

import D1.e;
import kotlin.LazyThreadSafetyMode;
import kotlin.d;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.h;
import kotlin.reflect.y;
import p201pc.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f35695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y[] f35696e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f35697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f35698b;
    public final l c = new l();

    static {
        l lVar = k.f33897a;
        f35696e = new y[]{lVar.h(new PropertyReference1Impl(lVar.b(m.class), "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), lVar.h(new PropertyReference1Impl(lVar.b(m.class), "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), lVar.h(new PropertyReference1Impl(lVar.b(m.class), "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), lVar.h(new PropertyReference1Impl(lVar.b(m.class), "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), lVar.h(new PropertyReference1Impl(lVar.b(m.class), "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), lVar.h(new PropertyReference1Impl(lVar.b(m.class), "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), lVar.h(new PropertyReference1Impl(lVar.b(m.class), "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), lVar.h(new PropertyReference1Impl(lVar.b(m.class), "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))};
        f35695d = new l();
    }

    public m(z zVar, e eVar) {
        this.f35697a = eVar;
        this.f35698b = d.c(LazyThreadSafetyMode.PUBLICATION, new h(zVar, 1));
    }
}
