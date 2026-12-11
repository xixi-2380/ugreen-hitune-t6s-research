package G7;

import com.swmansion.gesturehandler.core.PointerEventsConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2190a;

    static {
        int[] iArr = new int[PointerEventsConfig.values().length];
        try {
            iArr[PointerEventsConfig.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PointerEventsConfig.BOX_ONLY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PointerEventsConfig.BOX_NONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PointerEventsConfig.AUTO.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f2190a = iArr;
    }
}
