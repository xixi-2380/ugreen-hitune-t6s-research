package kotlin.reflect.jvm.internal.impl.builtins.jvm;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f34023a;

    static {
        int[] iArr = new int[JvmBuiltIns$Kind.values().length];
        try {
            iArr[JvmBuiltIns$Kind.FROM_DEPENDENCIES.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[JvmBuiltIns$Kind.FROM_CLASS_LOADER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[JvmBuiltIns$Kind.FALLBACK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f34023a = iArr;
    }
}
