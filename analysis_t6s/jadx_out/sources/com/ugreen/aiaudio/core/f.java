package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.AiRecordingFocusChange;
import com.ugreen.aiaudio.contract.AiRecordingFocusPolicy;
import com.ugreen.aiaudio.contract.B0;
import com.ugreen.aiaudio.contract.C1454l;
import com.ugreen.db.room.base.dao.datamanager.AbstractC1503a;
import com.ugreen.db.room.base.dao.datamanager.C1514l;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import com.ugreen.uikit.dialog.O;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.InterfaceC2117g0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27117b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f27119e;

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, int i3) {
        this.f27116a = i3;
        this.f27117b = obj;
        this.c = obj2;
        this.f27118d = obj3;
        this.f27119e = obj4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f27116a) {
            case 0:
                u uVar = (u) this.f27117b;
                a aVar = (a) this.c;
                B0 b10 = (B0) this.f27118d;
                AiRecordingFocusPolicy policy = (AiRecordingFocusPolicy) this.f27119e;
                AiRecordingFocusChange change = (AiRecordingFocusChange) obj;
                kotlin.jvm.internal.h.g(change, "change");
                String aiType = aVar.f27114a.a();
                int i3 = b10.f26965a;
                uVar.getClass();
                kotlin.jvm.internal.h.g(aiType, "aiType");
                kotlin.jvm.internal.h.g(policy, "policy");
                if (change != AiRecordingFocusChange.GAIN) {
                    com.ugreen.rnmodule.ear.ai.isolate.p pVar = uVar.f27167e;
                    AiDiagnosticLevel aiDiagnosticLevel = AiDiagnosticLevel.WARN;
                    String str = uVar.f27166d;
                    String str2 = uVar.f27164a;
                    String diagnosticName = policy.getDiagnosticName();
                    String diagnosticName2 = change.getDiagnosticName();
                    StringBuilder sbN = androidx.media3.common.d.n("recordingType=", i3, ",policy=", diagnosticName, ",change=");
                    sbN.append(diagnosticName2);
                    pVar.a(new C1454l("recording_focus_lost", aiDiagnosticLevel, aiType, str, str2, null, null, sbN.toString(), 96));
                    if (uVar.k.get()) {
                        uVar.q("recordingFocus:" + change.getDiagnosticName());
                    }
                }
                return kotlin.m.f33901a;
            case 1:
                C1514l c1514l = (C1514l) this.f27117b;
                c1514l.getClass();
                return AbstractC1503a.o(c1514l, (RecordingsEntity) this.c, (TranscriptionEntity) this.f27118d, (FilesEntity) this.f27119e, (Continuation) obj);
            default:
                final com.ugreen.iot.ui.dialog.u uVar2 = (com.ugreen.iot.ui.dialog.u) this.f27117b;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.c;
                final Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) this.f27118d;
                final Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) this.f27119e;
                O showActionSheet = (O) obj;
                kotlin.jvm.internal.h.g(showActionSheet, "$this$showActionSheet");
                showActionSheet.f29682f = new K5.d(uVar2, 19);
                showActionSheet.f29681e = new com.facebook.react.runtime.o(7, uVar2, ref$ObjectRef);
                showActionSheet.f29765d = new p051dc.a() { // from class: com.ugreen.iot.ui.dialog.t
                    @Override // p051dc.a
                    public final Object invoke() {
                        u uVar3 = uVar2;
                        uVar3.f28650d = false;
                        uVar3.f28651e = false;
                        uVar3.a().o("");
                        Ref$ObjectRef ref$ObjectRef4 = ref$ObjectRef2;
                        InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) ref$ObjectRef4.element;
                        if (interfaceC2117g0 != null) {
                            interfaceC2117g0.a(null);
                        }
                        ref$ObjectRef4.element = null;
                        Ref$ObjectRef ref$ObjectRef5 = ref$ObjectRef3;
                        InterfaceC2117g0 interfaceC2117g1 = (InterfaceC2117g0) ref$ObjectRef5.element;
                        if (interfaceC2117g1 != null) {
                            interfaceC2117g1.a(null);
                        }
                        ref$ObjectRef5.element = null;
                        return kotlin.m.f33901a;
                    }
                };
                return kotlin.m.f33901a;
        }
    }
}
