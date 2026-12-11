package M;

import androidx.compose.ui.platform.actionmodecallback.MenuItemOption;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f3278a;

    static {
        int[] iArr = new int[MenuItemOption.values().length];
        try {
            iArr[MenuItemOption.Copy.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuItemOption.Paste.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MenuItemOption.Cut.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[MenuItemOption.SelectAll.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f3278a = iArr;
    }
}
