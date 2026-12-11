package p256u8;

import Ne.b;
import Ne.d;
import Ob.g;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f37829b = new f(0);
    public static final f c = new f(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f37830d = new f(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f37831e = new f(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f37832f = new f(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f37833g = new f(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f37834h = new f(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f37835i = new f(7);
    public static final f j = new f(8);
    public static final f k = new f(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37836a;

    public /* synthetic */ f(int i3) {
        this.f37836a = i3;
    }

    @Override // Ob.g
    public final void accept(Object obj) {
        switch (this.f37836a) {
            case 0:
                Throwable error = (Throwable) obj;
                h.g(error, "error");
                b bVar = d.f3853a;
                bVar.o("SpeechAigcFeature");
                bVar.n(error, "sendGenerateImageResult(0x00) error", new Object[0]);
                break;
            case 1:
                Throwable it = (Throwable) obj;
                h.g(it, "it");
                b bVar2 = d.f3853a;
                bVar2.o("SpeechAigcFeature");
                bVar2.n(it, "sendGenerateImageResult fail", new Object[0]);
                break;
            case 2:
                Throwable error2 = (Throwable) obj;
                h.g(error2, "error");
                b bVar3 = d.f3853a;
                bVar3.o("SpeechAigcFeature");
                bVar3.n(error2, "sendChatTextAnswer failed", new Object[0]);
                break;
            case 3:
                Throwable error3 = (Throwable) obj;
                h.g(error3, "error");
                b bVar4 = d.f3853a;
                bVar4.o("SpeechAigcFeature");
                bVar4.n(error3, "sendChatTextQuestion failed", new Object[0]);
                break;
            case 4:
                h.g((Throwable) obj, "it");
                break;
            case 5:
                Throwable error4 = (Throwable) obj;
                h.g(error4, "error");
                b bVar5 = d.f3853a;
                bVar5.o("SpeechAigcFeature");
                bVar5.n(error4, "startOta error", new Object[0]);
                break;
            case 6:
                Throwable e10 = (Throwable) obj;
                h.g(e10, "e");
                b bVar6 = d.f3853a;
                bVar6.o("SpeechAigcFeature");
                bVar6.n(e10, "observerResult onError", new Object[0]);
                break;
            case 7:
                Throwable it2 = (Throwable) obj;
                h.g(it2, "it");
                b bVar7 = d.f3853a;
                bVar7.o("SpeechAigcFeature");
                bVar7.c(it2, "startOpusTransfer error", new Object[0]);
                break;
            case 8:
                Throwable it3 = (Throwable) obj;
                h.g(it3, "it");
                b bVar8 = d.f3853a;
                bVar8.o("SpeechAigcFeature");
                bVar8.c(it3, "startOpusTransfer subscribe error", new Object[0]);
                break;
            default:
                h.g((Throwable) obj, "it");
                break;
        }
    }
}
