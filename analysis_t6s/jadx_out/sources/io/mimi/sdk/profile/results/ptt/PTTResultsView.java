package io.mimi.sdk.profile.results.ptt;

import Db.h0;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.compose.ui.platform.Z0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.m0;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.ViewProps;
import com.google.common.reflect.x;
import com.quick.qt.analytics.pro.az;
import com.ugreen.iot.R;
import io.mimi.sdk.core.model.tests.MimiTestResultIssue;
import io.mimi.sdk.core.model.tests.MimiTestResultIssueReason;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import io.mimi.sdk.profile.o;
import io.mimi.sdk.profile.personalized.MimiPlayerView;
import io.mimi.sdk.profile.processing.u;
import io.mimi.sdk.profile.results.ptt.audiogram.PTTAudiogramView;
import io.mimi.sdk.testflow.activity.TestType;
import io.mimi.sdk.ux.util.e;
import io.mimi.sdk.ux.widget.StyledTextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;
import kotlinx.coroutines.flow.G0;
import p186ob.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\fR.\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010+R(\u00102\u001a\u0004\u0018\u00010\u000f2\b\u0010-\u001a\u0004\u0018\u00010\u000f8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b.\u0010/\"\u0004\b0\u00101R.\u0010:\u001a\u0004\u0018\u0001032\b\u0010-\u001a\u0004\u0018\u0001038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006C"}, d2 = {"Lio/mimi/sdk/profile/results/ptt/PTTResultsView;", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/o0;", "Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiPTTTestResultData;", "resultData", "Lkotlin/m;", "setLeftEarResult", "(Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiPTTTestResultData;)V", "setRightEarResult", "", AppStateModule.APP_STATE_ACTIVE, "setLeftEarActive", "(Z)V", "setRightEarActive", "Lkotlin/Function1;", "Lub/a;", az.av, "Lkotlin/jvm/functions/Function1;", "getOnTestIssuesClicked$libprofile_release", "()Lkotlin/jvm/functions/Function1;", "setOnTestIssuesClicked$libprofile_release", "(Lkotlin/jvm/functions/Function1;)V", "onTestIssuesClicked", "Landroidx/lifecycle/n0;", az.aF, "Landroidx/lifecycle/n0;", "getViewModelStore", "()Landroidx/lifecycle/n0;", "viewModelStore", "Landroidx/lifecycle/m0;", LinkFormat.DOMAIN, "Lkotlin/Lazy;", "getViewModelProvider", "()Landroidx/lifecycle/m0;", "viewModelProvider", "Lio/mimi/sdk/profile/results/ptt/d;", "e", "getPttResultsViewModel", "()Lio/mimi/sdk/profile/results/ptt/d;", "pttResultsViewModel", "Lio/mimi/sdk/profile/processing/u;", "f", "getProcessingViewModel", "()Lio/mimi/sdk/profile/processing/u;", "processingViewModel", TmpConstant.PROPERTY_VALUE, "g", "Lub/a;", "setPttIssues", "(Lub/a;)V", "pttIssues", "Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiPTTTestResult;", LinkFormat.HOST, "Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiPTTTestResult;", "getPttResult", "()Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiPTTTestResult;", "setPttResult", "(Lio/mimi/sdk/core/model/tests/MimiTestResults$MimiPTTTestResult;)V", "pttResult", "Lkotlin/Function0;", az.aC, "Ldc/a;", "getTestAgainRequestDispatcher$libprofile_release", "()Ldc/a;", "setTestAgainRequestDispatcher$libprofile_release", "(Ldc/a;)V", "testAgainRequestDispatcher", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PTTResultsView extends FrameLayout implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public Function1 onTestIssuesClicked;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f31986b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final n0 viewModelStore;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final Lazy viewModelProvider;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final Lazy pttResultsViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final Lazy processingViewModel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public p258ub.a pttIssues;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public MimiTestResults.MimiPTTTestResult pttResult;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public p051dc.a testAgainRequestDispatcher;

    /* JADX INFO: renamed from: io.mimi.sdk.profile.results.ptt.PTTResultsView$onAttachedToWindow$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.profile.results.ptt.PTTResultsView$onAttachedToWindow$1", f = "PTTResultsView.kt", l = {96}, m = "invokeSuspend")
    final class AnonymousClass1 extends SuspendLambda implements Function1 {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Continuation<?> continuation) {
            return PTTResultsView.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                f.b(obj);
                G0 g3 = PTTResultsView.this.getProcessingViewModel().f31906f;
                Z0 z10 = new Z0(PTTResultsView.this, 14);
                this.label = 1;
                if (g3.f35163a.c(z10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PTTResultsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        h.g(context, "context");
        this.onTestIssuesClicked = new Function1() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsView$onTestIssuesClicked$1
            public final void invoke(p258ub.a it) {
                h.g(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((p258ub.a) obj);
                return m.f33901a;
            }
        };
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.mimi_view_ptt_results, (ViewGroup) this, false);
        addView(viewInflate);
        int i3 = R.id.audiogramPlot;
        PTTAudiogramView pTTAudiogramView = (PTTAudiogramView) p095h3.d.t(R.id.audiogramPlot, viewInflate);
        if (pTTAudiogramView != null) {
            i3 = R.id.disclaimerBtn;
            Button button = (Button) p095h3.d.t(R.id.disclaimerBtn, viewInflate);
            if (button != null) {
                i3 = R.id.dividerFooter;
                View viewT = p095h3.d.t(R.id.dividerFooter, viewInflate);
                if (viewT != null) {
                    i3 = R.id.dividerPttIssues;
                    View viewT2 = p095h3.d.t(R.id.dividerPttIssues, viewInflate);
                    if (viewT2 != null) {
                        i3 = R.id.dividerSoundPersonalization;
                        View viewT3 = p095h3.d.t(R.id.dividerSoundPersonalization, viewInflate);
                        if (viewT3 != null) {
                            i3 = R.id.dividerSoundPersonalizationDescription;
                            View viewT4 = p095h3.d.t(R.id.dividerSoundPersonalizationDescription, viewInflate);
                            if (viewT4 != null) {
                                i3 = R.id.leftEarPlotSwitch;
                                EarSwitchView earSwitchView = (EarSwitchView) p095h3.d.t(R.id.leftEarPlotSwitch, viewInflate);
                                if (earSwitchView != null) {
                                    i3 = R.id.mimiPlayerView;
                                    MimiPlayerView mimiPlayerView = (MimiPlayerView) p095h3.d.t(R.id.mimiPlayerView, viewInflate);
                                    if (mimiPlayerView != null) {
                                        i3 = R.id.mimiPttHeaderDescriptionTxt;
                                        TextView textView = (TextView) p095h3.d.t(R.id.mimiPttHeaderDescriptionTxt, viewInflate);
                                        if (textView != null) {
                                            i3 = R.id.mimiPttHeaderTxt;
                                            TextView textView2 = (TextView) p095h3.d.t(R.id.mimiPttHeaderTxt, viewInflate);
                                            if (textView2 != null) {
                                                i3 = R.id.mimiPttLastTestFooter;
                                                if (((LinearLayout) p095h3.d.t(R.id.mimiPttLastTestFooter, viewInflate)) != null) {
                                                    i3 = R.id.mimiPttLastTestFooterTitle;
                                                    TextView textView3 = (TextView) p095h3.d.t(R.id.mimiPttLastTestFooterTitle, viewInflate);
                                                    if (textView3 != null) {
                                                        i3 = R.id.mimiPttLastTestFooterTxt;
                                                        TextView textView4 = (TextView) p095h3.d.t(R.id.mimiPttLastTestFooterTxt, viewInflate);
                                                        if (textView4 != null) {
                                                            i3 = R.id.mimiPttLastTestHeader;
                                                            if (((LinearLayout) p095h3.d.t(R.id.mimiPttLastTestHeader, viewInflate)) != null) {
                                                                i3 = R.id.mimiPttLastTestHeaderTitle;
                                                                TextView textView5 = (TextView) p095h3.d.t(R.id.mimiPttLastTestHeaderTitle, viewInflate);
                                                                if (textView5 != null) {
                                                                    i3 = R.id.mimiPttLastTestHeaderTxt;
                                                                    TextView textView6 = (TextView) p095h3.d.t(R.id.mimiPttLastTestHeaderTxt, viewInflate);
                                                                    if (textView6 != null) {
                                                                        i3 = R.id.personalizationDescriptionBulletOneTxt;
                                                                        if (((StyledTextView) p095h3.d.t(R.id.personalizationDescriptionBulletOneTxt, viewInflate)) != null) {
                                                                            i3 = R.id.personalizationDescriptionBulletTwoTxt;
                                                                            if (((StyledTextView) p095h3.d.t(R.id.personalizationDescriptionBulletTwoTxt, viewInflate)) != null) {
                                                                                i3 = R.id.personalizationDescriptionTitleTxt;
                                                                                TextView textView7 = (TextView) p095h3.d.t(R.id.personalizationDescriptionTitleTxt, viewInflate);
                                                                                if (textView7 != null) {
                                                                                    i3 = R.id.personalizationSwitch;
                                                                                    SwitchCompat switchCompat = (SwitchCompat) p095h3.d.t(R.id.personalizationSwitch, viewInflate);
                                                                                    if (switchCompat != null) {
                                                                                        i3 = R.id.pttIssuesGroup;
                                                                                        Group group = (Group) p095h3.d.t(R.id.pttIssuesGroup, viewInflate);
                                                                                        if (group != null) {
                                                                                            i3 = R.id.pttIssuesSection;
                                                                                            View viewT5 = p095h3.d.t(R.id.pttIssuesSection, viewInflate);
                                                                                            if (viewT5 != null) {
                                                                                                int i10 = R.id.pttIssueDisclaimerTxt;
                                                                                                TextView textView8 = (TextView) p095h3.d.t(R.id.pttIssueDisclaimerTxt, viewT5);
                                                                                                if (textView8 != null) {
                                                                                                    i10 = R.id.pttIssuesInfoIv;
                                                                                                    if (((ImageView) p095h3.d.t(R.id.pttIssuesInfoIv, viewT5)) != null) {
                                                                                                        ConstraintLayout constraintLayout = (ConstraintLayout) viewT5;
                                                                                                        Eb.b bVar = new Eb.b(constraintLayout, textView8, constraintLayout, 12);
                                                                                                        int i11 = R.id.rightEarPlotSwitch;
                                                                                                        EarSwitchView earSwitchView2 = (EarSwitchView) p095h3.d.t(R.id.rightEarPlotSwitch, viewInflate);
                                                                                                        if (earSwitchView2 != null) {
                                                                                                            i11 = R.id.soundPersonalizationTxt;
                                                                                                            TextView textView9 = (TextView) p095h3.d.t(R.id.soundPersonalizationTxt, viewInflate);
                                                                                                            if (textView9 != null) {
                                                                                                                i11 = R.id.testAgainBtn;
                                                                                                                Button button2 = (Button) p095h3.d.t(R.id.testAgainBtn, viewInflate);
                                                                                                                if (button2 != null) {
                                                                                                                    this.f31986b = new s((NestedScrollView) viewInflate, pTTAudiogramView, button, viewT, viewT2, viewT3, viewT4, earSwitchView, mimiPlayerView, textView, textView2, textView3, textView4, textView5, textView6, textView7, switchCompat, group, bVar, earSwitchView2, textView9, button2);
                                                                                                                    this.viewModelStore = new n0();
                                                                                                                    this.viewModelProvider = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsView$viewModelProvider$2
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
                                                                                                                    this.pttResultsViewModel = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsView$pttResultsViewModel$2
                                                                                                                        {
                                                                                                                            super(0);
                                                                                                                        }

                                                                                                                        @Override // p051dc.a
                                                                                                                        public final d invoke() {
                                                                                                                            m0 viewModelProvider = this.this$0.getViewModelProvider();
                                                                                                                            viewModelProvider.getClass();
                                                                                                                            InterfaceC1944d interfaceC1944dF = ve.a.F(d.class);
                                                                                                                            x xVar = viewModelProvider.f13216a;
                                                                                                                            String strV = interfaceC1944dF.v();
                                                                                                                            if (strV != null) {
                                                                                                                                return (d) xVar.t(interfaceC1944dF, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strV));
                                                                                                                            }
                                                                                                                            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                                                                                                                        }
                                                                                                                    });
                                                                                                                    this.processingViewModel = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsView$processingViewModel$2
                                                                                                                        {
                                                                                                                            super(0);
                                                                                                                        }

                                                                                                                        @Override // p051dc.a
                                                                                                                        public final u invoke() {
                                                                                                                            m0 viewModelProvider = this.this$0.getViewModelProvider();
                                                                                                                            viewModelProvider.getClass();
                                                                                                                            InterfaceC1944d interfaceC1944dF = ve.a.F(u.class);
                                                                                                                            x xVar = viewModelProvider.f13216a;
                                                                                                                            String strV = interfaceC1944dF.v();
                                                                                                                            if (strV != null) {
                                                                                                                                return (u) xVar.t(interfaceC1944dF, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strV));
                                                                                                                            }
                                                                                                                            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                                                                                                                        }
                                                                                                                    });
                                                                                                                    this.testAgainRequestDispatcher = new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsView$testAgainRequestDispatcher$1
                                                                                                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                                                                        public final void m615invoke() {
                                                                                                                        }

                                                                                                                        @Override // p051dc.a
                                                                                                                        public /* bridge */ /* synthetic */ Object invoke() {
                                                                                                                            m615invoke();
                                                                                                                            return m.f33901a;
                                                                                                                        }
                                                                                                                    };
                                                                                                                    return;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        i3 = i11;
                                                                                                    }
                                                                                                }
                                                                                                throw new NullPointerException("Missing required view with ID: ".concat(viewT5.getResources().getResourceName(i10)));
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    public static final void d(PTTResultsView pTTResultsView) {
        String string = pTTResultsView.getContext().getString(R.string.mimi_disclaimer_title);
        h.f(string, "context.getString(R.string.mimi_disclaimer_title)");
        String string2 = pTTResultsView.getContext().getString(R.string.mimi_disclaimer_body);
        h.f(string2, "context.getString(R.string.mimi_disclaimer_body)");
        io.mimi.sdk.profile.results.shared.b.a(pTTResultsView, string, string2);
        h0 h0Var = pTTResultsView.getPttResultsViewModel().f32004e;
        h0Var.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) h0Var.f1012a).a(new p295yb.d(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.J())), null);
    }

    public static final void e(PTTResultsView pTTResultsView) {
        s sVar = pTTResultsView.f31986b;
        if (sVar.f36388h.isEnabled()) {
            pTTResultsView.setLeftEarActive(!sVar.f36388h.isChecked);
        }
    }

    public static final void f(PTTResultsView pTTResultsView) {
        s sVar = pTTResultsView.f31986b;
        if (sVar.f36398t.isEnabled()) {
            pTTResultsView.setRightEarActive(!sVar.f36398t.isChecked);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u getProcessingViewModel() {
        return (u) this.processingViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final d getPttResultsViewModel() {
        return (d) this.pttResultsViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m0 getViewModelProvider() {
        return (m0) this.viewModelProvider.getValue();
    }

    private final void setLeftEarActive(boolean active) {
        s sVar = this.f31986b;
        sVar.f36383b.setLeftEarActive(active);
        sVar.f36388h.setChecked$libprofile_release(active);
        getPttResultsViewModel().f32003d.b(ViewProps.LEFT, active);
    }

    private final void setLeftEarResult(MimiTestResults.MimiPTTTestResultData resultData) {
        s sVar = this.f31986b;
        if (resultData != null) {
            sVar.f36383b.setLeftEarData$libprofile_release(resultData.getAudiogram());
            sVar.f36388h.setEnabled(!resultData.getAudiogram().isEmpty());
        } else {
            sVar.f36383b.setLeftEarData$libprofile_release(EmptyList.INSTANCE);
            sVar.f36388h.setEnabled(false);
        }
    }

    private final void setPttIssues(p258ub.a aVar) {
        List listA;
        this.pttIssues = aVar;
        Group group = this.f31986b.f36396r;
        h.f(group, "binding.pttIssuesGroup");
        group.setVisibility((aVar == null || (listA = p258ub.b.a(aVar)) == null) ? true : listA.isEmpty() ? 8 : 0);
    }

    private final void setRightEarActive(boolean active) {
        s sVar = this.f31986b;
        sVar.f36383b.setRightEarActive(active);
        sVar.f36398t.setChecked$libprofile_release(active);
        getPttResultsViewModel().f32003d.b(ViewProps.RIGHT, active);
    }

    private final void setRightEarResult(MimiTestResults.MimiPTTTestResultData resultData) {
        s sVar = this.f31986b;
        if (resultData != null) {
            sVar.f36383b.setRightEarData$libprofile_release(resultData.getAudiogram());
            sVar.f36398t.setEnabled(!resultData.getAudiogram().isEmpty());
        } else {
            sVar.f36383b.setRightEarData$libprofile_release(EmptyList.INSTANCE);
            sVar.f36398t.setEnabled(false);
        }
    }

    /* JADX INFO: renamed from: getOnTestIssuesClicked$libprofile_release, reason: from getter */
    public final Function1 getOnTestIssuesClicked() {
        return this.onTestIssuesClicked;
    }

    public final MimiTestResults.MimiPTTTestResult getPttResult() {
        return this.pttResult;
    }

    /* JADX INFO: renamed from: getTestAgainRequestDispatcher$libprofile_release, reason: from getter */
    public final p051dc.a getTestAgainRequestDispatcher() {
        return this.testAgainRequestDispatcher;
    }

    @Override // androidx.p011lifecycle.o0
    public n0 getViewModelStore() {
        return this.viewModelStore;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0070  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        String string;
        super.onAttachedToWindow();
        final s sVar = this.f31986b;
        EarSwitchView earSwitchView = sVar.f36388h;
        MimiPlayerView mimiPlayerView = sVar.f36389i;
        earSwitchView.setEarType$libprofile_release(MimiTestResults.EarType.LEFT);
        EarSwitchView earSwitchView2 = sVar.f36398t;
        earSwitchView2.setEarType$libprofile_release(MimiTestResults.EarType.RIGHT);
        Pattern pattern = e.f32615a;
        e.a(sVar.f36388h, new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsView$setupViews$1$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m610invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m610invoke() {
                PTTResultsView.e(this.this$0);
            }
        });
        e.a(earSwitchView2, new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsView$setupViews$1$2
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m611invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m611invoke() {
                PTTResultsView.f(this.this$0);
            }
        });
        e.c((ConstraintLayout) sVar.f36397s.f1359d, new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsView$setupViews$1$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final Object invoke() {
                PTTResultsView pTTResultsView = this.this$0;
                p258ub.a aVar = pTTResultsView.pttIssues;
                if (aVar == null) {
                    return null;
                }
                pTTResultsView.getOnTestIssuesClicked().invoke(aVar);
                return m.f33901a;
            }
        });
        e.a(sVar.f36395q, new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsView$setupViews$1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m612invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m612invoke() {
                boolean zIsChecked = sVar.f36395q.isChecked();
                sVar.f36395q.setEnabled(zIsChecked);
                this.getProcessingViewModel().k(zIsChecked);
            }
        });
        e.c(sVar.f36400v, new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsView$setupViews$1$5
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m613invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m613invoke() {
                Na.c cVar = this.this$0.getPttResultsViewModel().f32005f;
                TestType testType = TestType.PTT;
                cVar.getClass();
                h.g(testType, "testType");
                ((io.mimi.sdk.core.internal.analytics.d) cVar.f3825a).a(new p295yb.c(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", com.bumptech.glide.e.V(E.J(), testType))), null);
                this.this$0.getTestAgainRequestDispatcher().invoke();
            }
        });
        e.c(sVar.c, new p051dc.a() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsView$setupViews$1$6
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m614invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m614invoke() {
                PTTResultsView.d(this.this$0);
            }
        });
        MimiTestResults.MimiPTTTestResult mimiPTTTestResult = this.pttResult;
        if (mimiPTTTestResult != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(mimiPTTTestResult.getTimestamp());
            string = DateFormat.format("dd.MM.yyyy", calendar).toString();
            if (string == null) {
                string = "";
            }
        } else {
            string = "";
        }
        sVar.f36393o.setText(string);
        sVar.f36391m.setText(string);
        ((io.mimi.sdk.core.c) getPttResultsViewModel().f32002b.f26121b).f31336b.getClass();
        mimiPlayerView.setOnPlaySelected(new Function1() { // from class: io.mimi.sdk.profile.results.ptt.PTTResultsView$setupMediaPlayer$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return m.f33901a;
            }

            public final void invoke(boolean z10) {
                this.this$0.getPttResultsViewModel().c.b(z10);
            }
        });
        C cE = A.e(this);
        if (cE != null) {
            o.d(cE, Lifecycle$State.CREATED, new AnonymousClass1(null));
        }
        getPttResultsViewModel().f32006g.b(TestType.PTT);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        getPttResultsViewModel().f32007h.a(TestType.PTT);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            setLeftEarActive(true);
            setRightEarActive(true);
            super.onRestoreInstanceState(parcelable);
        } else {
            Bundle bundle = (Bundle) parcelable;
            super.onRestoreInstanceState(bundle.getParcelable("BUNDLE_SUPERSTATE"));
            setLeftEarActive(bundle.getBoolean("BUNDLE_LEFT_EAR_TOGGLE", true));
            setRightEarActive(bundle.getBoolean("BUNDLE_RIGHT_EAR_TOGGLE", true));
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("BUNDLE_SUPERSTATE", parcelableOnSaveInstanceState);
        s sVar = this.f31986b;
        bundle.putBoolean("BUNDLE_LEFT_EAR_TOGGLE", sVar.f36388h.isChecked);
        bundle.putBoolean("BUNDLE_RIGHT_EAR_TOGGLE", sVar.f36398t.isChecked);
        return bundle;
    }

    public final void setOnTestIssuesClicked$libprofile_release(Function1 function1) {
        h.g(function1, "<set-?>");
        this.onTestIssuesClicked = function1;
    }

    public final void setPttResult(MimiTestResults.MimiPTTTestResult mimiPTTTestResult) {
        this.pttResult = mimiPTTTestResult;
        p258ub.a aVar = null;
        setLeftEarResult(mimiPTTTestResult != null ? c.a(mimiPTTTestResult, MimiTestResults.EarType.LEFT) : null);
        setRightEarResult(mimiPTTTestResult != null ? c.a(mimiPTTTestResult, MimiTestResults.EarType.RIGHT) : null);
        if (mimiPTTTestResult != null) {
            List<MimiTestResults.MimiPTTTestResultData> results = mimiPTTTestResult.getResults();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = results.iterator();
            while (it.hasNext()) {
                y.l0(kotlin.reflect.full.a.G((MimiTestResults.MimiPTTTestResultData) it.next()), arrayList);
            }
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(MimiTestResultIssueReason.INSTANCE.forCode(((MimiTestResultIssue) it2.next()).getCode()));
            }
            aVar = new p258ub.a(kotlin.collections.s.j1(arrayList2), mimiPTTTestResult.getTimestamp());
        }
        setPttIssues(aVar);
    }

    public final void setTestAgainRequestDispatcher$libprofile_release(p051dc.a aVar) {
        h.g(aVar, "<set-?>");
        this.testAgainRequestDispatcher = aVar;
    }
}
