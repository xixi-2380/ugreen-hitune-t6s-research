package kotlin.reflect.jvm.internal.impl.builtins.jvm;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f34029a;

    static {
        int[] iArr = new int[JvmBuiltInsCustomizer$JDKMemberStatus.values().length];
        try {
            iArr[JvmBuiltInsCustomizer$JDKMemberStatus.HIDDEN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[JvmBuiltInsCustomizer$JDKMemberStatus.DEPRECATED_LIST_METHODS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[JvmBuiltInsCustomizer$JDKMemberStatus.NOT_CONSIDERED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[JvmBuiltInsCustomizer$JDKMemberStatus.DROP.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[JvmBuiltInsCustomizer$JDKMemberStatus.VISIBLE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f34029a = iArr;
    }
}
