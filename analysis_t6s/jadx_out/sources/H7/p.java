package H7;

import com.facebook.react.uimanager.PointerEvents;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2506a;

    static {
        int[] iArr = new int[PointerEvents.values().length];
        try {
            iArr[PointerEvents.BOX_ONLY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PointerEvents.BOX_NONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PointerEvents.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PointerEvents.AUTO.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f2506a = iArr;
    }
}
