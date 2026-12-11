package com.ugreen.aiaudio.vendor.joygem;

import com.joygem.ai.callback.VoiceChatCallback;
import com.joygem.ai.cmd.event.JoyGemChatEvent;
import com.startburst.sdk.req.WsAsrReq;
import com.ugreen.aiaudio.contract.C1435b0;
import com.ugreen.aiaudio.contract.C1437c0;
import com.ugreen.aiaudio.contract.C1439d0;
import com.ugreen.aiaudio.contract.C1441e0;
import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.aiaudio.contract.Z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements VoiceChatCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f27287a;

    public c(j jVar) {
        this.f27287a = jVar;
    }

    @Override // com.joygem.ai.callback.VoiceChatCallback
    public final void onAsr(int i3, String str) {
        if (str == null) {
            str = "";
        }
        j jVar = this.f27287a;
        jVar.getClass();
        if (jVar.g()) {
            jVar.j.i(new C1437c0(i3, str));
        }
    }

    @Override // com.joygem.ai.callback.VoiceChatCallback
    public final void onChatControlEvent(JoyGemChatEvent event) {
        kotlin.jvm.internal.h.g(event, "event");
    }

    @Override // com.joygem.ai.callback.VoiceChatCallback
    public final void onError(int i3, String str) {
        if (str == null) {
            str = "";
        }
        j jVar = this.f27287a;
        jVar.getClass();
        if (jVar.g() && jVar.f27297f.u(JoyGemTerminalOwner.SDK_ERROR)) {
            com.ugreen.aiaudio.core.u uVar = jVar.j;
            String strValueOf = String.valueOf(i3);
            if (kotlin.text.q.N0(str)) {
                str = "JoyGem chat failed";
            }
            uVar.k(new C1471u(strValueOf, str));
            jVar.f27308m.a();
            jVar.j();
        }
    }

    @Override // com.joygem.ai.callback.VoiceChatCallback
    public final void onRespond(int i3, boolean z10, String str) {
        if (str == null) {
            str = "";
        }
        j jVar = this.f27287a;
        jVar.getClass();
        if (jVar.g()) {
            jVar.j.i(new C1441e0(i3, z10 ? 1 : 0, str));
        }
    }

    @Override // com.joygem.ai.callback.VoiceChatCallback
    public final void onSpeech(int i3, int i10, int i11, byte[] bArr, boolean z10) {
        if (bArr != null) {
            j jVar = this.f27287a;
            jVar.getClass();
            if (jVar.g()) {
                jVar.f27308m.b(i11, bArr);
            }
        }
    }

    @Override // com.joygem.ai.callback.VoiceChatCallback
    public final void onStateChange(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            j jVar = this.f27287a;
            if (iHashCode != 3540994) {
                if (iHashCode == 109757538) {
                    if (str.equals("start") && jVar.g()) {
                        jVar.j.i(new C1439d0(true));
                        return;
                    }
                    return;
                }
                if (iHashCode != 503000675 || !str.equals("interrupt")) {
                    return;
                }
            } else if (!str.equals(WsAsrReq.TYPE_STOP)) {
                return;
            }
            if (jVar.g()) {
                jVar.j.i(new C1439d0(false));
            }
        }
    }

    @Override // com.joygem.ai.callback.VoiceChatCallback
    public final void onStop() {
        j jVar = this.f27287a;
        p056e1.h hVar = jVar.f27297f;
        com.ugreen.aiaudio.core.u uVar = jVar.j;
        if (jVar.g()) {
            if (hVar.u(JoyGemTerminalOwner.SDK_END) || hVar.r()) {
                uVar.i(new C1435b0());
                uVar.i(Z.f27041a);
                uVar.f();
                jVar.f27308m.a();
                jVar.j();
            }
        }
    }

    @Override // com.joygem.ai.callback.VoiceChatCallback
    public final void onIntensityData(int i3, float[][] fArr) {
    }

    @Override // com.joygem.ai.callback.VoiceChatCallback
    public final void onTtsSampleRate(int i3, int i10) {
    }
}
