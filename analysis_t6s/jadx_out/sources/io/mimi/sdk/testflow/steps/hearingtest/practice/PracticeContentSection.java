package io.mimi.sdk.testflow.steps.hearingtest.practice;

import Eb.c;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.airbnb.lottie.LottieAnimationView;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.view.ContentSection;
import io.mimi.sdk.ux.util.ActivityIndicator$State;
import io.mimi.sdk.ux.widget.StyledTextView;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.f;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.D;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/testflow/steps/hearingtest/practice/PracticeContentSection;", "Lio/mimi/sdk/ux/flow/view/ContentSection;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PracticeContentSection extends ContentSection {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ y[] f32298h = {k.f33897a.h(new PropertyReference1Impl(PracticeContentSection.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32299b;
    public Eb.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f32300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f32301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f32302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f32303g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PracticeContentSection(View view) {
        super(view);
        h.g(view, "view");
        this.f32299b = R.layout.mimi_content_practice_round_running;
        e eVar = Qa.b.f4319b;
        this.f32303g = d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.hearingtest.practice.PracticeContentSection$activityIndicator$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.ux.util.d invoke() {
                Eb.a aVar = this.this$0.c;
                if (aVar != null) {
                    return new io.mimi.sdk.ux.util.d((LottieAnimationView) aVar.c, 14);
                }
                h.n("binding");
                throw null;
            }
        });
    }

    @Override // io.mimi.sdk.ux.flow.view.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF32299b() {
        return this.f32299b;
    }

    public final void c(boolean z10) {
        c cVar = this.f32300d;
        if (cVar == null) {
            h.n("practiceRoundTitleBinding");
            throw null;
        }
        StyledTextView styledTextView = (StyledTextView) cVar.c;
        h.f(styledTextView, "practiceRoundTitleBinding.instructionTextView");
        styledTextView.setVisibility(z10 ? 0 : 8);
    }

    public final void d(float f10) {
        e eVar = Qa.b.f4319b;
        e.t(e.y(this, f32298h[0]).f4320a, 3, "Set progress to " + f10, null);
        c cVar = this.f32302f;
        if (cVar != null) {
            com.bumptech.glide.e.O((ProgressBar) cVar.c, f10);
        } else {
            h.n("progressBinding");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ActivityIndicator$State activityIndicator$State, ContinuationImpl continuationImpl) {
        PracticeContentSection$showActivityIndicator$1 practiceContentSection$showActivityIndicator$1;
        PracticeContentSection practiceContentSection;
        if (continuationImpl instanceof PracticeContentSection$showActivityIndicator$1) {
            practiceContentSection$showActivityIndicator$1 = (PracticeContentSection$showActivityIndicator$1) continuationImpl;
            int i3 = practiceContentSection$showActivityIndicator$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                practiceContentSection$showActivityIndicator$1.label = i3 - Integer.MIN_VALUE;
            } else {
                practiceContentSection$showActivityIndicator$1 = new PracticeContentSection$showActivityIndicator$1(this, continuationImpl);
            }
        } else {
            practiceContentSection$showActivityIndicator$1 = new PracticeContentSection$showActivityIndicator$1(this, continuationImpl);
        }
        Object obj = practiceContentSection$showActivityIndicator$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = practiceContentSection$showActivityIndicator$1.label;
        if (i10 == 0) {
            f.b(obj);
            c(false);
            Eb.a aVar = this.c;
            if (aVar == null) {
                h.n("binding");
                throw null;
            }
            ((LinearLayout) aVar.f1356e).setVisibility(0);
            ((io.mimi.sdk.ux.util.d) this.f32303g.getValue()).b(activityIndicator$State, false);
            practiceContentSection$showActivityIndicator$1.L$0 = this;
            practiceContentSection$showActivityIndicator$1.label = 1;
            if (D.m(1500L, practiceContentSection$showActivityIndicator$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            practiceContentSection = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            practiceContentSection = (PracticeContentSection) practiceContentSection$showActivityIndicator$1.L$0;
            f.b(obj);
        }
        Eb.a aVar2 = practiceContentSection.c;
        if (aVar2 != null) {
            ((LinearLayout) aVar2.f1356e).setVisibility(8);
            return m.f33901a;
        }
        h.n("binding");
        throw null;
    }

    public final Object f(SuspendLambda suspendLambda) {
        Eb.a aVar = this.c;
        if (aVar == null) {
            h.n("binding");
            throw null;
        }
        ((StyledTextView) aVar.f1355d).setVisibility(4);
        Object objE = e(ActivityIndicator$State.SUCCESS, suspendLambda);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : m.f33901a;
    }
}
