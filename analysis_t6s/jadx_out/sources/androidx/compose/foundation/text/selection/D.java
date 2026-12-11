package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9383a;

    static {
        int[] iArr = new int[Handle.values().length];
        try {
            iArr[Handle.SelectionStart.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Handle.SelectionEnd.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[Handle.Cursor.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f9383a = iArr;
    }
}
