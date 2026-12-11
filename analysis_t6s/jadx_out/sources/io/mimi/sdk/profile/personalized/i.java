package io.mimi.sdk.profile.personalized;

import android.os.Handler;
import android.widget.SeekBar;
import androidx.appcompat.widget.SwitchCompat;
import io.mimi.sdk.profile.processing.s;
import io.mimi.sdk.profile.processing.v;
import io.mimi.sdk.profile.processing.w;
import io.mimi.sdk.profile.processing.x;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SwitchCompat f31874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SeekBar f31875b;
    public final /* synthetic */ Function1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f31876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p060e5.h f31877e;

    public i(SwitchCompat switchCompat, SeekBar seekBar, Function1 function1, Function1 function2, p060e5.h hVar) {
        this.f31874a = switchCompat;
        this.f31875b = seekBar;
        this.c = function1;
        this.f31876d = function2;
        this.f31877e = hVar;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        boolean zE;
        x xVar = (x) obj;
        boolean z10 = false;
        if (xVar instanceof w) {
            SwitchCompat switchCompat = this.f31874a;
            SeekBar seekBar = this.f31875b;
            Function1 function1 = this.c;
            Function1 function2 = this.f31876d;
            p060e5.h hVar = this.f31877e;
            switchCompat.setEnabled(false);
            switchCompat.setChecked(false);
            seekBar.setEnabled(false);
            seekBar.setProgress(0);
            function1.invoke(Boolean.FALSE);
            function2.invoke(0);
            hVar.a(3);
        } else if (xVar instanceof v) {
            SwitchCompat switchCompat2 = this.f31874a;
            SeekBar seekBar2 = this.f31875b;
            Function1 function3 = this.c;
            p060e5.h hVar2 = this.f31877e;
            v vVar = (v) xVar;
            switchCompat2.setEnabled(true);
            switchCompat2.setChecked(vVar.f31927b);
            seekBar2.setEnabled(vVar.f31927b);
            seekBar2.setProgress(vVar.c);
            function3.invoke(Boolean.valueOf(vVar.f31927b));
            s sVar = vVar.f31928d;
            if (sVar.f31901a == null && sVar.f31902b == null && sVar.c == null) {
                hVar2.a(3);
            } else {
                hVar2.getClass();
                D1.e eVarD = D1.e.D();
                p060e5.d dVar = hVar2.f30238t;
                synchronized (eVarD.f801b) {
                    zE = eVarD.E(dVar);
                }
                if (!zE) {
                    D1.e eVarD2 = D1.e.D();
                    int iG = hVar2.g();
                    p060e5.d dVar2 = hVar2.f30238t;
                    synchronized (eVarD2.f801b) {
                        try {
                            if (eVarD2.E(dVar2)) {
                                p060e5.i iVar = (p060e5.i) eVarD2.f802d;
                                iVar.f30242b = iG;
                                ((Handler) eVarD2.c).removeCallbacksAndMessages(iVar);
                                eVarD2.N((p060e5.i) eVarD2.f802d);
                            } else {
                                p060e5.i iVar2 = (p060e5.i) eVarD2.f803e;
                                if (iVar2 != null && iVar2.f30241a.get() == dVar2) {
                                    z10 = true;
                                }
                                if (z10) {
                                    ((p060e5.i) eVarD2.f803e).f30242b = iG;
                                } else {
                                    eVarD2.f803e = new p060e5.i(iG, dVar2);
                                }
                                p060e5.i iVar3 = (p060e5.i) eVarD2.f802d;
                                if (iVar3 == null || !eVarD2.p(iVar3, 4)) {
                                    eVarD2.f802d = null;
                                    eVarD2.P();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
        return m.f33901a;
    }
}
