package p060e5;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.google.android.material.internal.k;
import com.google.android.material.internal.p;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f30207b;

    public /* synthetic */ c(f fVar, int i3) {
        this.f30206a = i3;
        this.f30207b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect;
        int i3 = this.f30206a;
        f fVar = this.f30207b;
        int i10 = 1;
        switch (i3) {
            case 0:
                e eVar = fVar.f30229i;
                if (eVar != null) {
                    Context context = fVar.f30228h;
                    int i11 = k.f21326d;
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (Build.VERSION.SDK_INT >= 30) {
                        rect = p.a(windowManager);
                    } else {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        Point point = new Point();
                        defaultDisplay.getRealSize(point);
                        rect = new Rect();
                        rect.right = point.x;
                        rect.bottom = point.y;
                    }
                    int iHeight = rect.height();
                    int[] iArr = new int[2];
                    eVar.getLocationInWindow(iArr);
                    int height = (iHeight - (eVar.getHeight() + iArr[1])) + ((int) eVar.getTranslationY());
                    int i12 = fVar.f30234p;
                    if (height < i12) {
                        ViewGroup.LayoutParams layoutParams = eVar.getLayoutParams();
                        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                            Log.w(f.f30221z, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                        } else {
                            int i13 = fVar.f30234p;
                            fVar.f30235q = i13;
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.bottomMargin = (i13 - height) + marginLayoutParams.bottomMargin;
                            eVar.requestLayout();
                        }
                    } else {
                        fVar.f30235q = i12;
                    }
                }
                break;
            case 1:
                fVar.c();
                break;
            default:
                e eVar2 = fVar.f30229i;
                if (eVar2 != null) {
                    byte b10 = 0;
                    if (eVar2.getParent() != null) {
                        eVar2.setVisibility(0);
                    }
                    if (eVar2.getAnimationMode() != 1) {
                        int height2 = eVar2.getHeight();
                        ViewGroup.LayoutParams layoutParams2 = eVar2.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            height2 += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        }
                        eVar2.setTranslationY(height2);
                        ValueAnimator valueAnimator = new ValueAnimator();
                        valueAnimator.setIntValues(height2, 0);
                        valueAnimator.setInterpolator(fVar.f30225e);
                        valueAnimator.setDuration(fVar.c);
                        valueAnimator.addListener(new a(fVar, i10));
                        valueAnimator.addUpdateListener(new b(fVar, height2));
                        valueAnimator.start();
                    } else {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                        valueAnimatorOfFloat.setInterpolator(fVar.f30224d);
                        valueAnimatorOfFloat.addUpdateListener(new b(fVar, b10, b10));
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                        valueAnimatorOfFloat2.setInterpolator(fVar.f30226f);
                        valueAnimatorOfFloat2.addUpdateListener(new b(fVar, i10, b10));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                        animatorSet.setDuration(fVar.f30222a);
                        animatorSet.addListener(new a(fVar, 3));
                        animatorSet.start();
                    }
                    break;
                }
                break;
        }
    }
}
