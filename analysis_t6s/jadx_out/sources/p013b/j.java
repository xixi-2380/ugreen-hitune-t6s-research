package p013b;

import Ee.n;
import com.startburst.sdk.api.BaseOpusDecoder;
import com.startburst.sdk.api.IVoiceChatCallback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements BaseOpusDecoder.PcmDataListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f13765a;

    public j(m mVar) {
        this.f13765a = mVar;
    }

    @Override // com.startburst.sdk.api.BaseOpusDecoder.PcmDataListener
    public final void onIntensityData(int i3, float[][] fArr) {
        IVoiceChatCallback iVoiceChatCallback;
        if (!this.f13765a.f13771d || (iVoiceChatCallback = n.a().f1532y) == null) {
            return;
        }
        iVoiceChatCallback.onIntensityData(i3, fArr);
    }

    @Override // com.startburst.sdk.api.BaseOpusDecoder.PcmDataListener
    public final void onStereoData(int i3, int i10, byte[] bArr) {
    }
}
