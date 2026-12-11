package V7;

import com.swmansion.rnscreens.Screen$StackAnimation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f5353a;

    static {
        int[] iArr = new int[Screen$StackAnimation.values().length];
        try {
            iArr[Screen$StackAnimation.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Screen$StackAnimation.NONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[Screen$StackAnimation.FADE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[Screen$StackAnimation.SLIDE_FROM_RIGHT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[Screen$StackAnimation.SLIDE_FROM_LEFT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[Screen$StackAnimation.SLIDE_FROM_BOTTOM.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[Screen$StackAnimation.FADE_FROM_BOTTOM.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[Screen$StackAnimation.IOS_FROM_RIGHT.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[Screen$StackAnimation.IOS_FROM_LEFT.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        f5353a = iArr;
    }
}
