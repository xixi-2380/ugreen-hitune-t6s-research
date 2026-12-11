package com.ugreen.aiaudio.vendor.joygem;

import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.C2128q;
import kotlinx.coroutines.InterfaceC2127p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class JoyGemSdkRuntime$ensureSdkInitialized$1$result$1 extends FunctionReferenceImpl implements Function2 {
    public JoyGemSdkRuntime$ensureSdkInitialized$1$result$1(Object obj) {
        super(2, obj, w.class, "onSdkConnectionStateChanged", "onSdkConnectionStateChanged(Lcom/ugreen/aiaudio/vendor/joygem/JoyGemConnectionState;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((JoyGemConnectionState) obj, (String) obj2);
        return kotlin.m.f33901a;
    }

    public final void invoke(JoyGemConnectionState p3, String str) {
        kotlin.jvm.internal.h.g(p3, "p0");
        w wVar = (w) this.receiver;
        wVar.getClass();
        w.e(wVar, p3 == JoyGemConnectionState.FAILED ? AiDiagnosticLevel.ERROR : AiDiagnosticLevel.INFO, "JOYGEM_CONNECTION_STATE", "state=" + p3, str, 8);
        int i3 = v.f27344a[p3.ordinal()];
        if (i3 == 1) {
            InterfaceC2127p interfaceC2127p = (InterfaceC2127p) wVar.f27362u.get();
            if (interfaceC2127p != null) {
                ((C2128q) interfaceC2127p).Y(Boolean.TRUE);
                return;
            }
            return;
        }
        if (i3 != 2 && i3 != 3) {
            if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        InterfaceC2127p interfaceC2127p2 = (InterfaceC2127p) wVar.f27362u.get();
        if (interfaceC2127p2 != null || wVar.k.get() != null) {
            synchronized (wVar.f27355n) {
                wVar.f27354m.incrementAndGet();
                wVar.k.set(null);
            }
        }
        if (interfaceC2127p2 != null) {
            ((C2128q) interfaceC2127p2).Y(Boolean.FALSE);
        }
    }
}
