package E8;

import com.topstep.wearkit.base.connector.AuthMode;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f1326a;

    static {
        int[] iArr = new int[AuthMode.values().length];
        try {
            iArr[AuthMode.LOGIN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AuthMode.BIND.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f1326a = iArr;
    }
}
