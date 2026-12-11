package com.facebook.react.uimanager.layoutanimation;

import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.BaseInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.annotations.VisibleForTesting;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogger;
import com.facebook.react.uimanager.IllegalViewOperationException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\b!\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H ¢\u0006\u0004\b\u0005\u0010\u0006J9\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH ¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0003J\u001d\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0011R$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\"\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010/\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010#\u001a\u0004\b0\u0010%\"\u0004\b1\u0010'¨\u00063"}, d2 = {"Lcom/facebook/react/uimanager/layoutanimation/AbstractLayoutAnimation;", "", "<init>", "()V", "", "isValid$ReactAndroid_release", "()Z", "isValid", "Landroid/view/View;", "view", "", "x", "y", "width", "height", "Landroid/view/animation/Animation;", "createAnimationImpl$ReactAndroid_release", "(Landroid/view/View;IIII)Landroid/view/animation/Animation;", "createAnimationImpl", "Lkotlin/m;", "reset", "Lcom/facebook/react/bridge/ReadableMap;", "data", "globalDuration", "initializeFromConfig", "(Lcom/facebook/react/bridge/ReadableMap;I)V", "createAnimation", "Landroid/view/animation/Interpolator;", "interpolator", "Landroid/view/animation/Interpolator;", "getInterpolator", "()Landroid/view/animation/Interpolator;", "setInterpolator", "(Landroid/view/animation/Interpolator;)V", "delayMs", "I", "getDelayMs", "()I", "setDelayMs", "(I)V", "Lcom/facebook/react/uimanager/layoutanimation/AnimatedPropertyType;", "animatedProperty", "Lcom/facebook/react/uimanager/layoutanimation/AnimatedPropertyType;", "getAnimatedProperty", "()Lcom/facebook/react/uimanager/layoutanimation/AnimatedPropertyType;", "setAnimatedProperty", "(Lcom/facebook/react/uimanager/layoutanimation/AnimatedPropertyType;)V", "durationMs", "getDurationMs", "setDurationMs", "Companion", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractLayoutAnimation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<InterpolatorType, BaseInterpolator> INTERPOLATOR;
    private static final boolean SLOWDOWN_ANIMATION_MODE = false;
    private AnimatedPropertyType animatedProperty;
    private int delayMs;
    private int durationMs;
    private Interpolator interpolator;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/facebook/react/uimanager/layoutanimation/AbstractLayoutAnimation$Companion;", "", "<init>", "()V", "SLOWDOWN_ANIMATION_MODE", "", "INTERPOLATOR", "", "Lcom/facebook/react/uimanager/layoutanimation/InterpolatorType;", "Landroid/view/animation/BaseInterpolator;", "getInterpolator", "Landroid/view/animation/Interpolator;", "type", "params", "Lcom/facebook/react/bridge/ReadableMap;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting
        public final Interpolator getInterpolator(InterpolatorType type, ReadableMap params) {
            h.g(type, "type");
            h.g(params, "params");
            Interpolator simpleSpringInterpolator = type == InterpolatorType.SPRING ? new SimpleSpringInterpolator(SimpleSpringInterpolator.INSTANCE.getSpringDamping(params)) : (Interpolator) AbstractLayoutAnimation.INTERPOLATOR.get(type);
            if (simpleSpringInterpolator != null) {
                return simpleSpringInterpolator;
            }
            throw new IllegalArgumentException(("Missing interpolator for type : " + type).toString());
        }

        private Companion() {
        }
    }

    static {
        LegacyArchitectureLogger.assertLegacyArchitecture("AbstractLayoutAnimation", LegacyArchitectureLogLevel.ERROR);
        INTERPOLATOR = E.O(new Pair(InterpolatorType.LINEAR, new LinearInterpolator()), new Pair(InterpolatorType.EASE_IN, new AccelerateInterpolator()), new Pair(InterpolatorType.EASE_OUT, new DecelerateInterpolator()), new Pair(InterpolatorType.EASE_IN_EASE_OUT, new AccelerateDecelerateInterpolator()));
    }

    public final Animation createAnimation(View view, int x, int y6, int width, int height) {
        Animation animationCreateAnimationImpl$ReactAndroid_release;
        h.g(view, "view");
        if (!isValid$ReactAndroid_release() || (animationCreateAnimationImpl$ReactAndroid_release = createAnimationImpl$ReactAndroid_release(view, x, y6, width, height)) == null) {
            return null;
        }
        animationCreateAnimationImpl$ReactAndroid_release.setDuration(this.durationMs);
        animationCreateAnimationImpl$ReactAndroid_release.setStartOffset(this.delayMs);
        animationCreateAnimationImpl$ReactAndroid_release.setInterpolator(this.interpolator);
        return animationCreateAnimationImpl$ReactAndroid_release;
    }

    public abstract Animation createAnimationImpl$ReactAndroid_release(View view, int x, int y6, int width, int height);

    public final AnimatedPropertyType getAnimatedProperty() {
        return this.animatedProperty;
    }

    public final int getDelayMs() {
        return this.delayMs;
    }

    public final int getDurationMs() {
        return this.durationMs;
    }

    public final Interpolator getInterpolator() {
        return this.interpolator;
    }

    public final void initializeFromConfig(ReadableMap data, int globalDuration) {
        AnimatedPropertyType animatedPropertyTypeFromString;
        h.g(data, "data");
        if (data.hasKey("property")) {
            AnimatedPropertyType.Companion companion = AnimatedPropertyType.INSTANCE;
            String string = data.getString("property");
            if (string == null) {
                string = "";
            }
            animatedPropertyTypeFromString = companion.fromString(string);
        } else {
            animatedPropertyTypeFromString = null;
        }
        this.animatedProperty = animatedPropertyTypeFromString;
        if (data.hasKey("duration")) {
            globalDuration = data.getInt("duration");
        }
        this.durationMs = globalDuration;
        this.delayMs = data.hasKey("delay") ? data.getInt("delay") : 0;
        if (!data.hasKey("type")) {
            throw new IllegalArgumentException("Missing interpolation type.");
        }
        Companion companion2 = INSTANCE;
        InterpolatorType.Companion companion3 = InterpolatorType.INSTANCE;
        String string2 = data.getString("type");
        this.interpolator = companion2.getInterpolator(companion3.fromString(string2 != null ? string2 : ""), data);
        if (isValid$ReactAndroid_release()) {
            return;
        }
        throw new IllegalViewOperationException("Invalid layout animation : " + data);
    }

    public abstract boolean isValid$ReactAndroid_release();

    public final void reset() {
        this.animatedProperty = null;
        this.durationMs = 0;
        this.delayMs = 0;
        this.interpolator = null;
    }

    public final void setAnimatedProperty(AnimatedPropertyType animatedPropertyType) {
        this.animatedProperty = animatedPropertyType;
    }

    public final void setDelayMs(int i3) {
        this.delayMs = i3;
    }

    public final void setDurationMs(int i3) {
        this.durationMs = i3;
    }

    public final void setInterpolator(Interpolator interpolator) {
        this.interpolator = interpolator;
    }
}
