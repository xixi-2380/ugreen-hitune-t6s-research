package com.baidu.mapapi.map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class HeatMapAnimation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AnimationType f17485b;
    private boolean c;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum AnimationType {
        Linear,
        InQuad,
        OutQuad,
        InOutQuad,
        OutInQuad,
        InCubic,
        OutCubic,
        InOutCubic,
        OutInCubic,
        InQuart,
        OutQuart,
        InOutQuart,
        OutInQuart,
        InQuint,
        OutQuint,
        InOutQuint,
        OutInQuint,
        InSine,
        OutSine,
        InOutSine,
        OutInSine,
        InExpo,
        OutExpo,
        InOutExpo,
        OutInExpo,
        InCirc,
        OutCirc,
        InOutCirc,
        OutInCirc,
        InElastic,
        OutElastic,
        InOutElastic,
        OutInElastic,
        InBack,
        OutBack,
        InOutBack,
        OutInBack,
        InBounce,
        OutBounce,
        InOutBounce,
        OutInBounce,
        InCurve,
        OutCurve,
        SineCurve,
        CosineCurve
    }

    public HeatMapAnimation(boolean z10, int i3, AnimationType animationType) {
        this.f17484a = 100;
        this.f17485b = AnimationType.Linear;
        if (i3 >= 0) {
            this.f17484a = i3;
        }
        this.f17485b = animationType;
        this.c = z10;
    }

    public int getAnimationType() {
        return this.f17485b.ordinal();
    }

    public int getDuration() {
        return this.f17484a;
    }

    public boolean getIsAnimation() {
        return this.c;
    }

    public void setAnimation(boolean z10) {
        this.c = z10;
    }

    public void setAnimationType(AnimationType animationType) {
        this.f17485b = animationType;
    }

    public void setDuration(int i3) {
        this.f17484a = i3;
    }
}
