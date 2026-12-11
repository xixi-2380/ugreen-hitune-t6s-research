package com.bumptech.glide.load.engine;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.AbstractC0872f0;
import com.google.android.material.snackbar.BaseTransientBottomBar$Behavior;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19348a;

    public /* synthetic */ D(int i3) {
        this.f19348a = i3;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        switch (this.f19348a) {
            case 0:
                if (message.what != 1) {
                    return false;
                }
                ((A) message.obj).recycle();
                return true;
            default:
                int i3 = message.what;
                int i10 = 3;
                if (i3 == 0) {
                    p060e5.f fVar = (p060e5.f) message.obj;
                    p060e5.e eVar = fVar.f30229i;
                    if (eVar.getParent() == null) {
                        ViewGroup.LayoutParams layoutParams = eVar.getLayoutParams();
                        if (layoutParams instanceof p026c0.e) {
                            p026c0.e eVar2 = (p026c0.e) layoutParams;
                            BaseTransientBottomBar$Behavior baseTransientBottomBar$Behavior = new BaseTransientBottomBar$Behavior();
                            com.ugreen.unisdk.h6magic.utlis.g gVar = baseTransientBottomBar$Behavior.f21356i;
                            gVar.getClass();
                            gVar.f29948b = fVar.f30238t;
                            baseTransientBottomBar$Behavior.f21054b = new com.ugreen.unisdk.h6magic.utlis.f(fVar, i10);
                            eVar2.b(baseTransientBottomBar$Behavior);
                            eVar2.f13956g = 80;
                        }
                        ViewGroup viewGroup = fVar.f30227g;
                        eVar.k = true;
                        viewGroup.addView(eVar);
                        eVar.k = false;
                        fVar.f();
                        eVar.setVisibility(4);
                    }
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    if (eVar.isLaidOut()) {
                        fVar.e();
                        return true;
                    }
                    fVar.f30236r = true;
                    return true;
                }
                if (i3 != 1) {
                    return false;
                }
                p060e5.f fVar2 = (p060e5.f) message.obj;
                int i11 = message.arg1;
                p060e5.e eVar3 = fVar2.f30229i;
                AccessibilityManager accessibilityManager = fVar2.f30237s;
                if ((accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) || eVar3.getVisibility() != 0) {
                    fVar2.c();
                    return true;
                }
                if (eVar3.getAnimationMode() == 1) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, CropImageView.DEFAULT_ASPECT_RATIO);
                    valueAnimatorOfFloat.setInterpolator(fVar2.f30224d);
                    valueAnimatorOfFloat.addUpdateListener(new p060e5.b(fVar2, 0, (byte) 0));
                    valueAnimatorOfFloat.setDuration(fVar2.f30223b);
                    valueAnimatorOfFloat.addListener(new p060e5.a(fVar2, i11, 0));
                    valueAnimatorOfFloat.start();
                    return true;
                }
                ValueAnimator valueAnimator = new ValueAnimator();
                p060e5.e eVar4 = fVar2.f30229i;
                int height = eVar4.getHeight();
                ViewGroup.LayoutParams layoutParams2 = eVar4.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    height += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                }
                valueAnimator.setIntValues(0, height);
                valueAnimator.setInterpolator(fVar2.f30225e);
                valueAnimator.setDuration(fVar2.c);
                valueAnimator.addListener(new p060e5.a(fVar2, i11, 2));
                valueAnimator.addUpdateListener(new p060e5.b(fVar2, 3, (byte) 0));
                valueAnimator.start();
                return true;
        }
    }
}
