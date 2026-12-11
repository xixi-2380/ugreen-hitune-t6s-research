package N3;

import C4.AbstractC0166a;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import com.google.android.exoplayer2.C1148q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class u extends AudioTrack$StreamEventCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f3656a;

    public u(v vVar) {
        this.f3656a = vVar;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i3) {
        C1148q c1148q;
        AbstractC0166a.i(audioTrack == this.f3656a.c.f3697r);
        w wVar = this.f3656a.c;
        org.bouncycastle.jcajce.util.a aVar = wVar.f3694o;
        if (aVar == null || !wVar.f3676R || (c1148q = ((y) aVar.f36565b).f3715P1) == null) {
            return;
        }
        c1148q.f20859a.f20913g.c(2);
    }

    public final void onTearDown(AudioTrack audioTrack) {
        C1148q c1148q;
        AbstractC0166a.i(audioTrack == this.f3656a.c.f3697r);
        w wVar = this.f3656a.c;
        org.bouncycastle.jcajce.util.a aVar = wVar.f3694o;
        if (aVar == null || !wVar.f3676R || (c1148q = ((y) aVar.f36565b).f3715P1) == null) {
            return;
        }
        c1148q.f20859a.f20913g.c(2);
    }
}
