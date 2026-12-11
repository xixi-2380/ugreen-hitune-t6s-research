package Sc;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f4764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4765b;

    public w(String str, Function1 function1) {
        this.f4764a = function1;
        this.f4765b = "must return ".concat(str);
    }

    @Override // Sc.e
    public final boolean a(kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVar) {
        return kotlin.jvm.internal.h.b(eVar.f37283h, this.f4764a.invoke(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e(eVar)));
    }

    @Override // Sc.e
    public final String b(kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVar) {
        return p078fc.b.H(this, eVar);
    }

    @Override // Sc.e
    public final String getDescription() {
        return this.f4765b;
    }
}
