package io.mimi.sdk.testflow.shared;

import android.content.Context;
import android.media.AudioManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.fragment.app.M;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.N;
import androidx.p011lifecycle.O;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dialog.DialogInterfaceOnShowListenerC1576b;
import io.mimi.hte.AmbientLoudnessRating;
import io.mimi.sdk.testflow.flowfactory.MutableInterruptionData;
import io.mimi.sdk.testflow.steps.analytics.Reason;
import java.util.LinkedHashSet;
import java.util.regex.Pattern;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;
import p107i.DialogInterfaceC1755h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ y[] f32196t = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(k.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f32198b;
    public final e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.mimi.sdk.testflow.shared.environmentmeter.f f32199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.mimi.sdk.testflow.shared.volume.a f32200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f32201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableInterruptionData f32202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f32203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashSet f32204i;
    public final io.mimi.sdk.testflow.util.f j;
    public io.mimi.sdk.testflow.util.k k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public io.mimi.sdk.testflow.shared.environmentmeter.b f32205l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f32206m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f32207n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public x0 f32208o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public x0 f32209p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.ugreen.unisdk.h6magic.utlis.g f32210q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final g f32211r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final h f32212s;

    /* JADX WARN: Type inference failed for: r2v2, types: [io.mimi.sdk.testflow.shared.g] */
    /* JADX WARN: Type inference failed for: r2v3, types: [io.mimi.sdk.testflow.shared.h] */
    public k(Context context, C c, e eVar, io.mimi.sdk.testflow.shared.environmentmeter.f fVar, io.mimi.sdk.testflow.shared.volume.b bVar, i interruptionConfig, MutableInterruptionData interruptionData, n nVar) {
        kotlin.jvm.internal.h.g(interruptionConfig, "interruptionConfig");
        kotlin.jvm.internal.h.g(interruptionData, "interruptionData");
        this.f32197a = context;
        this.f32198b = c;
        this.c = eVar;
        this.f32199d = fVar;
        this.f32200e = bVar;
        this.f32201f = interruptionConfig;
        this.f32202g = interruptionData;
        this.f32203h = nVar;
        p031c5.e eVar2 = Qa.b.f4319b;
        this.f32204i = new LinkedHashSet();
        this.j = new io.mimi.sdk.testflow.util.f(context);
        this.f32210q = new com.ugreen.unisdk.h6magic.utlis.g(this, 11);
        this.f32211r = new io.mimi.sdk.testflow.util.g() { // from class: io.mimi.sdk.testflow.shared.g
            @Override // io.mimi.sdk.testflow.util.g
            public final void a(boolean z10) {
                Interruption interruption = Interruption.CONNECTIVITY;
                k kVar = this.f32158a;
                if (z10) {
                    kVar.g(interruption);
                } else {
                    kVar.a(interruption);
                }
            }
        };
        this.f32212s = new O() { // from class: io.mimi.sdk.testflow.shared.h
            @Override // androidx.p011lifecycle.O
            public final void a(Object obj) {
                N n6;
                AmbientLoudnessRating rate = (AmbientLoudnessRating) obj;
                kotlin.jvm.internal.h.g(rate, "rate");
                int value = rate.getValue();
                k kVar = this.f32159a;
                MutableInterruptionData mutableInterruptionData = kVar.f32202g;
                boolean z10 = value > mutableInterruptionData.getLoudnessLimit().getValue();
                boolean z11 = rate.getValue() <= mutableInterruptionData.getLoudnessLimit().getValue();
                if (!z10 || !kVar.f32204i.isEmpty()) {
                    if (z11) {
                        kVar.g(Interruption.LOUDNESS);
                        return;
                    }
                    return;
                }
                mutableInterruptionData.setLoudnessEventCount(mutableInterruptionData.getLoudnessEventCount() + 1);
                if (mutableInterruptionData.getLoudnessEventCount() <= 2) {
                    kVar.a(Interruption.LOUDNESS);
                    return;
                }
                if (mutableInterruptionData.getLoudnessEventCount() == 3) {
                    kVar.a(Interruption.LOUDNESS_DISABLE);
                    return;
                }
                io.mimi.sdk.testflow.shared.environmentmeter.b bVar2 = kVar.f32205l;
                if (bVar2 == null || (n6 = bVar2.f32139f) == null) {
                    return;
                }
                n6.g(kVar.f32212s);
            }
        };
    }

    public final void a(Interruption interruption) {
        p031c5.e.t(c().f4320a, 2, "addInterruption " + interruption, null);
        if (this.f32204i.add(interruption)) {
            d();
        }
    }

    public final void b() {
        p031c5.e.t(c().f4320a, 2, "cancelDismissWithSuccessJob: " + this.f32208o, null);
        x0 x0Var = this.f32208o;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f32208o = null;
    }

    public final Qa.b c() {
        p031c5.e eVar = Qa.b.f4319b;
        return p031c5.e.y(this, f32196t[0]);
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v13, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v15, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void d() throws IllegalAccessException {
        Qa.b bVarC = c();
        StringBuilder sb2 = new StringBuilder("handleLatestInterruption queuePaused=");
        sb2.append(this.f32207n);
        sb2.append(" inInterruption=");
        sb2.append(this.f32206m);
        sb2.append(" |interruptions|=");
        LinkedHashSet linkedHashSet = this.f32204i;
        sb2.append(linkedHashSet.size());
        int i3 = 2;
        p031c5.e.t(bVarC.f4320a, 2, sb2.toString(), null);
        if (this.f32207n || linkedHashSet.isEmpty()) {
            return;
        }
        if (this.f32206m) {
            b();
        } else {
            this.f32206m = true;
            n nVar = this.f32203h;
            if (nVar != null) {
                f fVar = nVar.f32220b;
                Enum r5 = fVar.f32156b;
                Enum r8 = nVar.f32219a;
                if (kotlin.jvm.internal.h.b(r5, r8)) {
                    r5 = null;
                }
                if (r5 != null) {
                    nVar.f32221d = r5;
                    fVar.b(r8);
                }
            }
        }
        Interruption interruption = (Interruption) s.J0(linkedHashSet);
        final e eVar = this.c;
        M m2 = eVar.f32126a;
        p031c5.e.t(c().f4320a, 2, "handleInterruption " + interruption, null);
        switch (j.f32195a[interruption.ordinal()]) {
            case 1:
                p031c5.e.t(c().f4320a, 2, "handleInterruption: VOLUME with: " + this.f32201f.f32163e + ' ', null);
                eVar.e(new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.InterruptionManager$handleInterruption$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m640invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m640invoke() {
                        k kVar = this.this$0;
                        Interruption interruption2 = Interruption.VOLUME;
                        y[] yVarArr = k.f32196t;
                        kVar.g(interruption2);
                    }
                });
                return;
            case 2:
                eVar.i();
                return;
            case 3:
                io.mimi.sdk.testflow.shared.environmentmeter.b bVar = this.f32205l;
                if (bVar != null) {
                    AmbientLoudnessRating loudnessLimit = this.f32202g.getLoudnessLimit();
                    kotlin.jvm.internal.h.g(loudnessLimit, "loudnessLimit");
                    com.ugreen.unisdk.h6magic.utlis.g listener = this.f32210q;
                    kotlin.jvm.internal.h.g(listener, "listener");
                    C c = this.f32198b;
                    io.mimi.sdk.testflow.shared.environmentmeter.e eVar2 = new io.mimi.sdk.testflow.shared.environmentmeter.e(m2, c, bVar, loudnessLimit, listener);
                    bVar.f32137d.e(c, eVar2.f32148f);
                    bVar.f32138e.e(c, eVar2.f32149g);
                    bVar.f32139f.e(c, eVar2.f32150h);
                    io.mimi.sdk.ux.widget.c cVar = (io.mimi.sdk.ux.widget.c) eVar.f32128d.getValue();
                    kotlin.jvm.internal.h.g(cVar, "<this>");
                    cVar.setOnShowListener(new DialogInterfaceOnShowListenerC1576b(cVar, i3));
                    e.g(eVar, cVar, InterruptState.ENVIRONMENT_METER, eVar2.f32147e, new BottomDialogManager$showEnvironmentMeterDialog$1$2(eVar2), 4);
                    return;
                }
                return;
            case 4:
                final p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.InterruptionManager$handleInterruption$3
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m641invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m641invoke() {
                        N n6;
                        k kVar = this.this$0;
                        y[] yVarArr = k.f32196t;
                        io.mimi.sdk.testflow.shared.environmentmeter.b bVar2 = kVar.f32205l;
                        if (bVar2 != null && (n6 = bVar2.f32139f) != null) {
                            n6.g(kVar.f32212s);
                        }
                        this.this$0.g(Interruption.LOUDNESS_DISABLE);
                    }
                };
                ?? r3 = eVar.j;
                if (r3 != 0) {
                    r3.invoke(Reason.AMBIENT_NOISE_INTERRUPTION);
                }
                J.c.P(m2, R.string.mimi_interruption_ambient_noise_alert_title, R.string.mimi_interruption_ambient_noise_alert_description, R.string.mimi_interruption_ambient_noise_troubleshoot_confirmation_action_exit, R.string.mimi_interruption_ambient_noise_troubleshoot_confirmation_action_continue, new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$showDisableLoudnessInterruptionDialog$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m628invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m628invoke() {
                        e.a(eVar, Reason.AMBIENT_NOISE_INTERRUPTION);
                        eVar.f32126a.finish();
                    }
                }, new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$showDisableLoudnessInterruptionDialog$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m629invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m629invoke() {
                        aVar.invoke();
                        ?? r10 = eVar.k;
                        if (r10 != 0) {
                            r10.invoke(Reason.AMBIENT_NOISE_INTERRUPTION);
                        }
                        Function1 function1 = eVar.f32134l;
                        if (function1 != null) {
                            function1.invoke(Reason.AMBIENT_NOISE_INTERRUPTION);
                        }
                    }
                }, 128).show();
                return;
            case 5:
                final p051dc.a aVar2 = new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.InterruptionManager$handleInterruption$4
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
                        m642invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m642invoke() throws Throwable {
                        k kVar = this.this$0;
                        Interruption interruption2 = Interruption.MIC_IN_USE;
                        y[] yVarArr = k.f32196t;
                        kVar.g(interruption2);
                        this.this$0.j();
                    }
                };
                ?? r10 = eVar.j;
                if (r10 != 0) {
                    r10.invoke(Reason.AUDIO_AVAILABILITY_INTERRUPTION);
                }
                DialogInterfaceC1755h dialogInterfaceC1755h = eVar.f32130f;
                if (dialogInterfaceC1755h != null) {
                    dialogInterfaceC1755h.dismiss();
                }
                DialogInterfaceC1755h dialogInterfaceC1755hP = J.c.P(m2, R.string.mimi_interruption_microphone_in_use_title, R.string.mimi_interruption_microphone_in_use_desc, R.string.mimi_flow_complete_failure_action_exit, R.string.mimi_generic_action_retry, new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$showMicrophoneInUseDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m634invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m634invoke() {
                        eVar.h(aVar2, Reason.AUDIO_AVAILABILITY_INTERRUPTION);
                    }
                }, new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$showMicrophoneInUseDialog$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m635invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m635invoke() {
                        aVar2.invoke();
                        ?? r11 = eVar.k;
                        if (r11 != 0) {
                            r11.invoke(Reason.AUDIO_AVAILABILITY_INTERRUPTION);
                        }
                    }
                }, 128);
                eVar.f32130f = dialogInterfaceC1755hP;
                dialogInterfaceC1755hP.show();
                return;
            case 6:
                final p051dc.a aVar3 = new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.InterruptionManager$handleInterruption$5
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m643invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m643invoke() {
                        k kVar = this.this$0;
                        Interruption interruption2 = Interruption.INACTIVITY;
                        y[] yVarArr = k.f32196t;
                        kVar.g(interruption2);
                    }
                };
                ?? r11 = eVar.j;
                if (r11 != 0) {
                    r11.invoke(Reason.SOFT_INACTIVITY_INTERRUPTION);
                }
                View viewInflate = ((LayoutInflater) eVar.f32127b.getValue()).inflate(R.layout.mimi_dialog_inactivity, (ViewGroup) null, false);
                LinearLayout linearLayout = (LinearLayout) viewInflate;
                Button button = (Button) p095h3.d.t(R.id.resumeButton, viewInflate);
                if (button == null) {
                    throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.resumeButton)));
                }
                Eb.g gVar = new Eb.g(linearLayout, button);
                Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
                io.mimi.sdk.ux.util.e.a(button, new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$showInactivityDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                    @Override // p051dc.a
                    public final Object invoke() {
                        aVar3.invoke();
                        ?? r12 = eVar.k;
                        if (r12 != 0) {
                            r12.invoke(Reason.SOFT_INACTIVITY_INTERRUPTION);
                        }
                        Function1 function1 = eVar.f32134l;
                        if (function1 == null) {
                            return null;
                        }
                        function1.invoke(Reason.SOFT_INACTIVITY_INTERRUPTION);
                        return kotlin.m.f33901a;
                    }
                });
                e.g(eVar, eVar.c(), InterruptState.INACTIVITY, gVar, null, 12);
                return;
            default:
                return;
        }
    }

    public final void e() throws IllegalAccessException {
        Qa.b bVarC = c();
        StringBuilder sb2 = new StringBuilder("handleNextInterruptionOrFinish queuePaused=");
        sb2.append(this.f32207n);
        sb2.append(" inInterruption=");
        sb2.append(this.f32206m);
        sb2.append(" |interruptions|=");
        LinkedHashSet linkedHashSet = this.f32204i;
        sb2.append(linkedHashSet.size());
        p031c5.e.t(bVarC.f4320a, 2, sb2.toString(), null);
        if (!linkedHashSet.isEmpty()) {
            d();
            return;
        }
        p031c5.e.t(c().f4320a, 2, "finish queuePaused=" + this.f32207n + " inInterruption=" + this.f32206m + " |interruptions|=" + linkedHashSet.size(), null);
        if (!this.f32207n && this.f32206m && linkedHashSet.isEmpty()) {
            this.f32208o = D.A(A.h(this.f32198b), null, null, new InterruptionManager$finish$1(this, null), 3);
        }
    }

    public final void f() {
        p031c5.e.t(c().f4320a, 3, "Pausing Interruption Manager", null);
        p031c5.e.t(c().f4320a, 2, "pause queuePaused=" + this.f32207n, null);
        if (this.f32207n) {
            return;
        }
        this.f32207n = true;
        io.mimi.sdk.testflow.shared.environmentmeter.b bVar = this.f32205l;
        if (bVar != null) {
            bVar.c();
        }
        b();
    }

    public final void g(Interruption interruption) {
        p031c5.e.t(c().f4320a, 2, "removeInterruption " + interruption, null);
        LinkedHashSet linkedHashSet = this.f32204i;
        boolean z10 = s.L0(linkedHashSet) == interruption;
        linkedHashSet.remove(interruption);
        if (z10) {
            e();
        }
    }

    public final void h() throws Throwable {
        p031c5.e.t(c().f4320a, 3, "Resuming Interruption Manager", null);
        p031c5.e.t(c().f4320a, 2, "resume queuePaused=" + this.f32207n + " inInterruption=" + this.f32206m, null);
        if (this.f32207n) {
            this.f32207n = false;
            j();
            if (this.f32201f.c) {
                p031c5.e.t(c().f4320a, 3, "Checking Media Volume Observer", null);
                io.mimi.sdk.testflow.util.k kVar = this.k;
                if (kVar != null) {
                    kVar.a();
                }
            }
            e();
        }
    }

    public final void i() throws Throwable {
        io.mimi.sdk.testflow.shared.environmentmeter.b bVar;
        N n6;
        Qa.b bVarC = c();
        StringBuilder sb2 = new StringBuilder("Starting Interruption Manager: ");
        i iVar = this.f32201f;
        sb2.append(iVar);
        p031c5.e.t(bVarC.f4320a, 3, sb2.toString(), null);
        Context context = this.f32197a;
        Object systemService = context.getSystemService("audio");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        ((AudioManager) systemService).getStreamMaxVolume(3);
        if (iVar.f32160a) {
            this.j.e(this.f32211r);
        }
        boolean z10 = iVar.f32161b;
        C c = this.f32198b;
        if (z10) {
            this.f32205l = new io.mimi.sdk.testflow.shared.environmentmeter.b(context, this.f32199d);
            MutableInterruptionData mutableInterruptionData = this.f32202g;
            if (mutableInterruptionData.getLoudnessLimit() != AmbientLoudnessRating.LOUD && mutableInterruptionData.getLoudnessEventCount() <= 2 && (bVar = this.f32205l) != null && (n6 = bVar.f32139f) != null) {
                n6.e(c, this.f32212s);
            }
            j();
        }
        if (iVar.f32162d) {
            p031c5.e.t(c().f4320a, 3, "Starting Headphone Volume Monitor: " + this.f32200e, null);
            this.f32209p = D.A(A.h(c), null, null, new InterruptionManager$startHeadphoneVolumeMonitor$1(this, null), 3);
        }
    }

    public final void j() throws Throwable {
        io.mimi.sdk.testflow.shared.environmentmeter.b bVar = this.f32205l;
        if (bVar != null) {
            bVar.a();
        }
        try {
            io.mimi.sdk.testflow.shared.environmentmeter.b bVar2 = this.f32205l;
            if (bVar2 != null) {
                bVar2.b(true);
            }
        } catch (UnsupportedOperationException e10) {
            Qa.b bVarC = c();
            p031c5.e.t(bVarC.f4320a, 3, e10.getMessage(), null);
            a(Interruption.MIC_IN_USE);
        }
    }

    public final void k() {
        p031c5.e.t(c().f4320a, 3, "Starting Phone Volume Monitor", null);
        if (this.f32201f.c) {
            io.mimi.sdk.testflow.util.k kVar = new io.mimi.sdk.testflow.util.k(this.f32197a);
            this.k = kVar;
            kVar.b(new InterruptionManager$startPhoneVolumeMonitor$1(this));
        }
    }

    public final void l() {
        p031c5.e.t(c().f4320a, 3, "Stopping Interruption Manager", null);
        p031c5.e.t(c().f4320a, 2, "stop queuePaused=" + this.f32207n + " inInterruption=" + this.f32206m, null);
        io.mimi.sdk.testflow.shared.environmentmeter.b bVar = this.f32205l;
        if (bVar != null) {
            io.mimi.sdk.testflow.shared.environmentmeter.f fVar = bVar.f32136b;
            if (bVar.f32140g) {
                bVar.c();
                fVar.h();
                fVar.d();
                bVar.f32140g = false;
            }
        }
        this.j.f();
        p031c5.e.t(c().f4320a, 3, "Stopping Phone Volume Monitor", null);
        io.mimi.sdk.testflow.util.k kVar = this.k;
        if (kVar != null) {
            kVar.c();
        }
        p031c5.e.t(c().f4320a, 3, "Stopping Headphone Volume Monitor: " + this.f32209p, null);
        x0 x0Var = this.f32209p;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.c.c().dismiss();
        this.f32207n = false;
        this.f32206m = false;
        this.f32204i.clear();
    }
}
