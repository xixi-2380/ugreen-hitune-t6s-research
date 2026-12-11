package com.luck.picture.lib.style;

import com.luck.picture.lib.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class PictureWindowAnimationStyle {
    public int activityEnterAnimation;
    public int activityExitAnimation;
    public int activityPreviewEnterAnimation;
    public int activityPreviewExitAnimation;

    public PictureWindowAnimationStyle() {
    }

    public static PictureWindowAnimationStyle ofDefaultWindowAnimationStyle() {
        return new PictureWindowAnimationStyle(R.anim.ps_anim_enter, R.anim.ps_anim_exit);
    }

    public int getActivityEnterAnimation() {
        return this.activityEnterAnimation;
    }

    public int getActivityExitAnimation() {
        return this.activityExitAnimation;
    }

    public int getActivityPreviewEnterAnimation() {
        return this.activityPreviewEnterAnimation;
    }

    public int getActivityPreviewExitAnimation() {
        return this.activityPreviewExitAnimation;
    }

    public void setActivityEnterAnimation(int i3) {
        this.activityEnterAnimation = i3;
    }

    public void setActivityExitAnimation(int i3) {
        this.activityExitAnimation = i3;
    }

    public void setActivityPreviewEnterAnimation(int i3) {
        this.activityPreviewEnterAnimation = i3;
    }

    public void setActivityPreviewExitAnimation(int i3) {
        this.activityPreviewExitAnimation = i3;
    }

    public PictureWindowAnimationStyle(int i3, int i10) {
        this.activityEnterAnimation = i3;
        this.activityExitAnimation = i10;
        this.activityPreviewEnterAnimation = i3;
        this.activityPreviewExitAnimation = i10;
    }
}
