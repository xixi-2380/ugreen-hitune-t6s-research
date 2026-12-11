package kotlin.reflect.jvm.internal.impl.resolve.constants;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f34633a;

    static {
        int[] iArr = new int[IntegerLiteralTypeConstructor$Companion$Mode.values().length];
        try {
            iArr[IntegerLiteralTypeConstructor$Companion$Mode.COMMON_SUPER_TYPE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[IntegerLiteralTypeConstructor$Companion$Mode.INTERSECTION_TYPE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f34633a = iArr;
    }
}
