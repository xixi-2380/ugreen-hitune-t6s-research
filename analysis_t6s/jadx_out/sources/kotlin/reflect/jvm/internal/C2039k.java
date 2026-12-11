package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2039k extends com.facebook.imagepipeline.nativecode.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Field f34909b;

    public C2039k(Field field) {
        this.f34909b = field;
    }

    @Override // com.facebook.imagepipeline.nativecode.b
    public final String h() {
        StringBuilder sb2 = new StringBuilder();
        Field field = this.f34909b;
        String name = field.getName();
        kotlin.jvm.internal.h.f(name, "getName(...)");
        sb2.append(kotlin.reflect.jvm.internal.impl.load.java.u.a(name));
        sb2.append("()");
        Class<?> type = field.getType();
        kotlin.jvm.internal.h.f(type, "getType(...)");
        sb2.append(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.b(type));
        return sb2.toString();
    }
}
