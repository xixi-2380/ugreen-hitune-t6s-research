package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9711a;

    static {
        int[] iArr = new int[TextFieldEditUndoBehavior.values().length];
        try {
            iArr[TextFieldEditUndoBehavior.ClearHistory.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TextFieldEditUndoBehavior.MergeIfPossible.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TextFieldEditUndoBehavior.NeverMerge.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f9711a = iArr;
    }
}
