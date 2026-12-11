package kotlin.reflect.jvm.internal.impl.renderer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f34571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f34572b;

    static {
        int[] iArr = new int[RenderingFormat.values().length];
        try {
            iArr[RenderingFormat.PLAIN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RenderingFormat.HTML.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f34571a = iArr;
        int[] iArr2 = new int[ParameterNameRenderingPolicy.values().length];
        try {
            iArr2[ParameterNameRenderingPolicy.ALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[ParameterNameRenderingPolicy.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        f34572b = iArr2;
    }
}
