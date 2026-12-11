package com.ugreen.iot.ui;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.fragment.app.AbstractC0924k0;
import androidx.p011lifecycle.A;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dialog.C1575a;
import com.ugreen.iot.viewModel.G;
import com.ugreen.iot.viewModel.H;
import com.ugreen.iot.viewModel.I;
import com.ugreen.iot.viewModel.J;
import com.ugreen.iot.viewModel.K;
import com.ugreen.iot.viewModel.L;
import com.ugreen.uikit.dialog.BaseDialogFragment;
import com.ugreen.uikit.dialog.P;
import com.ugreen.uikit.dialog.e0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/viewModel/L;", "state", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/viewModel/L;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.MainActivity$initObserver$2", f = "MainActivity.kt", l = {}, m = "invokeSuspend")
final class MainActivity$initObserver$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivity$initObserver$2(MainActivity mainActivity, Continuation<? super MainActivity$initObserver$2> continuation) {
        super(2, continuation);
        this.this$0 = mainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        MainActivity$initObserver$2 mainActivity$initObserver$2 = new MainActivity$initObserver$2(this.this$0, continuation);
        mainActivity$initObserver$2.L$0 = obj;
        return mainActivity$initObserver$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(L l3, Continuation<? super kotlin.m> continuation) {
        return ((MainActivity$initObserver$2) create(l3, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        L l3 = (L) this.L$0;
        MainActivity mainActivity = this.this$0;
        if (l3 instanceof K) {
            if (!kotlin.jvm.internal.h.b(mainActivity.f28452s, l3)) {
                mainActivity.f28452s = l3;
                String string2 = mainActivity.getString(R.string.app_update);
                kotlin.jvm.internal.h.f(string2, "getString(...)");
                K k = (K) l3;
                String str = k.f29144a;
                String str2 = k.f29145b;
                String string3 = mainActivity.getString(R.string.update);
                kotlin.jvm.internal.h.f(string3, "getString(...)");
                String string4 = k.f29147e ? mainActivity.getString(R.string.cancel) : "";
                kotlin.jvm.internal.h.d(string4);
                String str3 = k.c;
                C1575a c1575aC = com.bumptech.glide.e.C(string2, mainActivity.getString(R.string.update_version) + str + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + mainActivity.getString(R.string.update_content) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + str2, string3, string4, k.f29146d, k.f29147e);
                AbstractC0924k0 supportFragmentManager = mainActivity.getSupportFragmentManager();
                kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
                com.ugreen.iot.base.f.f(mainActivity, BaseDialogFragment.w(c1575aC, supportFragmentManager, "AppVersionUpdateDialog", A.h(mainActivity)), new MainActivity$showAppUpgradeDialog$1(mainActivity, str3, null));
            }
        } else if (!(l3 instanceof J)) {
            int i3 = MainActivity.f28444t;
            mainActivity.getClass();
            if (!kotlin.jvm.internal.h.b(l3, H.f29140a) && !kotlin.jvm.internal.h.b(l3, G.f29138a) && !kotlin.jvm.internal.h.b(l3, I.f29142a)) {
                throw new NoWhenBranchMatchedException();
            }
            mainActivity.f28452s = null;
        } else if (!kotlin.jvm.internal.h.b(mainActivity.f28452s, l3)) {
            mainActivity.f28452s = l3;
            List list = ((J) l3).f29143a;
            String string5 = mainActivity.getString(R.string.tip);
            List<String> listY0 = s.Y0(list, new e(mainActivity));
            ArrayList arrayList = new ArrayList();
            for (String str4 : listY0) {
                if (kotlin.jvm.internal.h.b(str4, com.ugreen.common.g.f27642b) || kotlin.jvm.internal.h.b(str4, com.ugreen.common.g.f27645f)) {
                    string = mainActivity.getString(R.string.privacy_policy);
                } else if (kotlin.jvm.internal.h.b(str4, com.ugreen.common.g.f27646g) || kotlin.jvm.internal.h.b(str4, com.ugreen.common.g.k)) {
                    string = mainActivity.getString(R.string.user_agreement);
                } else if (kotlin.jvm.internal.h.b(str4, com.ugreen.common.g.f27649l) || kotlin.jvm.internal.h.b(str4, com.ugreen.common.g.f27653p)) {
                    string = mainActivity.getString(R.string.personal_info_collection);
                } else {
                    string = (kotlin.jvm.internal.h.b(str4, com.ugreen.common.g.f27654q) || kotlin.jvm.internal.h.b(str4, com.ugreen.common.g.f27658u)) ? mainActivity.getString(R.string.personal_information_sharing_list_str) : null;
                }
                if (string != null) {
                    arrayList.add(string);
                }
            }
            String string6 = mainActivity.getString(R.string.update_agreement, s.I0(arrayList, "、", null, null, null, 62));
            kotlin.jvm.internal.h.f(string6, "getString(...)");
            SpannableString spannableString = new SpannableString(string6);
            int color = mainActivity.getColor(R.color.color_font_primary);
            int i10 = 2;
            for (Pair pair : t.b0(new Pair(mainActivity.getString(R.string.privacy_policy), new a(mainActivity, 0)), new Pair(mainActivity.getString(R.string.user_agreement), new a(mainActivity, 1)), new Pair(mainActivity.getString(R.string.personal_info_collection), new a(mainActivity, i10)), new Pair(mainActivity.getString(R.string.personal_information_sharing_list_str), new a(mainActivity, 3)))) {
                Object objComponent1 = pair.component1();
                kotlin.jvm.internal.h.f(objComponent1, "component1(...)");
                String str5 = (String) objComponent1;
                p051dc.a aVar = (p051dc.a) pair.component2();
                int iL0 = q.L0(string6, str5, 0, false, 6);
                if (iL0 >= 0) {
                    int length = str5.length() + iL0;
                    spannableString.setSpan(new ForegroundColorSpan(color), iL0, length, 33);
                    spannableString.setSpan(new f(aVar, color, 0), iL0, length, 33);
                }
            }
            P pA = e0.a(string5, 0, false, 0, 0, spannableString, 0, mainActivity.getString(R.string.agree_and_continue), 0, mainActivity.getString(R.string.cancel), 200, 4060606);
            AbstractC0924k0 supportFragmentManager2 = mainActivity.getSupportFragmentManager();
            kotlin.jvm.internal.h.f(supportFragmentManager2, "getSupportFragmentManager(...)");
            P.H(pA, supportFragmentManager2, "AgreementUpdateDialog", mainActivity, new b(mainActivity, i10), 8);
        }
        return kotlin.m.f33901a;
    }
}
