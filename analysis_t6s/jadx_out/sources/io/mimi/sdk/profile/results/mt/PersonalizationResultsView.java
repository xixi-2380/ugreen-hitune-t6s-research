package io.mimi.sdk.profile.results.mt;

import Db.h0;
import F9.C0209l;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.m0;
import androidx.p011lifecycle.o0;
import com.google.common.reflect.x;
import com.quick.qt.analytics.pro.az;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import io.mimi.sdk.core.model.personalization.PersonalizationLevelsItem;
import io.mimi.sdk.profile.results.mt.personalization.OptimalSoundLineView;
import io.mimi.sdk.profile.results.mt.personalization.SoundLevelBarsView;
import io.mimi.sdk.profile.results.shared.b;
import io.mimi.sdk.testflow.activity.TestType;
import io.mimi.sdk.ux.util.e;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.d;
import kotlin.jvm.internal.h;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001J\u001d\u0010\b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lio/mimi/sdk/profile/results/mt/PersonalizationResultsView;", "Landroid/widget/FrameLayout;", "", "Lio/mimi/sdk/core/model/personalization/PersonalizationLevelsItem;", "levels", "Lkotlin/m;", "setPersonalizationLevels$libprofile_release", "(Ljava/util/List;)V", "setPersonalizationLevels", "Landroidx/lifecycle/m0;", "b", "Lkotlin/Lazy;", "getViewModelProvider", "()Landroidx/lifecycle/m0;", "viewModelProvider", "Lio/mimi/sdk/profile/results/mt/a;", az.aF, "getViewmModel", "()Lio/mimi/sdk/profile/results/mt/a;", "viewmModel", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersonalizationResultsView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0209l f31949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final Lazy viewModelProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy viewmModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalizationResultsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        h.g(context, "context");
        this.viewModelProvider = d.b(new p051dc.a() { // from class: io.mimi.sdk.profile.results.mt.PersonalizationResultsView$viewModelProvider$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final m0 invoke() {
                o0 o0VarF = A.f(this.this$0);
                if (o0VarF != null) {
                    return new m0(o0VarF);
                }
                throw new IllegalArgumentException("ViewModelStoreOwner cannot be null");
            }
        });
        this.viewmModel = d.b(new p051dc.a() { // from class: io.mimi.sdk.profile.results.mt.PersonalizationResultsView$viewmModel$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final a invoke() {
                m0 viewModelProvider = this.this$0.getViewModelProvider();
                viewModelProvider.getClass();
                InterfaceC1944d interfaceC1944dF = ve.a.F(a.class);
                x xVar = viewModelProvider.f13216a;
                String strV = interfaceC1944dF.v();
                if (strV != null) {
                    return (a) xVar.t(interfaceC1944dF, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strV));
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
        });
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.mimi_view_personalization_results, (ViewGroup) this, false);
        addView(viewInflate);
        int i3 = R.id._gridLine1;
        View viewT = p095h3.d.t(R.id._gridLine1, viewInflate);
        if (viewT != null) {
            i3 = R.id._gridLine2;
            View viewT2 = p095h3.d.t(R.id._gridLine2, viewInflate);
            if (viewT2 != null) {
                i3 = R.id._gridLine3;
                View viewT3 = p095h3.d.t(R.id._gridLine3, viewInflate);
                if (viewT3 != null) {
                    i3 = R.id._gridLine4;
                    View viewT4 = p095h3.d.t(R.id._gridLine4, viewInflate);
                    if (viewT4 != null) {
                        i3 = R.id._gridLine5;
                        View viewT5 = p095h3.d.t(R.id._gridLine5, viewInflate);
                        if (viewT5 != null) {
                            i3 = R.id._gridLine6;
                            View viewT6 = p095h3.d.t(R.id._gridLine6, viewInflate);
                            if (viewT6 != null) {
                                i3 = R.id._highPitchLabel;
                                TextView textView = (TextView) p095h3.d.t(R.id._highPitchLabel, viewInflate);
                                if (textView != null) {
                                    i3 = R.id._lowPitchLabel;
                                    TextView textView2 = (TextView) p095h3.d.t(R.id._lowPitchLabel, viewInflate);
                                    if (textView2 != null) {
                                        i3 = R.id._nonPersonalizedSoundLabel;
                                        TextView textView3 = (TextView) p095h3.d.t(R.id._nonPersonalizedSoundLabel, viewInflate);
                                        if (textView3 != null) {
                                            i3 = R.id._nonPersonalizedSoundLabelMarker;
                                            if (((ImageView) p095h3.d.t(R.id._nonPersonalizedSoundLabelMarker, viewInflate)) != null) {
                                                i3 = R.id._optimalSoundLineLabel;
                                                TextView textView4 = (TextView) p095h3.d.t(R.id._optimalSoundLineLabel, viewInflate);
                                                if (textView4 != null) {
                                                    i3 = R.id._personalizationResultExplainerMessage;
                                                    TextView textView5 = (TextView) p095h3.d.t(R.id._personalizationResultExplainerMessage, viewInflate);
                                                    if (textView5 != null) {
                                                        i3 = R.id._personalizedSoundLabel;
                                                        TextView textView6 = (TextView) p095h3.d.t(R.id._personalizedSoundLabel, viewInflate);
                                                        if (textView6 != null) {
                                                            i3 = R.id._personalizedSoundLabelMarker;
                                                            if (((ImageView) p095h3.d.t(R.id._personalizedSoundLabelMarker, viewInflate)) != null) {
                                                                i3 = R.id.disclaimerBtn;
                                                                Button button = (Button) p095h3.d.t(R.id.disclaimerBtn, viewInflate);
                                                                if (button != null) {
                                                                    i3 = R.id.optimalSoundLine;
                                                                    OptimalSoundLineView optimalSoundLineView = (OptimalSoundLineView) p095h3.d.t(R.id.optimalSoundLine, viewInflate);
                                                                    if (optimalSoundLineView != null) {
                                                                        i3 = R.id.soundLevelBars;
                                                                        SoundLevelBarsView soundLevelBarsView = (SoundLevelBarsView) p095h3.d.t(R.id.soundLevelBars, viewInflate);
                                                                        if (soundLevelBarsView != null) {
                                                                            this.f31949a = new C0209l((NestedScrollView) viewInflate, viewT, viewT2, viewT3, viewT4, viewT5, viewT6, textView, textView2, textView3, textView4, textView5, textView6, button, optimalSoundLineView, soundLevelBarsView);
                                                                            Pattern pattern = e.f32615a;
                                                                            e.c(button, new PersonalizationResultsView$setupViews$1(this));
                                                                            return;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    public static final void b(PersonalizationResultsView personalizationResultsView) {
        String string = personalizationResultsView.getContext().getString(R.string.mimi_disclaimer_title);
        h.f(string, "context.getString(R.string.mimi_disclaimer_title)");
        String string2 = personalizationResultsView.getContext().getString(R.string.mimi_disclaimer_body);
        h.f(string2, "context.getString(R.string.mimi_disclaimer_body)");
        b.a(personalizationResultsView, string, string2);
        h0 h0Var = personalizationResultsView.getViewmModel().f31953b;
        h0Var.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) h0Var.f1012a).a(new p295yb.d(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.J())), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m0 getViewModelProvider() {
        return (m0) this.viewModelProvider.getValue();
    }

    private final a getViewmModel() {
        return (a) this.viewmModel.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        getViewmModel().c.b(TestType.MT);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        getViewmModel().f31954d.a(TestType.MT);
        super.onDetachedFromWindow();
    }

    public final void setPersonalizationLevels$libprofile_release(List<PersonalizationLevelsItem> levels) {
        h.g(levels, "levels");
        C0209l c0209l = this.f31949a;
        if (c0209l == null) {
            h.n("binding");
            throw null;
        }
        SoundLevelBarsView soundLevelBarsView = (SoundLevelBarsView) c0209l.f1954p;
        soundLevelBarsView.setLevels(levels);
        soundLevelBarsView.j = true;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(CropImageView.DEFAULT_ASPECT_RATIO, 100.0f);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new H4.b(2, soundLevelBarsView, valueAnimatorOfFloat));
        valueAnimatorOfFloat.addListener(new J4.a(soundLevelBarsView, 9));
        valueAnimatorOfFloat.start();
        ((OptimalSoundLineView) c0209l.f1953o).setLevels(levels);
    }
}
