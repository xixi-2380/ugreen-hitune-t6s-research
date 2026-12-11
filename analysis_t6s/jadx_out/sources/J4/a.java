package J4;

import W4.g;
import Y0.x;
import Y4.m;
import Z0.f;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.yalantis.ucrop.view.CropImageView;
import io.mimi.sdk.profile.results.mt.personalization.SoundLevelBarsView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.h;
import p085g5.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2901b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f2900a = i3;
        this.f2901b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f2900a) {
            case 6:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f2901b;
                actionBarOverlayLayout.w = null;
                actionBarOverlayLayout.j = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        switch (this.f2900a) {
            case 0:
                ((HideBottomViewOnScrollBehavior) this.f2901b).f21052h = null;
                break;
            case 1:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f2901b;
                bottomSheetBehavior.O(5);
                WeakReference weakReference = bottomSheetBehavior.f21080U;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) bottomSheetBehavior.f21080U.get()).requestLayout();
                    break;
                }
                break;
            case 2:
                g gVar = (g) this.f2901b;
                gVar.f5553b.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
                gVar.b(CropImageView.DEFAULT_ASPECT_RATIO);
                break;
            case 3:
                ((x) this.f2901b).n();
                animation.removeListener(this);
                break;
            case 4:
            default:
                super.onAnimationEnd(animation);
                break;
            case 5:
                f fVar = (f) this.f2901b;
                ArrayList arrayList = new ArrayList(fVar.f6396f);
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((Y4.c) arrayList.get(i3)).a(fVar);
                }
                break;
            case 6:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f2901b;
                actionBarOverlayLayout.w = null;
                actionBarOverlayLayout.j = false;
                break;
            case 7:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f2901b;
                sideSheetBehavior.x(5);
                WeakReference weakReference2 = sideSheetBehavior.f21349p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((View) sideSheetBehavior.f21349p.get()).requestLayout();
                    break;
                }
                break;
            case 8:
                k kVar = (k) this.f2901b;
                kVar.p();
                kVar.f30518r.start();
                break;
            case 9:
                h.g(animation, "animation");
                ((SoundLevelBarsView) this.f2901b).j = false;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f2900a) {
            case 4:
                super.onAnimationRepeat(animator);
                m mVar = (m) this.f2901b;
                mVar.f6221f = (mVar.f6221f + 1) % mVar.f6220e.c.length;
                mVar.f6222g = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f2900a) {
            case 5:
                f fVar = (f) this.f2901b;
                ArrayList arrayList = new ArrayList(fVar.f6396f);
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((Y4.c) arrayList.get(i3)).b(fVar);
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
