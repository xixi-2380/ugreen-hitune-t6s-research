package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
enum JavaMethodDescriptor$ParameterNamesStatus {
    NON_STABLE_DECLARED(false, false),
    STABLE_DECLARED(true, false),
    NON_STABLE_SYNTHESIZED(false, true),
    STABLE_SYNTHESIZED(true, true);

    public final boolean isStable;
    public final boolean isSynthesized;

    private static /* synthetic */ void $$$reportNull$$$0(int i3) {
        throw new IllegalStateException("@NotNull method kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus.get must not return null");
    }

    JavaMethodDescriptor$ParameterNamesStatus(boolean z10, boolean z11) {
        this.isStable = z10;
        this.isSynthesized = z11;
    }

    public static JavaMethodDescriptor$ParameterNamesStatus get(boolean z10, boolean z11) {
        JavaMethodDescriptor$ParameterNamesStatus javaMethodDescriptor$ParameterNamesStatus;
        if (z10) {
            javaMethodDescriptor$ParameterNamesStatus = z11 ? STABLE_SYNTHESIZED : STABLE_DECLARED;
        } else {
            javaMethodDescriptor$ParameterNamesStatus = z11 ? NON_STABLE_SYNTHESIZED : NON_STABLE_DECLARED;
        }
        if (javaMethodDescriptor$ParameterNamesStatus == null) {
            $$$reportNull$$$0(0);
        }
        return javaMethodDescriptor$ParameterNamesStatus;
    }
}
