package com.ugreen.aiaudio.platform.android;

import android.media.AudioManager;
import com.ugreen.aiaudio.contract.AiRecordingFocusChange;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27227b;

    public /* synthetic */ e(Object obj, int i3) {
        this.f27226a = i3;
        this.f27227b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i3) {
        AiRecordingFocusChange aiRecordingFocusChange;
        switch (this.f27226a) {
            case 0:
                f fVar = (f) this.f27227b;
                if (i3 == -3 || i3 == -2 || i3 == -1) {
                    fVar.f27229b.invoke();
                    break;
                } else if (i3 == 1) {
                    fVar.c.invoke();
                    break;
                }
                break;
            default:
                com.ugreen.aiaudio.core.f fVar2 = (com.ugreen.aiaudio.core.f) this.f27227b;
                if (i3 == -3) {
                    aiRecordingFocusChange = AiRecordingFocusChange.LOSS_CAN_DUCK;
                } else if (i3 == -2) {
                    aiRecordingFocusChange = AiRecordingFocusChange.LOSS_TRANSIENT;
                } else if (i3 != -1) {
                    aiRecordingFocusChange = i3 != 1 ? null : AiRecordingFocusChange.GAIN;
                } else {
                    aiRecordingFocusChange = AiRecordingFocusChange.LOSS;
                }
                if (aiRecordingFocusChange != null) {
                    fVar2.invoke(aiRecordingFocusChange);
                }
                break;
        }
    }
}
