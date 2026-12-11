package P5;

import android.hardware.Camera;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f4040b;
    public final /* synthetic */ org.bouncycastle.jcajce.util.a c;

    public /* synthetic */ d(f fVar, org.bouncycastle.jcajce.util.a aVar, int i3) {
        this.f4039a = i3;
        this.f4040b = fVar;
        this.c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f4039a;
        org.bouncycastle.jcajce.util.a aVar = this.c;
        f fVar = this.f4040b;
        switch (i3) {
            case 0:
                if (!fVar.f4048f) {
                    Log.d("f", "Camera is closed, not requesting preview");
                } else {
                    fVar.f4044a.f(new d(fVar, aVar, 1));
                }
                break;
            default:
                h hVar = fVar.c;
                Camera camera = hVar.f4056a;
                if (camera != null && hVar.f4059e) {
                    g gVar = hVar.f4064l;
                    gVar.f4053a = aVar;
                    camera.setOneShotPreviewCallback(gVar);
                    break;
                }
                break;
        }
    }
}
