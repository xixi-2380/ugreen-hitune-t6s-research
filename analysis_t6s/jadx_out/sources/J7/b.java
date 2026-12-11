package J7;

import android.os.Bundle;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.H;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.view.ReactViewManager;
import com.google.android.material.datepicker.n;
import com.swmansion.rnscreens.C1382a;
import com.swmansion.rnscreens.C1395n;
import com.swmansion.rnscreens.K;
import com.swmansion.rnscreens.Z;
import com.ugreen.common.map.CoordType;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1540d;
import com.ugreen.iot.adapter.C1547k;
import com.ugreen.iot.adapter.C1558w;
import com.ugreen.iot.data.ItemData;
import com.ugreen.iot.ui.dialog.AbstractC1579e;
import com.ugreen.iot.ui.dialog.C1575a;
import com.ugreen.iot.ui.dialog.o;
import com.ugreen.iot.ui.map.MapLocationActivity;
import com.ugreen.rnmodule.communication.l;
import com.ugreen.uikit.dialog.C1721u;
import com.ugreen.uikit.widget.UStateInputView;
import io.mimi.sdk.profile.introduction.IntroductionFragment;
import io.mimi.sdk.profile.onboarding.OnboardingFragment;
import io.mimi.sdk.testflow.shared.Interruption;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.text.q;
import p085g5.k;
import p085g5.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2937b;

    public /* synthetic */ b(Object obj, int i3) {
        this.f2936a = i3;
        this.f2937b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:95:0x019c  */
    /* JADX WARN: Code duplicated, block: B:96:0x019e  */
    /* JADX WARN: Type inference failed for: r5v0, types: [dc.a, java.lang.Object] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Object objM708constructorimpl;
        CoordType coordType;
        int i3 = this.f2936a;
        ?? r5 = this.f2937b;
        switch (i3) {
            case 0:
                C1395n c1395n = (C1395n) r5;
                if (c1395n.getSheetClosesOnTouchOutside()) {
                    H fragment = c1395n.getFragment();
                    kotlin.jvm.internal.h.e(fragment, "null cannot be cast to non-null type com.swmansion.rnscreens.ScreenStackFragment");
                    ((com.swmansion.rnscreens.H) fragment).s();
                    return;
                }
                return;
            case 1:
                ReactViewManager.setFocusable$lambda$2((ReactViewGroup) r5, view);
                return;
            case 2:
                ((n) r5).k();
                throw null;
            case 3:
                C1382a c1382a = (C1382a) r5;
                View.OnClickListener onClickListener = c1382a.f26132l0;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                c1382a.f26133m0.e();
                return;
            case 4:
                K.a((K) r5);
                return;
            case 5:
                Z.d((Z) r5);
                return;
            case 6:
                p051dc.a aVar = ((C1540d) r5).f28282e;
                if (aVar != null) {
                    aVar.invoke();
                    return;
                }
                return;
            case 7:
                ((C1547k) r5).f28304d.invoke();
                return;
            case 8:
                ((C1558w) r5).f28327d.invoke();
                return;
            case 9:
                ((ItemData) r5).getOnClick().invoke();
                return;
            case 10:
                p051dc.a aVar2 = ((com.ugreen.iot.adapter.H) r5).f28244e;
                if (aVar2 != null) {
                    aVar2.invoke();
                    return;
                }
                return;
            case 11:
                ((com.ugreen.iot.adapter.Z) r5).f28273d.invoke();
                return;
            case 12:
                C1575a c1575a = (C1575a) r5;
                c1575a.u(new C1721u());
                Bundle arguments = c1575a.getArguments();
                if (arguments != null ? arguments.getBoolean("dismiss_on_positive", true) : true) {
                    c1575a.dismiss();
                    return;
                }
                return;
            case 13:
                ((AbstractC1579e) r5).dismiss();
                return;
            case 14:
                MapLocationActivity mapLocationActivity = (MapLocationActivity) r5;
                int i10 = MapLocationActivity.f28792s;
                Double d10 = (Double) mapLocationActivity.H().f29241b.b("key_latitude");
                if (d10 != null) {
                    double dDoubleValue = d10.doubleValue();
                    Double d11 = (Double) mapLocationActivity.H().f29241b.b("key_longitude");
                    if (d11 != null) {
                        double dDoubleValue2 = d11.doubleValue();
                        String string = mapLocationActivity.f28796q;
                        String str2 = mapLocationActivity.f28797r;
                        if (string != null && !q.N0(string) && str2 != null && !q.N0(str2)) {
                            Lazy lazy = com.ugreen.iot.ui.map.d.f28811a;
                            com.ugreen.iot.ui.map.a aVarC = com.ugreen.iot.ui.map.d.c(string, str2);
                            if (aVarC != null) {
                                String str3 = aVarC.j;
                                String str4 = aVarC.f28802f;
                                if (str4 == null || q.N0(str4)) {
                                    str4 = null;
                                }
                                String str5 = aVarC.f28803g;
                                if (str5 == null || q.N0(str5)) {
                                    str5 = null;
                                }
                                String str6 = aVarC.f28804h;
                                if (str6 == null || q.N0(str6)) {
                                    str6 = null;
                                }
                                String strI0 = s.I0(p.t0(new String[]{str4, str5, str6}), " ", null, null, null, 62);
                                if (q.N0(strI0)) {
                                    strI0 = null;
                                }
                                if (strI0 != null) {
                                    str3 = strI0;
                                } else if (str3 == null || q.N0(str3)) {
                                    str3 = null;
                                }
                                if (str3 != null && !q.N0(str3)) {
                                    str = str3;
                                } else if (string != null) {
                                    string = mapLocationActivity.getString(R.string.map_find_earphone);
                                    str = string;
                                } else {
                                    string = mapLocationActivity.getString(R.string.map_find_earphone);
                                    str = string;
                                }
                            } else if (string != null) {
                                string = mapLocationActivity.getString(R.string.map_find_earphone);
                                str = string;
                            } else {
                                string = mapLocationActivity.getString(R.string.map_find_earphone);
                                str = string;
                            }
                        } else if (string != null || q.N0(string)) {
                            try {
                                string = mapLocationActivity.getString(R.string.map_find_earphone);
                                str = string;
                            } catch (Exception unused) {
                                str = null;
                            }
                        } else {
                            str = string;
                        }
                        String str7 = (String) mapLocationActivity.H().f29241b.b("key_coord_type");
                        if (str7 != null) {
                            try {
                                objM708constructorimpl = Result.m708constructorimpl(CoordType.valueOf(str7));
                            } catch (Throwable th) {
                                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                            }
                            coordType = (CoordType) (Result.m714isFailureimpl(objM708constructorimpl) ? null : objM708constructorimpl);
                            if (coordType == null) {
                                coordType = CoordType.BD09;
                            }
                            break;
                        } else {
                            coordType = CoordType.BD09;
                        }
                        CoordType coordType2 = coordType;
                        kotlin.jvm.internal.h.g(coordType2, "coordType");
                        o oVar = new o(dDoubleValue, dDoubleValue2, coordType2, str);
                        AbstractC0924k0 supportFragmentManager = mapLocationActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
                        oVar.a(mapLocationActivity, supportFragmentManager, mapLocationActivity);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                l lVar = (l) r5;
                Log.d("UgreenNativeView", "View pressed for device: " + lVar.f29432a);
                RCTEventEmitter rCTEventEmitter = lVar.c;
                if (rCTEventEmitter != null) {
                    rCTEventEmitter.receiveEvent(lVar.getId(), "onPress", lVar.a());
                    return;
                }
                return;
            case 16:
                p085g5.c cVar = (p085g5.c) r5;
                EditText editText = cVar.f30495i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                cVar.p();
                return;
            case 17:
                ((k) r5).t();
                return;
            case 18:
                u uVar = (u) r5;
                EditText editText2 = uVar.f30580f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = uVar.f30580f;
                if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    uVar.f30580f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    uVar.f30580f.setTransformationMethod(null);
                }
                if (selectionEnd >= 0) {
                    uVar.f30580f.setSelection(selectionEnd);
                }
                uVar.p();
                return;
            case 19:
                Editable text2 = ((UStateInputView) r5).editText.getText();
                if (text2 != null) {
                    text2.clear();
                    return;
                }
                return;
            case 20:
                p192p2.d dVar = IntroductionFragment.f31770e;
                AbstractC0924k0 parentFragmentManager = ((IntroductionFragment) r5).getParentFragmentManager();
                kotlin.jvm.internal.h.f(parentFragmentManager, "parentFragmentManager");
                C0903a c0903a = new C0903a(parentFragmentManager);
                c0903a.f(android.R.anim.fade_in, android.R.anim.fade_out);
                c0903a.e(R.id.mimiFullscreenContainer, new OnboardingFragment(), null);
                c0903a.c(IntroductionFragment.f31772g);
                c0903a.i();
                return;
            case 21:
                io.mimi.sdk.testflow.shared.environmentmeter.e this$0 = (io.mimi.sdk.testflow.shared.environmentmeter.e) r5;
                kotlin.jvm.internal.h.g(this$0, "this$0");
                this$0.a();
                io.mimi.sdk.testflow.shared.k kVar = (io.mimi.sdk.testflow.shared.k) this$0.f32146d.f29948b;
                kVar.a(Interruption.LOUDNESS_DISABLE);
                kVar.g(Interruption.LOUDNESS);
                return;
            case 22:
                io.mimi.sdk.testflow.steps.setup.headphones.g this$1 = (io.mimi.sdk.testflow.steps.setup.headphones.g) r5;
                kotlin.jvm.internal.h.g(this$1, "this$0");
                this$1.s(false);
                return;
            case 23:
                io.mimi.sdk.testflow.steps.setup.phone.a this$2 = (io.mimi.sdk.testflow.steps.setup.phone.a) r5;
                kotlin.jvm.internal.h.g(this$2, "this$0");
                this$2.dismiss();
                return;
            case 24:
                io.mimi.sdk.testflow.steps.setup.phone.c this$3 = (io.mimi.sdk.testflow.steps.setup.phone.c) r5;
                kotlin.jvm.internal.h.g(this$3, "this$0");
                this$3.dismiss();
                return;
            default:
                r5.invoke();
                return;
        }
    }
}
