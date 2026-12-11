package io.mimi.sdk.profile.cards;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import com.ugreen.iot.R;
import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import io.mimi.sdk.profile.onboarding.s;
import io.mimi.sdk.profile.onboarding.t;
import io.mimi.sdk.profile.onboarding.u;
import io.mimi.sdk.profile.onboarding.v;
import io.mimi.sdk.profile.onboarding.w;
import io.mimi.sdk.profile.results.ptt.PTTResultsBottomDialogFragment;
import io.mimi.sdk.testflow.activity.TestType;
import io.mimi.sdk.ux.util.ActivityIndicator$State;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.reflect.y;
import kotlinx.coroutines.flow.InterfaceC2084j;
import kotlinx.coroutines.flow.U0;
import p107i.C1754g;
import p107i.J;
import p186ob.p;
import p186ob.q;
import p186ob.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31748b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f31747a = i3;
        this.f31748b = obj;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        Integer yearOfBirth;
        String string;
        int i3 = this.f31747a;
        R3.m mVar = io.mimi.sdk.profile.l.f31788a;
        Oa.b bVar = Oa.b.f3918a;
        String str = "";
        kotlin.m mVar2 = kotlin.m.f33901a;
        Object obj2 = this.f31748b;
        switch (i3) {
            case 0:
                f fVar = (f) obj;
                final PttTestResultsCardFragment pttTestResultsCardFragment = (PttTestResultsCardFragment) obj2;
                if (kotlin.jvm.internal.h.b(fVar, d.f31749a)) {
                    View view = pttTestResultsCardFragment.getView();
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    View view2 = pttTestResultsCardFragment.getView();
                    if (view2 != null) {
                        view2.setOnClickListener(null);
                    }
                } else if (fVar instanceof e) {
                    View viewRequireView = pttTestResultsCardFragment.requireView();
                    kotlin.jvm.internal.h.f(viewRequireView, "requireView()");
                    viewRequireView.setVisibility(0);
                    final MimiTestResults.MimiPTTTestResult mimiPTTTestResult = ((e) fVar).f31750a;
                    View view3 = pttTestResultsCardFragment.getView();
                    if (view3 != null) {
                        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
                        io.mimi.sdk.ux.util.e.b(view3, mVar, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.PttTestResultsCardFragment$updatePttResults$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m581invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m581invoke() {
                                PttTestResultsCardFragment pttTestResultsCardFragment2 = pttTestResultsCardFragment;
                                MimiTestResults.MimiPTTTestResult latestTestResult = mimiPTTTestResult;
                                ((i) pttTestResultsCardFragment2.f31716b.getValue()).f31755b.b(TestType.PTT);
                                kotlin.jvm.internal.h.g(latestTestResult, "latestTestResult");
                                PTTResultsBottomDialogFragment pTTResultsBottomDialogFragment = new PTTResultsBottomDialogFragment();
                                Bundle bundle = new Bundle();
                                io.mimi.sdk.profile.results.ptt.b bVar2 = pTTResultsBottomDialogFragment.f31983g;
                                bVar2.getClass();
                                String strE = ((com.squareup.moshi.k) bVar2.f32000a.f29885b).e(latestTestResult);
                                kotlin.jvm.internal.h.f(strE, "adapter.toJson(testResult)");
                                bundle.putString("extra_ptt_test_results", strE);
                                pTTResultsBottomDialogFragment.setArguments(bundle);
                                pTTResultsBottomDialogFragment.show(pttTestResultsCardFragment2.getParentFragmentManager(), "io.mimi.sdk.profile.personalized.RESULTS_DIALOG");
                                R5.a.R(pttTestResultsCardFragment2);
                            }
                        });
                    }
                }
                break;
            case 1:
                v vVar = (v) obj;
                YourAccountCardFragment yourAccountCardFragment = (YourAccountCardFragment) obj2;
                t tVar = t.f31833a;
                if (kotlin.jvm.internal.h.b(vVar, tVar)) {
                    y[] yVarArr = YourAccountCardFragment.f31734e;
                    p pVar = (p) yourAccountCardFragment.f31736d.k(yourAccountCardFragment, YourAccountCardFragment.f31734e[0]);
                    pVar.f36370d.setVisibility(0);
                    LottieAnimationView lottieAnimationView = pVar.f36371e;
                    lottieAnimationView.setVisibility(4);
                    lottieAnimationView.setImageDrawable(null);
                } else if (kotlin.jvm.internal.h.b(vVar, t.f31834b)) {
                    y[] yVarArr2 = YourAccountCardFragment.f31734e;
                    p pVar2 = (p) yourAccountCardFragment.f31736d.k(yourAccountCardFragment, YourAccountCardFragment.f31734e[0]);
                    pVar2.f36370d.setVisibility(4);
                    LottieAnimationView lottieAnimationView2 = pVar2.f36371e;
                    lottieAnimationView2.setVisibility(0);
                    new io.mimi.sdk.ux.util.d(lottieAnimationView2, 14).b(ActivityIndicator$State.RUNNING, false);
                } else if (vVar instanceof u) {
                    Context contextRequireContext = yourAccountCardFragment.requireContext();
                    kotlin.jvm.internal.h.f(contextRequireContext, "requireContext()");
                    Uri uri = ((u) vVar).f31835a;
                    kotlin.jvm.internal.h.g(uri, "uri");
                    Intent intent = new Intent("android.intent.action.VIEW");
                    int iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiForegroundColorNormal, contextRequireContext) | (-16777216);
                    if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
                        Bundle bundle = new Bundle();
                        bundle.putBinder("android.support.customtabs.extra.SESSION", null);
                        intent.putExtras(bundle);
                    }
                    intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", iA);
                    intent.putExtras(bundle2);
                    intent.setData(uri);
                    contextRequireContext.startActivity(intent, null);
                    U0 u3 = ((w) yourAccountCardFragment.c.getValue()).f31837d;
                    u3.getClass();
                    u3.l(null, tVar);
                } else if (vVar instanceof s) {
                    y[] yVarArr3 = YourAccountCardFragment.f31734e;
                    yourAccountCardFragment.getClass();
                    p031c5.e eVar = Qa.b.f4319b;
                    p031c5.e.y(yourAccountCardFragment, YourAccountCardFragment.f31734e[1]).b(((s) vVar).f31832a, null);
                    U0 u5 = ((w) yourAccountCardFragment.c.getValue()).f31837d;
                    u5.getClass();
                    u5.l(null, tVar);
                    Context contextRequireContext2 = yourAccountCardFragment.requireContext();
                    kotlin.jvm.internal.h.f(contextRequireContext2, "requireContext()");
                    YourAccountCardFragment$onViewCreated$2$1$1 yourAccountCardFragment$onViewCreated$2$1$1 = new YourAccountCardFragment$onViewCreated$2$1$1(yourAccountCardFragment);
                    C1754g c1754g = new C1754g(contextRequireContext2, R.style.Dialog_Mimi);
                    c1754g.b(R.string.mimi_generic_title_something_went_wrong);
                    c1754g.a(R.string.mimi_generic_message_no_internet_connection);
                    c1754g.setPositiveButton(R.string.mimi_generic_action_retry, new io.mimi.sdk.profile.m(yourAccountCardFragment$onViewCreated$2$1$1, 0)).setNegativeButton(R.string.mimi_generic_cancel, null).c();
                }
                break;
            case 2:
                n nVar = (n) obj;
                final YourPersonalizationCardFragment yourPersonalizationCardFragment = (YourPersonalizationCardFragment) obj2;
                if (kotlin.jvm.internal.h.b(nVar, l.f31759a)) {
                    y[] yVarArr4 = YourPersonalizationCardFragment.f31742d;
                    View hideCard$lambda$0 = yourPersonalizationCardFragment.requireView();
                    kotlin.jvm.internal.h.f(hideCard$lambda$0, "hideCard$lambda$0");
                    hideCard$lambda$0.setVisibility(8);
                    ((r) yourPersonalizationCardFragment.f31743b.k(yourPersonalizationCardFragment, YourPersonalizationCardFragment.f31742d[0])).f36380b.setLevels(EmptyList.INSTANCE);
                    hideCard$lambda$0.setOnClickListener(null);
                } else if (nVar instanceof m) {
                    final m mVar3 = (m) nVar;
                    y[] yVarArr5 = YourPersonalizationCardFragment.f31742d;
                    View showCard$lambda$1 = yourPersonalizationCardFragment.requireView();
                    kotlin.jvm.internal.h.f(showCard$lambda$1, "showCard$lambda$1");
                    showCard$lambda$1.setVisibility(0);
                    ((r) yourPersonalizationCardFragment.f31743b.k(yourPersonalizationCardFragment, YourPersonalizationCardFragment.f31742d[0])).f36380b.setLevels(mVar3.f31760a);
                    Pattern pattern2 = io.mimi.sdk.ux.util.e.f32615a;
                    io.mimi.sdk.ux.util.e.b(showCard$lambda$1, mVar, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.YourPersonalizationCardFragment$showCard$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m593invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m593invoke() {
                            YourPersonalizationCardFragment yourPersonalizationCardFragment2 = yourPersonalizationCardFragment;
                            List list = mVar3.f31760a;
                            y[] yVarArr6 = YourPersonalizationCardFragment.f31742d;
                            ((o) yourPersonalizationCardFragment2.c.getValue()).f31762b.b(TestType.MT);
                            ve.a.J(list).show(yourPersonalizationCardFragment2.getParentFragmentManager(), "io.mimi.sdk.profile.personalized.RESULTS_DIALOG");
                            R5.a.R(yourPersonalizationCardFragment2);
                        }
                    });
                }
                break;
            case 3:
                Oa.e eVar2 = (Oa.e) obj;
                CreateHearingIdCardFragment createHearingIdCardFragment = (CreateHearingIdCardFragment) obj2;
                if (eVar2 instanceof Oa.d) {
                    CreateHearingIdCardFragment.i(createHearingIdCardFragment, true);
                } else if (eVar2 instanceof Oa.b) {
                    CreateHearingIdCardFragment.i(createHearingIdCardFragment, false);
                } else if (eVar2 instanceof Oa.c) {
                    CreateHearingIdCardFragment.i(createHearingIdCardFragment, false);
                    Context contextRequireContext3 = createHearingIdCardFragment.requireContext();
                    kotlin.jvm.internal.h.f(contextRequireContext3, "requireContext()");
                    io.mimi.sdk.profile.o.b(R.string.mimi_profile_state_onboarding_error_start_test_message, contextRequireContext3);
                    U0 u9 = ((io.mimi.sdk.profile.k) createHearingIdCardFragment.f31702d.getValue()).f31786e;
                    u9.getClass();
                    u9.l(null, bVar);
                }
                break;
            case 4:
                Oa.e eVar3 = (Oa.e) obj;
                EstimateHearingCardFragment estimateHearingCardFragment = (EstimateHearingCardFragment) obj2;
                if (eVar3 instanceof Oa.d) {
                    EstimateHearingCardFragment.i(estimateHearingCardFragment, true);
                } else if (eVar3 instanceof Oa.b) {
                    EstimateHearingCardFragment.i(estimateHearingCardFragment, false);
                } else if (eVar3 instanceof Oa.c) {
                    EstimateHearingCardFragment.i(estimateHearingCardFragment, false);
                    Context contextRequireContext4 = estimateHearingCardFragment.requireContext();
                    kotlin.jvm.internal.h.f(contextRequireContext4, "requireContext()");
                    io.mimi.sdk.profile.o.b(R.string.mimi_profile_state_onboarding_error_estimate_message, contextRequireContext4);
                    U0 u10 = ((io.mimi.sdk.profile.onboarding.c) estimateHearingCardFragment.c.getValue()).f31805g;
                    u10.getClass();
                    u10.l(null, bVar);
                }
                break;
            case 5:
                Oa.a aVar = (Oa.a) obj;
                LogoutCardFragment logoutCardFragment = (LogoutCardFragment) obj2;
                J j = logoutCardFragment.f31715d;
                y[] yVarArr6 = LogoutCardFragment.f31713e;
                TextView textView = ((p186ob.h) j.k(logoutCardFragment, yVarArr6[0])).f36339b;
                MimiUser mimiUser = (MimiUser) aVar.f3916a;
                if (mimiUser != null) {
                    String string2 = logoutCardFragment.getString(io.mimi.sdk.profile.o.c(mimiUser) ? R.string.mimi_action_reset_user : R.string.mimi_action_reset_anon);
                    if (string2 != null) {
                        str = string2;
                    }
                }
                textView.setText(str);
                MimiUser mimiUser2 = (MimiUser) aVar.f3916a;
                ((p186ob.h) logoutCardFragment.f31715d.k(logoutCardFragment, yVarArr6[0])).c.setImageResource(mimiUser2 != null ? io.mimi.sdk.profile.o.c(mimiUser2) ? R.drawable.mimi_ic_btn_sign_out : R.drawable.mimi_ic_btn_x : 0);
                break;
            default:
                Oa.a aVar2 = (Oa.a) obj;
                q qVar = (q) obj2;
                TextView textView2 = qVar.f36377g;
                MimiUser mimiUser3 = (MimiUser) aVar2.f3916a;
                if (mimiUser3 != null && (yearOfBirth = mimiUser3.getYearOfBirth()) != null && (string = yearOfBirth.toString()) != null) {
                    str = string;
                }
                textView2.setText(str);
                Group group = qVar.f36378h;
                MimiUser mimiUser4 = (MimiUser) aVar2.f3916a;
                group.setVisibility((mimiUser4 != null ? mimiUser4.getYearOfBirth() : null) != null ? 0 : 8);
                break;
        }
        return mVar2;
    }
}
