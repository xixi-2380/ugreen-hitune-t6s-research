package com.swmansion.reanimated.keyboard;

import androidx.core.view.AbstractC0888n0;
import androidx.core.view.C0886m0;
import androidx.core.view.L0;
import androidx.core.view.w0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class KeyboardAnimationCallback extends AbstractC0888n0 {
    private static final int CONTENT_TYPE_MASK = 8;
    private final boolean mIsNavigationBarTranslucent;
    private final Keyboard mKeyboard;
    private final NotifyAboutKeyboardChangeFunction mNotifyAboutKeyboardChange;

    public KeyboardAnimationCallback(Keyboard keyboard, NotifyAboutKeyboardChangeFunction notifyAboutKeyboardChangeFunction, boolean z10) {
        super(1);
        this.mNotifyAboutKeyboardChange = notifyAboutKeyboardChangeFunction;
        this.mIsNavigationBarTranslucent = z10;
        this.mKeyboard = keyboard;
    }

    private static boolean isKeyboardAnimation(w0 w0Var) {
        return (w0Var.f12802a.c() & CONTENT_TYPE_MASK) != 0;
    }

    @Override // androidx.core.view.AbstractC0888n0
    public void onEnd(w0 w0Var) {
        if (isKeyboardAnimation(w0Var)) {
            this.mKeyboard.onAnimationEnd();
            this.mNotifyAboutKeyboardChange.call();
        }
    }

    @Override // androidx.core.view.AbstractC0888n0
    public L0 onProgress(L0 l3, List<w0> list) {
        Iterator<w0> it = list.iterator();
        while (it.hasNext()) {
            if (isKeyboardAnimation(it.next())) {
                this.mKeyboard.updateHeight(l3, this.mIsNavigationBarTranslucent);
                this.mNotifyAboutKeyboardChange.call();
                break;
            }
        }
        return l3;
    }

    @Override // androidx.core.view.AbstractC0888n0
    public C0886m0 onStart(w0 w0Var, C0886m0 c0886m0) {
        if (!isKeyboardAnimation(w0Var)) {
            return c0886m0;
        }
        this.mKeyboard.onAnimationStart();
        this.mNotifyAboutKeyboardChange.call();
        return c0886m0;
    }
}
