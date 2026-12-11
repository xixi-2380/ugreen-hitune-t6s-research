package androidx.core.view;

import java.util.List;

/* JADX INFO: renamed from: androidx.core.view.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0888n0 {
    public static final int DISPATCH_MODE_CONTINUE_ON_SUBTREE = 1;
    public static final int DISPATCH_MODE_STOP = 0;
    L0 mDispachedInsets;
    private final int mDispatchMode;

    public AbstractC0888n0(int i3) {
        this.mDispatchMode = i3;
    }

    public final int getDispatchMode() {
        return this.mDispatchMode;
    }

    public abstract L0 onProgress(L0 l3, List list);

    public void onEnd(w0 w0Var) {
    }

    public void onPrepare(w0 w0Var) {
    }

    public C0886m0 onStart(w0 w0Var, C0886m0 c0886m0) {
        return c0886m0;
    }
}
