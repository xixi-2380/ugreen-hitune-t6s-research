package androidx.compose.ui.platform;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.joygem.ai.JoyGemDeviceOperate;
import com.quick.qt.analytics.pro.ak;
import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.C1448i;
import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.data.DeviceBean;
import com.ugreen.iot.R;
import com.ugreen.iot.data.ManualScanStatus;
import com.ugreen.iot.ui.dev.ScanDeviceOldActivity;
import com.ugreen.iot.ui.fragment.home.DevicesFragment;
import com.ugreen.rnmodule.ear.UGRNMimiModule;
import com.ugreen.uikit.dialog.AbstractC1726z;
import com.ugreen.uikit.dialog.C1713l;
import com.ugreen.uikit.dialog.C1719s;
import com.ugreen.uikit.dialog.C1720t;
import com.ugreen.uikit.dialog.C1721u;
import com.ugreen.uikit.dialog.C1722v;
import com.ugreen.uikit.dialog.C1723w;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import io.mimi.sdk.profile.personalized.MimiPlayerView;
import io.mimi.sdk.profile.personalized.PersonalizedProfileFragment;
import io.mimi.sdk.profile.results.mt.PersonalizationResultsWithLevelsBottomDialogFragment;
import io.mimi.sdk.profile.results.ptt.PTTResultsBottomDialogFragment;
import io.mimi.sdk.profile.results.ptt.PTTResultsView;
import io.mimi.sdk.testflow.shared.Interruption;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Z0 implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11906b;

    public /* synthetic */ Z0(Object obj, int i3) {
        this.f11905a = i3;
        this.f11906b = obj;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) throws IllegalAccessException {
        com.ugreen.aiaudio.contract.G e10;
        p051dc.a aVar;
        Enum r11;
        int i3 = this.f11905a;
        final int i10 = 1;
        final int i11 = 2;
        final int i12 = 0;
        kotlin.m mVar = kotlin.m.f33901a;
        Object obj2 = this.f11906b;
        switch (i3) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((Function1) ((androidx.compose.runtime.Q0) obj2).getValue()).invoke(bool);
                return mVar;
            case 1:
                ((C0830s0) obj2).f12058a.l(((Number) obj).floatValue());
                return mVar;
            case 2:
                Object objS = ((kotlinx.coroutines.channels.p) obj2).s(obj, continuation);
                return objS == CoroutineSingletons.COROUTINE_SUSPENDED ? objS : mVar;
            case 3:
                C1448i c1448i = (C1448i) obj;
                com.ugreen.aiaudio.vendor.joygem.d dVar = ((com.ugreen.aiaudio.vendor.joygem.w) obj2).f27345a;
                String characteristicId = c1448i.f27070b.f27061b;
                byte[] payload = c1448i.c;
                dVar.getClass();
                kotlin.jvm.internal.h.g(characteristicId, "characteristicId");
                kotlin.jvm.internal.h.g(payload, "payload");
                try {
                    JoyGemDeviceOperate.INSTANCE.sendDataToSdk(payload, UUID.fromString(characteristicId));
                    e10 = new com.ugreen.aiaudio.contract.F(mVar);
                    break;
                } catch (Throwable th) {
                    e10 = new com.ugreen.aiaudio.contract.E(new C1471u(com.ugreen.aiaudio.vendor.joygem.d.f(th), "JoyGem SDK call failed"));
                }
                if (e10 instanceof com.ugreen.aiaudio.contract.E) {
                    com.ugreen.aiaudio.vendor.joygem.w.e((com.ugreen.aiaudio.vendor.joygem.w) obj2, AiDiagnosticLevel.ERROR, "JOYGEM_DEVICE_TRANSPORT", "sdk_receive_failed", null, 24);
                }
                return mVar;
            case 4:
                com.ugreen.common.dialog.j jVar = (com.ugreen.common.dialog.j) obj;
                final com.ugreen.commonui.dialog.permission.f fVar = (com.ugreen.commonui.dialog.permission.f) obj2;
                jVar.getClass();
                if (!(jVar instanceof com.ugreen.common.dialog.h)) {
                    if (jVar instanceof com.ugreen.common.dialog.i) {
                        com.ugreen.commonui.dialog.permission.c cVar = fVar.f27739b;
                        ((p198p9.a) cVar.l()).c.setOnClickListener(new View.OnClickListener() { // from class: com.ugreen.commonui.dialog.permission.e
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i12) {
                                    case 0:
                                        ((View) fVar.f27740d.getValue()).callOnClick();
                                        break;
                                    case 1:
                                        ((View) fVar.f27741e.getValue()).callOnClick();
                                        break;
                                    default:
                                        ((View) fVar.f27741e.getValue()).callOnClick();
                                        break;
                                }
                            }
                        });
                        ((p198p9.a) cVar.l()).f37143b.setOnClickListener(new View.OnClickListener() { // from class: com.ugreen.commonui.dialog.permission.e
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i10) {
                                    case 0:
                                        ((View) fVar.f27740d.getValue()).callOnClick();
                                        break;
                                    case 1:
                                        ((View) fVar.f27741e.getValue()).callOnClick();
                                        break;
                                    default:
                                        ((View) fVar.f27741e.getValue()).callOnClick();
                                        break;
                                }
                            }
                        });
                        ((p198p9.a) cVar.l()).f37144d.setOnClickListener(new View.OnClickListener() { // from class: com.ugreen.commonui.dialog.permission.e
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i11) {
                                    case 0:
                                        ((View) fVar.f27740d.getValue()).callOnClick();
                                        break;
                                    case 1:
                                        ((View) fVar.f27741e.getValue()).callOnClick();
                                        break;
                                    default:
                                        ((View) fVar.f27741e.getValue()).callOnClick();
                                        break;
                                }
                            }
                        });
                        ((p198p9.a) cVar.l()).f37145e.setTextAlignment(4);
                    } else {
                        fVar.dismiss();
                    }
                }
                return mVar;
            case 5:
                ScanDeviceOldActivity scanDeviceOldActivity = (ScanDeviceOldActivity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    com.ugreen.iot.ui.permission.f fVar2 = scanDeviceOldActivity.f28519q;
                    if (fVar2 == null) {
                        kotlin.jvm.internal.h.n("blePermissionController");
                        throw null;
                    }
                    fVar2.start();
                } else {
                    int i13 = ScanDeviceOldActivity.w;
                    scanDeviceOldActivity.getClass();
                }
                return mVar;
            case 6:
                String str = (String) obj;
                DevicesFragment devicesFragment = (DevicesFragment) obj2;
                if (devicesFragment.isAdded()) {
                    devicesFragment.y(str);
                }
                return mVar;
            case 7:
                List list = (List) obj;
                com.ugreen.iot.viewModel.T t3 = (com.ugreen.iot.viewModel.T) obj2;
                for (DeviceBean deviceBean : t3.k) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Iterator it2 = ((p022b9.f) it.next()).getSubGroups().iterator();
                        while (it2.hasNext()) {
                            for (p022b9.g gVar : ((p022b9.h) it2.next()).getItems()) {
                                if (kotlin.jvm.internal.h.b(deviceBean.getName(), gVar.getName())) {
                                    deviceBean.setImageSrc(gVar.getImage());
                                }
                                break;
                            }
                        }
                    }
                }
                AbstractC1141j.i(t3.f29237d.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q()).m(com.ugreen.common.g.f27661z, new Gson().toJson(t3.k));
                return mVar;
            case 8:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                com.ugreen.iot.viewModel.x0 x0Var = (com.ugreen.iot.viewModel.x0) obj2;
                if (x0Var.f29288n && !zBooleanValue) {
                    x0Var.f29288n = false;
                    x0Var.f29281e.h(ManualScanStatus.SCAN_FINISHED);
                    kotlinx.coroutines.x0 x0Var2 = x0Var.f29287m;
                    if (x0Var2 != null) {
                        x0Var2.a(null);
                    }
                }
                return mVar;
            case 9:
                U9.d dVar2 = (U9.d) obj;
                UGRNMimiModule uGRNMimiModule = (UGRNMimiModule) obj2;
                uGRNMimiModule.traceInfo("collector.event " + uGRNMimiModule.traceSummary(dVar2));
                uGRNMimiModule.emitEvent(dVar2);
                return mVar;
            case 10:
                AbstractC1726z abstractC1726z = (AbstractC1726z) obj;
                C1713l c1713l = (C1713l) obj2;
                abstractC1726z.getClass();
                if ((abstractC1726z instanceof C1721u) || (abstractC1726z instanceof C1722v)) {
                    p051dc.a aVar2 = c1713l.f29763a;
                    if (aVar2 != null) {
                        aVar2.invoke();
                    }
                } else if (abstractC1726z instanceof C1719s) {
                    p051dc.a aVar3 = c1713l.f29764b;
                    if (aVar3 != null) {
                        aVar3.invoke();
                    }
                } else if (abstractC1726z instanceof C1720t) {
                    p051dc.a aVar4 = c1713l.c;
                    if (aVar4 != null) {
                        aVar4.invoke();
                    }
                } else if ((abstractC1726z instanceof C1723w) && (aVar = c1713l.f29765d) != null) {
                    aVar.invoke();
                }
                return mVar;
            case 11:
                Object objS2 = ((io.mimi.sdk.profile.j) obj2).f31781d.s((io.mimi.sdk.profile.g) obj, continuation);
                return objS2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objS2 : mVar;
            case 12:
                sb.c cVar2 = (sb.c) obj;
                PersonalizedProfileFragment personalizedProfileFragment = (PersonalizedProfileFragment) obj2;
                kotlin.reflect.y[] yVarArr = PersonalizedProfileFragment.f31845g;
                personalizedProfileFragment.getClass();
                if (cVar2 instanceof sb.a) {
                    PersonalizationResultsWithLevelsBottomDialogFragment personalizationResultsWithLevelsBottomDialogFragmentJ = ve.a.J(((sb.a) cVar2).f37695a.getLevels());
                    personalizedProfileFragment.i();
                    personalizationResultsWithLevelsBottomDialogFragmentJ.show(personalizedProfileFragment.getChildFragmentManager(), "io.mimi.sdk.profile.personalized.RESULTS_DIALOG");
                } else if (cVar2 instanceof sb.b) {
                    MimiTestResults.MimiPTTTestResult mimiPTTTestResult = ((sb.b) cVar2).f37696a;
                    PTTResultsBottomDialogFragment pTTResultsBottomDialogFragment = new PTTResultsBottomDialogFragment();
                    Bundle bundle = new Bundle();
                    io.mimi.sdk.profile.results.ptt.b bVar = pTTResultsBottomDialogFragment.f31983g;
                    bVar.getClass();
                    String strE = ((com.squareup.moshi.k) bVar.f32000a.f29885b).e(mimiPTTTestResult);
                    kotlin.jvm.internal.h.f(strE, "adapter.toJson(testResult)");
                    bundle.putString("extra_ptt_test_results", strE);
                    pTTResultsBottomDialogFragment.setArguments(bundle);
                    personalizedProfileFragment.i();
                    pTTResultsBottomDialogFragment.show(personalizedProfileFragment.getChildFragmentManager(), "io.mimi.sdk.profile.personalized.RESULTS_DIALOG");
                } else if (cVar2 == null) {
                    personalizedProfileFragment.i();
                }
                R5.a.R(personalizedProfileFragment);
                return mVar;
            case 13:
                ((p186ob.c) obj2).f36322b.setEnabled(((Boolean) obj).booleanValue());
                return mVar;
            case 14:
                io.mimi.sdk.profile.processing.x xVar = (io.mimi.sdk.profile.processing.x) obj;
                p186ob.s sVar = ((PTTResultsView) obj2).f31986b;
                if (xVar instanceof io.mimi.sdk.profile.processing.v) {
                    sVar.f36395q.setEnabled(true);
                    SwitchCompat switchCompat = sVar.f36395q;
                    boolean z10 = ((io.mimi.sdk.profile.processing.v) xVar).f31927b;
                    switchCompat.setChecked(z10);
                    MimiPlayerView mimiPlayerView = sVar.f36389i;
                    ((TextView) mimiPlayerView.f31841a.f1355d).setText(mimiPlayerView.getContext().getString(z10 ? R.string.mimi_audio_player_description_after : R.string.mimi_audio_player_description_before));
                } else if (xVar instanceof io.mimi.sdk.profile.processing.w) {
                    sVar.f36395q.setChecked(false);
                    sVar.f36395q.setEnabled(true);
                }
                return mVar;
            case 15:
                Interruption interruption = Interruption.VOLUME;
                kotlin.reflect.y[] yVarArr2 = io.mimi.sdk.testflow.shared.k.f32196t;
                ((io.mimi.sdk.testflow.shared.k) obj2).a(interruption);
                return mVar;
            case 16:
                io.mimi.sdk.testflow.shared.interruption.monitor.e eVar = (io.mimi.sdk.testflow.shared.interruption.monitor.e) obj;
                io.mimi.sdk.testflow.shared.interruption.h hVar = (io.mimi.sdk.testflow.shared.interruption.h) obj2;
                kotlin.reflect.y[] yVarArr3 = io.mimi.sdk.testflow.shared.interruption.h.j;
                p031c5.e.t(hVar.a().f4320a, 3, "handleMonitorEvent() - " + eVar, null);
                if (eVar instanceof io.mimi.sdk.testflow.shared.interruption.monitor.c) {
                    hVar.d(((io.mimi.sdk.testflow.shared.interruption.monitor.c) eVar).f32189a);
                } else if (eVar instanceof io.mimi.sdk.testflow.shared.interruption.monitor.d) {
                    io.mimi.sdk.testflow.shared.interruption.k kVar = ((io.mimi.sdk.testflow.shared.interruption.monitor.d) eVar).f32190a;
                    p031c5.e.t(hVar.a().f4320a, 2, "addInterruption " + kVar, null);
                    LinkedHashMap linkedHashMap = hVar.f32177d;
                    boolean zContainsKey = linkedHashMap.containsKey(kVar.getClass());
                    linkedHashMap.put(kVar.getClass(), kVar);
                    if (!zContainsKey) {
                        hVar.b();
                    }
                }
                return mVar;
            case 17:
                io.mimi.sdk.testflow.steps.explanation.f fVar3 = (io.mimi.sdk.testflow.steps.explanation.f) obj;
                io.mimi.sdk.testflow.steps.explanation.c cVar3 = (io.mimi.sdk.testflow.steps.explanation.c) obj2;
                if (fVar3 instanceof io.mimi.sdk.testflow.steps.explanation.d) {
                    io.mimi.sdk.testflow.shared.n nVar = (io.mimi.sdk.testflow.shared.n) cVar3.x.getValue();
                    io.mimi.sdk.testflow.shared.f fVar4 = nVar.f32220b;
                    Enum r3 = fVar4.f32156b;
                    Enum r5 = nVar.f32219a;
                    if (kotlin.jvm.internal.h.b(r3, r5)) {
                        r3 = null;
                    }
                    if (r3 != null) {
                        nVar.f32221d = r3;
                        fVar4.b(r5);
                    }
                    io.mimi.sdk.testflow.shared.interruption.a aVar5 = cVar3.f32262u;
                    if (aVar5 == null) {
                        kotlin.jvm.internal.h.n("interruptionDialogPresenter");
                        throw null;
                    }
                    aVar5.a(((io.mimi.sdk.testflow.steps.explanation.d) fVar3).f32266a);
                } else if (kotlin.jvm.internal.h.b(fVar3, io.mimi.sdk.testflow.steps.explanation.e.f32267a)) {
                    io.mimi.sdk.testflow.shared.n nVar2 = (io.mimi.sdk.testflow.shared.n) cVar3.x.getValue();
                    Enum r12 = nVar2.f32221d;
                    if (r12 != null && (r11 = (Enum) nVar2.c.invoke(r12)) != null) {
                        nVar2.f32220b.b(r11);
                    }
                    nVar2.f32221d = null;
                    io.mimi.sdk.testflow.shared.interruption.a aVar6 = cVar3.f32262u;
                    if (aVar6 == null) {
                        kotlin.jvm.internal.h.n("interruptionDialogPresenter");
                        throw null;
                    }
                    aVar6.b();
                }
                return mVar;
            default:
                io.mimi.sdk.testflow.steps.volumeadjustmentinfo.d dVar3 = (io.mimi.sdk.testflow.steps.volumeadjustmentinfo.d) obj;
                io.mimi.sdk.testflow.steps.volumeadjustmentinfo.a aVar7 = (io.mimi.sdk.testflow.steps.volumeadjustmentinfo.a) obj2;
                if (dVar3 instanceof io.mimi.sdk.testflow.steps.volumeadjustmentinfo.b) {
                    io.mimi.sdk.testflow.shared.interruption.a aVar8 = aVar7.f32523u;
                    if (aVar8 == null) {
                        kotlin.jvm.internal.h.n("interruptionDialogPresenter");
                        throw null;
                    }
                    aVar8.a(((io.mimi.sdk.testflow.steps.volumeadjustmentinfo.b) dVar3).f32525a);
                } else if (kotlin.jvm.internal.h.b(dVar3, io.mimi.sdk.testflow.steps.volumeadjustmentinfo.c.f32526a)) {
                    io.mimi.sdk.testflow.shared.interruption.a aVar9 = aVar7.f32523u;
                    if (aVar9 == null) {
                        kotlin.jvm.internal.h.n("interruptionDialogPresenter");
                        throw null;
                    }
                    aVar9.b();
                }
                return mVar;
        }
    }
}
