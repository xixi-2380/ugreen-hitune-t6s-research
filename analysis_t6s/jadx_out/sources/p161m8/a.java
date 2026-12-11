package p161m8;

import Ne.b;
import Ne.d;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature$f$a;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature$f$b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Ob.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35896a;

    public /* synthetic */ a(int i3) {
        this.f35896a = i3;
    }

    @Override // Ob.a
    public final void run() {
        switch (this.f35896a) {
            case 0:
                b bVar = d.f3853a;
                bVar.o("Fc#ProtocolQueue");
                bVar.j("protocolRawChannel onCompleted", new Object[0]);
                break;
            case 1:
                b bVar2 = d.f3853a;
                bVar2.o("Fc#DfuManager");
                bVar2.e("sendPreOtaCommand success", new Object[0]);
                break;
            case 2:
                SpeechAigcFeature.startRecordAudio$lambda$0();
                break;
            case 3:
                SpeechAigcFeature.sendTextUseGenerateAigc$lambda$8$lambda$7();
                break;
            case 4:
                SpeechAigcFeature.startOta$lambda$4();
                break;
            case 5:
                SpeechAigcFeature.startOta$lambda$3();
                break;
            case 6:
                SpeechAigcFeature$f$a.a();
                break;
            case 7:
                SpeechAigcFeature$f$b.a();
                break;
            default:
                SpeechAigcFeature.s.a();
                break;
        }
    }
}
