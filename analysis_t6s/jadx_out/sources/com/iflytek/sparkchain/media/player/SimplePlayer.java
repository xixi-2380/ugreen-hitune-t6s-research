package com.iflytek.sparkchain.media.player;

import android.media.AudioTrack;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SimplePlayer {
    private static final int MIN_SLEEP = 5;
    public static final int STATE_MSG_ID = 16;
    private static final String TAG = "AudioPlayer";
    private c listener;
    private a mAudioParam;
    private AudioTrack mAudioTrack;
    private byte[] mData;
    private PlayAudioThread mPlayAudioThread;
    private PlayerListener oldListener;
    private boolean mBReady = false;
    private Object mSyncObj = this;
    private boolean mThreadExitFlag = false;
    private int mPrimePlaySize = 0;
    private int mPlayOffset = 0;
    private int mPlayState = 0;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class PlayAudioThread extends Thread {
        private PlayAudioThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                try {
                    SimplePlayer.this.oldListener.onStart();
                    synchronized (SimplePlayer.this.mSyncObj) {
                        try {
                            if (SimplePlayer.this.mPlayState != 0 && SimplePlayer.this.mPlayState != 3) {
                                SimplePlayer.this.mPlayState = 2;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    while (true) {
                        if (SimplePlayer.this.mThreadExitFlag) {
                            SimplePlayer.this.oldListener.onStop();
                            break;
                        }
                        if (SimplePlayer.this.mPlayState == 3) {
                            SimplePlayer.this.oldListener.onPause();
                            SimplePlayer.this.mAudioTrack.pause();
                        } else if (SimplePlayer.this.mPlayState == 2) {
                            SimplePlayer.this.mAudioTrack.play();
                        }
                        SimplePlayer.this.mAudioTrack.write(SimplePlayer.this.mData, SimplePlayer.this.mPlayOffset, SimplePlayer.this.mPrimePlaySize);
                        SimplePlayer simplePlayer = SimplePlayer.this;
                        SimplePlayer.access$712(simplePlayer, simplePlayer.mPrimePlaySize);
                        if (SimplePlayer.this.mPlayOffset >= SimplePlayer.this.mData.length) {
                            SimplePlayer.this.onPlayComplete();
                            break;
                        }
                    }
                    synchronized (SimplePlayer.this.mSyncObj) {
                        SimplePlayer.this.mPlayState = 1;
                    }
                    if (SimplePlayer.this.mAudioTrack == null) {
                        return;
                    }
                } catch (Throwable th2) {
                    synchronized (SimplePlayer.this.mSyncObj) {
                        SimplePlayer.this.mPlayState = 1;
                        if (SimplePlayer.this.mAudioTrack != null) {
                            SimplePlayer.this.mAudioTrack.release();
                            SimplePlayer.this.mAudioTrack = null;
                        }
                        throw th2;
                    }
                }
            } catch (Exception e10) {
                Log.e(SimplePlayer.TAG, "play media failed:" + e10);
                synchronized (SimplePlayer.this.mSyncObj) {
                    SimplePlayer.this.mPlayState = 1;
                    if (SimplePlayer.this.mAudioTrack == null) {
                        return;
                    }
                }
            }
            SimplePlayer.this.mAudioTrack.release();
            SimplePlayer.this.mAudioTrack = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Deprecated
    public interface PlayerListener {
        void onCompleted();

        void onError(int i3);

        void onPause();

        void onStart();

        void onStop();
    }

    @Deprecated
    public SimplePlayer(PlayerListener playerListener) {
        this.oldListener = playerListener;
    }

    public static /* synthetic */ int access$712(SimplePlayer simplePlayer, int i3) {
        int i10 = simplePlayer.mPlayOffset + i3;
        simplePlayer.mPlayOffset = i10;
        return i10;
    }

    private void createAudioTrack() throws Exception {
        a aVar = this.mAudioParam;
        int minBufferSize = AudioTrack.getMinBufferSize(aVar.f22591a, aVar.f22592b, aVar.c);
        this.mPrimePlaySize = minBufferSize * 2;
        a aVar2 = this.mAudioParam;
        this.mAudioTrack = new AudioTrack(3, aVar2.f22591a, aVar2.f22592b, aVar2.c, minBufferSize, 1);
    }

    private void releaseAudioTrack() {
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack != null) {
            audioTrack.stop();
            this.mAudioTrack.release();
            this.mAudioTrack = null;
        }
    }

    private boolean setPlayState(int i3) {
        synchronized (this.mSyncObj) {
            this.mPlayState = i3;
        }
        return true;
    }

    private void startThread() {
        if (this.mPlayAudioThread == null) {
            this.mThreadExitFlag = false;
            PlayAudioThread playAudioThread = new PlayAudioThread();
            this.mPlayAudioThread = playAudioThread;
            playAudioThread.start();
        }
    }

    private void stopThread() {
        if (this.mPlayAudioThread != null) {
            this.mThreadExitFlag = true;
            this.mPlayAudioThread = null;
        }
    }

    public void onPlayComplete() {
        this.mPlayAudioThread = null;
        if (this.mPlayState != 3) {
            setPlayState(1);
            PlayerListener playerListener = this.oldListener;
            if (playerListener != null) {
                playerListener.onCompleted();
            }
        }
    }

    public boolean pause() {
        if (!this.mBReady) {
            return false;
        }
        if (this.mPlayState != 2) {
            return true;
        }
        setPlayState(3);
        stopThread();
        return true;
    }

    public boolean play() {
        if (!this.mBReady) {
            return false;
        }
        int i3 = this.mPlayState;
        if (i3 != 1) {
            if (i3 == 3) {
            }
            return true;
        }
        this.mPlayOffset = 0;
        setPlayState(2);
        startThread();
        return true;
    }

    public boolean prepare() {
        if (this.mData != null && this.mAudioParam != null) {
            if (this.mBReady) {
                return true;
            }
            try {
                createAudioTrack();
                this.mBReady = true;
                setPlayState(1);
                return true;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    public boolean release() {
        stop();
        releaseAudioTrack();
        this.mBReady = false;
        setPlayState(0);
        return true;
    }

    public boolean resume() {
        return true;
    }

    public void setAudioParam(a aVar) {
        this.mAudioParam = aVar;
    }

    public void setDataSource(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        this.mData = bArr;
    }

    public void setListener(PlayerListener playerListener) {
        this.oldListener = playerListener;
    }

    public boolean stop() {
        if (!this.mBReady) {
            return false;
        }
        setPlayState(1);
        stopThread();
        return true;
    }

    @Deprecated
    public SimplePlayer(PlayerListener playerListener, a aVar) {
        this.oldListener = playerListener;
        setAudioParam(aVar);
    }

    public void setListener(c cVar) {
        this.listener = cVar;
    }

    public SimplePlayer(c cVar) {
        setListener(cVar);
    }

    public SimplePlayer(c cVar, a aVar) {
        setListener(cVar);
        setAudioParam(aVar);
    }
}
