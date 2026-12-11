package D4;

import C4.G;
import D4.h;
import D4.i;
import android.media.MediaCodec;
import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.common.reflect.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f845b;

    public h(i iVar, final x xVar) {
        this.f845b = iVar;
        Handler handlerI = G.i(this);
        this.f844a = handlerI;
        ((MediaCodec) xVar.f22065b).setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener(xVar, this) { // from class: c4.k

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ h f14061a;

            {
                this.f14061a = this;
            }

            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                h hVar = this.f14061a;
                Handler handler = hVar.f844a;
                if (G.f575a < 30) {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    return;
                }
                i iVar2 = hVar.f845b;
                if (hVar != iVar2.m2) {
                    return;
                }
                if (j == Long.MAX_VALUE) {
                    iVar2.f14019b1 = true;
                    return;
                }
                try {
                    iVar2.m0(j);
                    iVar2.u0();
                    iVar2.f14029k1.getClass();
                    iVar2.t0();
                    iVar2.W(j);
                } catch (ExoPlaybackException e10) {
                    iVar2.f14027i1 = e10;
                }
            }
        }, handlerI);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i3 = message.arg1;
        int i10 = message.arg2;
        int i11 = G.f575a;
        long j = ((((long) i3) & 4294967295L) << 32) | (4294967295L & ((long) i10));
        i iVar = this.f845b;
        if (this == iVar.m2) {
            if (j == Long.MAX_VALUE) {
                iVar.f14019b1 = true;
            } else {
                try {
                    iVar.m0(j);
                    iVar.u0();
                    iVar.f14029k1.getClass();
                    iVar.t0();
                    iVar.W(j);
                } catch (ExoPlaybackException e10) {
                    iVar.f14027i1 = e10;
                }
            }
        }
        return true;
    }
}
