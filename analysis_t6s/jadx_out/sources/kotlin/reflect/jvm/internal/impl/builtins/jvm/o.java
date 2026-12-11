package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends Vc.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f34031b;
    public final /* synthetic */ Ref$ObjectRef c;

    public o(String str, Ref$ObjectRef ref$ObjectRef) {
        this.f34031b = str;
        this.c = ref$ObjectRef;
    }

    /* JADX WARN: Type inference failed for: r3v10, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$JDKMemberStatus] */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$JDKMemberStatus] */
    /* JADX WARN: Type inference failed for: r3v5, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$JDKMemberStatus] */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$JDKMemberStatus] */
    @Override // Vc.k
    public final boolean d(Object obj) {
        InterfaceC1964e javaClassDescriptor = (InterfaceC1964e) obj;
        kotlin.jvm.internal.h.g(javaClassDescriptor, "javaClassDescriptor");
        String strE0 = com.facebook.imagepipeline.nativecode.b.e0(javaClassDescriptor, this.f34031b);
        boolean zContains = s.f34045b.contains(strE0);
        Ref$ObjectRef ref$ObjectRef = this.c;
        if (zContains) {
            ref$ObjectRef.element = JvmBuiltInsCustomizer$JDKMemberStatus.HIDDEN;
        } else if (s.f34046d.contains(strE0)) {
            ref$ObjectRef.element = JvmBuiltInsCustomizer$JDKMemberStatus.VISIBLE;
        } else if (s.c.contains(strE0)) {
            ref$ObjectRef.element = JvmBuiltInsCustomizer$JDKMemberStatus.DEPRECATED_LIST_METHODS;
        } else if (s.f34044a.contains(strE0)) {
            ref$ObjectRef.element = JvmBuiltInsCustomizer$JDKMemberStatus.DROP;
        }
        return ref$ObjectRef.element == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Vc.k
    public final Object k() {
        JvmBuiltInsCustomizer$JDKMemberStatus jvmBuiltInsCustomizer$JDKMemberStatus = (JvmBuiltInsCustomizer$JDKMemberStatus) this.c.element;
        return jvmBuiltInsCustomizer$JDKMemberStatus == null ? JvmBuiltInsCustomizer$JDKMemberStatus.NOT_CONSIDERED : jvmBuiltInsCustomizer$JDKMemberStatus;
    }
}
