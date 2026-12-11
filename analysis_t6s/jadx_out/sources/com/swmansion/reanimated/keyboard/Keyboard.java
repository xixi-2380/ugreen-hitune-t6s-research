package com.swmansion.reanimated.keyboard;

import androidx.core.view.L0;
import com.facebook.react.uimanager.PixelUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class Keyboard {
    private static final int CONTENT_TYPE_MASK = 8;
    private static final int SYSTEM_BAR_TYPE_MASK = 519;
    private KeyboardState mState = KeyboardState.UNKNOWN;
    private int mHeight = 0;
    private int mActiveTransitionCounter = 0;

    public int getHeight() {
        return this.mHeight;
    }

    public KeyboardState getState() {
        return this.mState;
    }

    public void onAnimationEnd() {
        int i3 = this.mActiveTransitionCounter - 1;
        this.mActiveTransitionCounter = i3;
        if (i3 == 0) {
            this.mState = this.mHeight <= 0 ? KeyboardState.CLOSED : KeyboardState.OPEN;
        }
    }

    public void onAnimationStart() {
        int i3 = this.mActiveTransitionCounter;
        if (i3 > 0) {
            KeyboardState keyboardState = this.mState;
            KeyboardState keyboardState2 = KeyboardState.OPENING;
            if (keyboardState == keyboardState2) {
                keyboardState2 = KeyboardState.CLOSING;
            }
            this.mState = keyboardState2;
        } else {
            this.mState = this.mHeight <= 0 ? KeyboardState.OPENING : KeyboardState.CLOSING;
        }
        this.mActiveTransitionCounter = i3 + 1;
    }

    public void updateHeight(L0 l3, boolean z10) {
        int i3;
        int i10 = l3.f12715a.g(CONTENT_TYPE_MASK).f30717d;
        if (z10) {
            i3 = 0;
        } else {
            i3 = l3.f12715a.g(SYSTEM_BAR_TYPE_MASK).f30717d;
        }
        int dIPFromPixel = (int) PixelUtil.toDIPFromPixel(Math.max(0, i10 - i3));
        if (dIPFromPixel > 0 || this.mState != KeyboardState.OPEN) {
            this.mHeight = dIPFromPixel;
        }
    }
}
