package com.iflytek.sparkchain.media;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.iflytek.sparkchain.core.media.player.PcmPlayer;
import com.iflytek.sparkchain.media.player.b;
import com.iflytek.sparkchain.media.player.c;
import com.iflytek.sparkchain.media.record.a;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PcmPlayerHelper implements MediaPlayerHelper, PcmPlayerWriter {
    private Context mContext;
    private b mPlayer = null;
    private a mBuffer = null;
    private AtomicBoolean isInit = new AtomicBoolean(false);
    private AtomicInteger totalPercent = new AtomicInteger(100);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Holder {
        private static PcmPlayerHelper instance = new PcmPlayerHelper();

        private Holder() {
        }
    }

    private void doInitPlayer(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        if (this.mPlayer == null) {
            this.mPlayer = new b(applicationContext, 3, true, false, false);
        }
        this.isInit.set(true);
    }

    public static PcmPlayerHelper getInst() {
        return Holder.instance;
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void init(Context context, c cVar) {
        doInitPlayer(context);
        this.mPlayer.setListener(cVar);
    }

    @Deprecated
    public void initPlayer(Context context) {
        doInitPlayer(context);
    }

    public boolean isInit() {
        return this.isInit.get();
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public boolean isPlaying() {
        b bVar = this.mPlayer;
        return bVar != null && bVar.getState() == 2;
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void pause() {
        b bVar = this.mPlayer;
        if (bVar != null) {
            bVar.pause();
        }
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void play() {
        b bVar = this.mPlayer;
        if (bVar == null) {
            return;
        }
        if (bVar.getState() == 2 || this.mPlayer.getState() == 3) {
            this.mPlayer.stop();
            SystemClock.sleep(200L);
        }
        try {
            this.mPlayer.play(this.mBuffer);
        } catch (IllegalThreadStateException e10) {
            Log.w("AEE", "play:" + e10.toString());
        }
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void release() {
        this.mContext = null;
        b bVar = this.mPlayer;
        if (bVar != null) {
            bVar.stop();
            this.mPlayer.release();
        }
        this.mPlayer = null;
        this.mBuffer = null;
        this.isInit.set(false);
    }

    public void resetBuffer(int i3) {
        if (this.mPlayer == null) {
            return;
        }
        a aVar = this.mBuffer;
        if (aVar == null) {
            this.mBuffer = new a(this.mContext, 16000, i3 <= 0 ? 1 : i3, null, 100);
        } else {
            aVar.reset(this.mContext, 16000, i3 <= 0 ? 1 : i3, null, 100);
            this.mBuffer.deleteFile();
        }
    }

    public void resetPercent(int i3) {
        if (this.isInit.get()) {
            this.totalPercent.set(i3);
        }
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void resume() {
        b bVar = this.mPlayer;
        if (bVar != null) {
            bVar.resume();
        }
    }

    public void setLocalDataSize(int i3) {
        resetBuffer(1);
        this.mBuffer.setMaxFileSize(i3);
    }

    @Deprecated
    public synchronized int startPlay(PcmPlayer.PcmPlayerListener pcmPlayerListener) {
        b bVar = this.mPlayer;
        if (bVar == null) {
            return -1;
        }
        bVar.setListener(pcmPlayerListener);
        play();
        return 0;
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void stop() {
        b bVar = this.mPlayer;
        if (bVar != null) {
            bVar.stop();
        }
        resetBuffer(0);
    }

    public boolean write(ArrayList<byte[]> arrayList, int i3, int i10) {
        a aVar = this.mBuffer;
        if (aVar == null) {
            return false;
        }
        return aVar.writeStream(arrayList, this.totalPercent.get(), i3, i10);
    }

    @Override // com.iflytek.sparkchain.media.PcmPlayerWriter
    public boolean write(byte[] bArr, int i3, int i10) {
        if (this.mBuffer == null) {
            return false;
        }
        ArrayList<byte[]> arrayList = new ArrayList<>();
        arrayList.add(bArr);
        return this.mBuffer.writeStream(arrayList, this.totalPercent.get(), i3, i10);
    }
}
