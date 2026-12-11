package com.ugreen.aiaudio.vendor.joygem;

import com.joygem.ai.callback.AsrTranslateCallback;
import com.joygem.ai.callback.AsrTranslateData;
import com.joygem.ai.callback.CallRecordAsrTranslateCallback;
import com.joygem.ai.config.CloseRecordingState;
import com.startburst.sdk.resp.AsrRes;
import com.ugreen.aiaudio.contract.z0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements CallRecordAsrTranslateCallback, AsrTranslateCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f27286b;
    public final /* synthetic */ d c;

    public /* synthetic */ b(p pVar, d dVar, int i3) {
        this.f27285a = i3;
        this.f27286b = pVar;
        this.c = dVar;
    }

    @Override // com.joygem.ai.callback.CallRecordAsrTranslateCallback
    public void notOnCall() {
        this.f27286b.onError(-10003, "Device is not in a call");
    }

    @Override // com.joygem.ai.callback.CallRecordAsrTranslateCallback, com.joygem.ai.callback.AsrTranslateCallback
    public final void onCompleted() {
        int i3 = this.f27285a;
    }

    @Override // com.joygem.ai.callback.CallRecordAsrTranslateCallback, com.joygem.ai.callback.AsrTranslateCallback
    public final void onFileSaved(String str) {
        switch (this.f27285a) {
            case 0:
                if (str == null) {
                    str = "";
                }
                this.f27286b.q(str);
                break;
            default:
                if (str == null) {
                    str = "";
                }
                this.f27286b.q(str);
                break;
        }
    }

    @Override // com.joygem.ai.callback.CallRecordAsrTranslateCallback, com.joygem.ai.callback.AsrTranslateCallback
    public final void onIntensityData(int i3, float[][] fArr) {
        switch (this.f27285a) {
            case 0:
                int iA = d.a(this.c, fArr);
                p pVar = this.f27286b;
                if (pVar.g()) {
                    pVar.j.i(new z0(p000a.a.p(iA, 0, 100)));
                }
                break;
            default:
                int iA2 = d.a(this.c, fArr);
                p pVar2 = this.f27286b;
                if (pVar2.g()) {
                    pVar2.j.i(new z0(p000a.a.p(iA2, 0, 100)));
                }
                break;
        }
    }

    @Override // com.joygem.ai.callback.CallRecordAsrTranslateCallback, com.joygem.ai.callback.AsrTranslateCallback
    public final void onRecognizeText(AsrTranslateData asrTranslateData) {
        switch (this.f27285a) {
            case 0:
                if (asrTranslateData != null) {
                    this.f27286b.r(asrTranslateData.getIndex(), asrTranslateData.getText());
                }
                break;
            default:
                if (asrTranslateData != null) {
                    this.f27286b.r(asrTranslateData.getIndex(), asrTranslateData.getText());
                }
                break;
        }
    }

    @Override // com.joygem.ai.callback.CallRecordAsrTranslateCallback, com.joygem.ai.callback.AsrTranslateCallback
    public final void onRecordError(int i3, String str) {
        switch (this.f27285a) {
            case 0:
                if (i3 == 9999) {
                    if (str == null) {
                        str = "";
                    }
                    this.f27286b.onError(i3, str);
                }
                break;
            default:
                if (i3 == 9999) {
                    if (str == null) {
                        str = "";
                    }
                    this.f27286b.onError(i3, str);
                }
                break;
        }
    }

    @Override // com.joygem.ai.callback.CallRecordAsrTranslateCallback
    public void onStereoRecognizeText(int i3, AsrTranslateData asrTranslateData) {
        if (asrTranslateData != null) {
            this.f27286b.r(asrTranslateData.getIndex(), asrTranslateData.getText());
        }
    }

    @Override // com.joygem.ai.callback.CallRecordAsrTranslateCallback
    public void onStereoTTSResult(int i3, int i10, byte[] bArr) {
        if (bArr != null) {
            this.f27286b.u(i10, bArr);
        }
    }

    @Override // com.joygem.ai.callback.CallRecordAsrTranslateCallback
    public void onStereoTranslateText(int i3, AsrTranslateData asrTranslateData) {
        if (asrTranslateData != null) {
            this.f27286b.t(asrTranslateData.getIndex(), asrTranslateData.getText());
        }
    }

    @Override // com.joygem.ai.callback.CallRecordAsrTranslateCallback, com.joygem.ai.callback.AsrTranslateCallback
    public final void onStop(CloseRecordingState closeRecordingState, String str) {
        switch (this.f27285a) {
            case 0:
                this.f27286b.s();
                break;
            default:
                this.f27286b.s();
                break;
        }
    }

    @Override // com.joygem.ai.callback.CallRecordAsrTranslateCallback, com.joygem.ai.callback.AsrTranslateCallback
    public final void onTranslateText(AsrTranslateData asrTranslateData) {
        switch (this.f27285a) {
            case 0:
                if (asrTranslateData != null) {
                    this.f27286b.t(asrTranslateData.getIndex(), asrTranslateData.getText());
                }
                break;
            default:
                if (asrTranslateData != null) {
                    this.f27286b.t(asrTranslateData.getIndex(), asrTranslateData.getText());
                }
                break;
        }
    }

    @Override // com.joygem.ai.callback.CallRecordAsrTranslateCallback, com.joygem.ai.callback.AsrTranslateCallback
    public final void onTtsResult(int i3, int i10, byte[] bArr) {
        switch (this.f27285a) {
            case 0:
                if (bArr != null) {
                    this.f27286b.u(i10, bArr);
                }
                break;
            default:
                if (bArr != null) {
                    this.f27286b.u(i10, bArr);
                }
                break;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    @Override // com.joygem.ai.callback.AsrTranslateCallback
    public void onPaused() {
    }

    @Override // com.joygem.ai.callback.AsrTranslateCallback
    public void onSpeakerResult(AsrRes asrRes) {
    }

    @Override // com.joygem.ai.callback.CallRecordAsrTranslateCallback
    public void onStereoSpeakerResult(int i3, AsrRes asrRes) {
    }
}
