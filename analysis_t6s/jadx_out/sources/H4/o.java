package H4;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.material.appbar.AppBarLayout;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f2448a = {R.attr.stateListAnimator};

    public static void a(AppBarLayout appBarLayout, float f10) {
        int integer = appBarLayout.getResources().getInteger(com.ugreen.iot.R.integer.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, com.ugreen.iot.R.attr.state_liftable, -2130969933}, ObjectAnimator.ofFloat(appBarLayout, ViewProps.ELEVATION, CropImageView.DEFAULT_ASPECT_RATIO).setDuration(j));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(appBarLayout, ViewProps.ELEVATION, f10).setDuration(j));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(appBarLayout, ViewProps.ELEVATION, CropImageView.DEFAULT_ASPECT_RATIO).setDuration(0L));
        appBarLayout.setStateListAnimator(stateListAnimator);
    }
}
