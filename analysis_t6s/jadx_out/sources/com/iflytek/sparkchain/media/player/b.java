package com.iflytek.sparkchain.media.player;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.iflytek.sparkchain.core.media.player.PcmPlayer;
import com.iflytek.sparkchain.media.speech.SpeechError;
import com.iflytek.sparkchain.utils.FuncAdapter;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.iflytek.sparkchain.utils.log.LogUtil;
import com.yalantis.ucrop.view.CropImageView;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static final int BUFFERING = 1;
    public static final int INIT = 0;
    private static final int MIN_SLEEP = 5;
    private static final int MSG_ERROR = 0;
    private static final int MSG_PAUSE = 1;
    private static final int MSG_PERCENT = 3;
    private static final int MSG_RESUME = 2;
    private static final int MSG_STOPED = 4;
    public static final int PAUSED = 3;
    public static final int PLAYING = 2;
    public static final int STOPED = 4;
    private static final String TAG = "PcmPlayer";
    private final int BYTES_OF_PER_SAMPLE;
    private final int FADE_PERIOD;
    private final int FADE_TIME;
    private final float MAX_VOL;
    private final float MIN_VOL;
    private final float PER;
    AudioManager.OnAudioFocusChangeListener afChangeListener;
    private AtomicBoolean isExist;
    private com.iflytek.sparkchain.media.player.c listener;
    private boolean mAudioFocus;
    private Object mAudioLock;
    private AudioTrack mAudioTrack;
    private com.iflytek.sparkchain.media.record.a mBuffer;
    private int mBufferSize;
    private boolean mBufferingFadingEnable;
    private boolean mChangeListenerFlag;
    private Context mContext;
    private int mCurEndPos;
    private float mCurFadingPeriod;
    private float mCurVol;
    Condition mEndCondition;
    ReentrantLock mEndLock;
    private boolean mFading;
    private boolean mFadingEnable;
    private int mFadingSize;
    private int mPerPlaySize;
    private volatile int mPlaytate;
    private boolean mRequestFocus;
    private int mStreamType;
    private Object mSyncObj;
    private float mTargetVol;
    private d mThread;
    private Handler mUihandler;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements AudioManager.OnAudioFocusChangeListener {
        public a() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i3) {
            if (i3 == -2 || i3 == -3 || i3 == -1) {
                LogUtil.d(b.TAG, "pause start");
                if (b.this.pause()) {
                    LogUtil.d(b.TAG, "pause success");
                    b.this.mChangeListenerFlag = true;
                    b.this.onPause();
                    return;
                }
                return;
            }
            if (i3 == 1) {
                LogUtil.d(b.TAG, "resume start");
                if (b.this.mChangeListenerFlag) {
                    b.this.mChangeListenerFlag = false;
                    if (b.this.resume()) {
                        LogUtil.d(b.TAG, "resume success");
                        b.this.onResume();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.iflytek.sparkchain.media.player.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class HandlerC0114b extends Handler {
        public HandlerC0114b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 0) {
                b.this.onError((SpeechError) message.obj);
                return;
            }
            if (i3 == 1) {
                b.this.onPause();
                return;
            }
            if (i3 == 2) {
                b.this.onResume();
            } else if (i3 == 3) {
                b.this.onPercent(message.arg1, message.arg2);
            } else {
                if (i3 != 4) {
                    return;
                }
                b.this.onStop();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class c implements com.iflytek.sparkchain.media.player.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PcmPlayer.PcmPlayerListener f22595a;

        public c(PcmPlayer.PcmPlayerListener pcmPlayerListener) {
            this.f22595a = pcmPlayerListener;
        }

        @Override // com.iflytek.sparkchain.media.player.c
        public void onError(SpeechError speechError) {
            this.f22595a.onError((com.iflytek.sparkchain.core.media.speech.SpeechError) speechError);
        }

        @Override // com.iflytek.sparkchain.media.player.c
        public void onPause() {
            this.f22595a.onPaused();
        }

        @Override // com.iflytek.sparkchain.media.player.c
        public void onPercent(int i3, int i10, int i11) {
            this.f22595a.onPercent(i3, i10, i11);
        }

        @Override // com.iflytek.sparkchain.media.player.c
        public void onResume() {
            this.f22595a.onResume();
        }

        @Override // com.iflytek.sparkchain.media.player.c
        public void onStop() {
            this.f22595a.onStoped();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class d extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f22597a;

        private d() {
            this.f22597a = b.this.mStreamType;
        }

        public int a() {
            return this.f22597a;
        }

        /* JADX WARN: Code duplicated, block: B:140:0x038f  */
        /* JADX WARN: Undo finally extract visitor
        java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
        	at jadx.core.utils.Pair.hashCode(Pair.java:35)
        	at java.base/java.util.HashMap.hash(HashMap.java:338)
        	at java.base/java.util.HashMap.getNode(HashMap.java:568)
        	at java.base/java.util.HashMap.containsKey(HashMap.java:594)
        	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
        	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
        	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
        	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
        	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
        	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
         */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                try {
                    LogUtil.d(b.TAG, "start player");
                    LogUtil.d(b.TAG, "mAudioFocus= " + b.this.mAudioFocus);
                    if (b.this.mAudioFocus) {
                        FuncAdapter.Lock(b.this.mContext, Boolean.valueOf(b.this.mRequestFocus), b.this.afChangeListener);
                    } else {
                        FuncAdapter.Lock(b.this.mContext, Boolean.valueOf(b.this.mRequestFocus), null);
                    }
                    b.this.mBuffer.beginRead();
                    synchronized (b.this.mSyncObj) {
                        try {
                            if (b.this.mPlaytate != 4 && b.this.mPlaytate != 3) {
                                b.this.mPlaytate = 2;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    b.this.startFadeIn();
                    while (!b.this.isExist.get()) {
                        b.this.prepAudioPlayer();
                        if (b.this.mPlaytate == 2 || b.this.mPlaytate == 1 || b.this.mFading) {
                            if (b.this.mBuffer.playAble()) {
                                if (b.this.setState(1, 2)) {
                                    Message.obtain(b.this.mUihandler, 2).sendToTarget();
                                    LogUtil.d("BUFFERING to PLAYING  fading ");
                                    b.this.startFadeIn();
                                }
                                int playPercent = b.this.mBuffer.getPlayPercent();
                                com.iflytek.sparkchain.media.record.a.C0115a palyAudioInfo = b.this.mBuffer.getPalyAudioInfo();
                                if (palyAudioInfo != null) {
                                    b.this.mCurEndPos = palyAudioInfo.f22600a;
                                    Message.obtain(b.this.mUihandler, 3, playPercent, palyAudioInfo.f22602d).sendToTarget();
                                }
                                if (b.this.mAudioTrack.getPlayState() != 3) {
                                    b.this.mAudioTrack.play();
                                }
                                if (b.this.mBufferingFadingEnable) {
                                    if (!b.this.mBuffer.isBufferingFinished() && !b.this.mBuffer.hasMoreBuffer(b.this.mFadingSize) && Math.abs(b.this.mTargetVol - CropImageView.DEFAULT_ASPECT_RATIO) >= 0.1f) {
                                        LogUtil.d("no more size  fading ");
                                        b.this.startFadeOut();
                                    } else if (2 == b.this.mPlaytate && ((b.this.mBuffer.isBufferingFinished() || b.this.mBuffer.hasMoreBuffer(b.this.mFadingSize)) && Math.abs(b.this.mTargetVol - 1.0f) >= 0.1f)) {
                                        LogUtil.d("has buffer  fading ");
                                        b.this.startFadeIn();
                                    }
                                }
                                if (b.this.mFading) {
                                    b.this.fading();
                                }
                                b.this.mBuffer.writeTrack(b.this.mAudioTrack, b.this.mPerPlaySize);
                            } else {
                                if (b.this.mBuffer.isOver()) {
                                    LogUtil.d("play stoped");
                                    int playbackHeadPosition = b.this.mAudioTrack.getPlaybackHeadPosition();
                                    int totalSize = (int) (b.this.mBuffer.getTotalSize() / 2);
                                    if (totalSize > playbackHeadPosition && b.this.mEndLock.tryLock()) {
                                        b.this.mAudioTrack.setNotificationMarkerPosition(totalSize);
                                        LogUtil.i("PcmPlayer setNotificationMarkerPosition");
                                        b.this.mAudioTrack.setPlaybackPositionUpdateListener(new a());
                                        try {
                                            try {
                                                b.this.mEndCondition.await(1000L, TimeUnit.MILLISECONDS);
                                            } catch (InterruptedException e10) {
                                                LogUtil.i("pcmplayer interrupted");
                                                e10.printStackTrace();
                                            }
                                            b.this.mEndLock.unlock();
                                        } catch (Throwable th2) {
                                            b.this.mEndLock.unlock();
                                            throw th2;
                                        }
                                    }
                                    synchronized (b.this.mSyncObj) {
                                        try {
                                            LogUtil.i("pcmplayer isover stop:" + b.this.mPlaytate);
                                            if (b.this.mPlaytate != 4) {
                                                b.this.mPlaytate = 4;
                                                Message.obtain(b.this.mUihandler, 4).sendToTarget();
                                            }
                                            b.this.mFading = false;
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                    break;
                                }
                                if (b.this.mFading) {
                                    b.this.mFading = false;
                                } else {
                                    if (b.this.setState(2, 1)) {
                                        LogUtil.d("play onpaused!");
                                        Message.obtain(b.this.mUihandler, 1).sendToTarget();
                                    }
                                    Thread.sleep(5L);
                                }
                            }
                        } else if (b.this.mPlaytate == 3) {
                            if (2 != b.this.mAudioTrack.getPlayState()) {
                                b.this.mAudioTrack.pause();
                                LogUtil.d("pause done");
                                Message.obtain(b.this.mUihandler, 1).sendToTarget();
                                if (b.this.mFading) {
                                    b.this.setSilence();
                                }
                            }
                            Thread.sleep(5L);
                        } else if (4 == b.this.mPlaytate) {
                            b.this.setSilence();
                            break;
                        }
                        b.this.mThread = null;
                        LogUtil.d(b.TAG, "player stopped");
                    }
                    if (b.this.mAudioTrack != null) {
                        b.this.mAudioTrack.stop();
                    }
                    synchronized (b.this.mSyncObj) {
                        try {
                            b.this.mPlaytate = 4;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    if (b.this.mAudioTrack != null) {
                        b.this.mAudioTrack.release();
                        b.this.mAudioTrack = null;
                    }
                    if (b.this.mAudioFocus) {
                        FuncAdapter.UnLock(b.this.mContext, Boolean.valueOf(b.this.mRequestFocus), b.this.afChangeListener);
                    } else {
                        FuncAdapter.UnLock(b.this.mContext, Boolean.valueOf(b.this.mRequestFocus), null);
                    }
                } catch (Throwable th5) {
                    synchronized (b.this.mSyncObj) {
                        try {
                            b.this.mPlaytate = 4;
                            if (b.this.mAudioTrack != null) {
                                b.this.mAudioTrack.release();
                                b.this.mAudioTrack = null;
                            }
                            if (b.this.mAudioFocus) {
                                FuncAdapter.UnLock(b.this.mContext, Boolean.valueOf(b.this.mRequestFocus), b.this.afChangeListener);
                            } else {
                                FuncAdapter.UnLock(b.this.mContext, Boolean.valueOf(b.this.mRequestFocus), null);
                            }
                            b.this.mThread = null;
                            LogUtil.d(b.TAG, "player stopped");
                            throw th5;
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                }
            } catch (Exception e11) {
                LogUtil.e(e11);
                Message.obtain(b.this.mUihandler, 0, new SpeechError(ErrorCode.ERROR_PLAY_MEDIA)).sendToTarget();
                synchronized (b.this.mSyncObj) {
                    try {
                        b.this.mPlaytate = 4;
                        if (b.this.mAudioTrack != null) {
                            b.this.mAudioTrack.release();
                            b.this.mAudioTrack = null;
                        }
                        if (b.this.mAudioFocus) {
                            FuncAdapter.UnLock(b.this.mContext, Boolean.valueOf(b.this.mRequestFocus), b.this.afChangeListener);
                        }
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            }
            b.this.mThread = null;
            LogUtil.d(b.TAG, "player stopped");
        }

        public /* synthetic */ d(b bVar, a aVar) {
            this();
        }

        public void a(int i3) {
            this.f22597a = i3;
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public class a implements AudioTrack.OnPlaybackPositionUpdateListener {
            public a() {
            }

            @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
            public void onMarkerReached(AudioTrack audioTrack) {
                LogUtil.i("PcmPlayer onMarkerReached");
                b.this.mEndLock.lock();
                try {
                    b.this.mEndCondition.signalAll();
                } catch (Exception unused) {
                } finally {
                    b.this.mEndLock.unlock();
                }
            }

            @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
            public void onPeriodicNotification(AudioTrack audioTrack) {
            }
        }
    }

    public b(Context context) {
        this.mAudioTrack = null;
        this.mBuffer = null;
        this.mContext = null;
        this.mThread = null;
        this.listener = null;
        this.mPlaytate = 0;
        this.mAudioFocus = true;
        this.mStreamType = 3;
        this.mRequestFocus = false;
        this.mChangeListenerFlag = false;
        this.mAudioLock = new Object();
        this.mSyncObj = this;
        this.BYTES_OF_PER_SAMPLE = 2;
        this.FADE_TIME = 500;
        this.FADE_PERIOD = 50;
        this.mPerPlaySize = 1600;
        this.MAX_VOL = 1.0f;
        this.MIN_VOL = CropImageView.DEFAULT_ASPECT_RATIO;
        this.PER = 0.1f;
        this.mFadingSize = 16000;
        this.mCurVol = CropImageView.DEFAULT_ASPECT_RATIO;
        this.mTargetVol = 1.0f;
        this.mCurFadingPeriod = 0.1f;
        this.mFading = false;
        this.isExist = new AtomicBoolean(true);
        this.mBufferingFadingEnable = false;
        this.mFadingEnable = false;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.mEndLock = reentrantLock;
        this.mEndCondition = reentrantLock.newCondition();
        this.afChangeListener = new a();
        this.mCurEndPos = 0;
        this.mUihandler = new HandlerC0114b(Looper.getMainLooper());
        this.mContext = context;
    }

    private void createAudio() throws Exception {
        LogUtil.d(TAG, "createAudio start");
        int rate = this.mBuffer.getRate();
        this.mBufferSize = AudioTrack.getMinBufferSize(rate, 2, 2);
        int i3 = rate / 1000;
        this.mPerPlaySize = i3 * 100;
        this.mFadingSize = i3 * 1000;
        if (this.mAudioTrack != null) {
            release();
        }
        LogUtil.d(TAG, "createAudio || mStreamType = " + this.mStreamType + ", buffer size: " + this.mBufferSize);
        this.mAudioTrack = new AudioTrack(this.mStreamType, rate, 2, 2, this.mBufferSize * 2, 1);
        this.mBuffer.setAudioTrackBuffSize(this.mBufferSize * 2);
        int i10 = this.mBufferSize;
        if (i10 == -2 || i10 == -1) {
            throw new Exception();
        }
        LogUtil.d(TAG, "createAudio end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(SpeechError speechError) {
        com.iflytek.sparkchain.media.player.c cVar = this.listener;
        if (cVar != null) {
            cVar.onError(speechError);
            this.listener = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPause() {
        com.iflytek.sparkchain.media.player.c cVar = this.listener;
        if (cVar != null) {
            cVar.onPause();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPercent(int i3, int i10) {
        if (this.listener == null || this.mPlaytate == 4) {
            return;
        }
        this.listener.onPercent(i3, i10, this.mCurEndPos);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onResume() {
        com.iflytek.sparkchain.media.player.c cVar = this.listener;
        if (cVar != null) {
            cVar.onResume();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onStop() {
        com.iflytek.sparkchain.media.player.c cVar = this.listener;
        if (cVar != null) {
            cVar.onStop();
            this.listener = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void prepAudioPlayer() throws Exception {
        d dVar = this.mThread;
        if (this.mAudioTrack == null || !(dVar == null || dVar.a() == this.mStreamType)) {
            LogUtil.d(TAG, "prepAudioPlayer || audiotrack is null or stream type is change.");
            createAudio();
            if (dVar != null) {
                dVar.a(this.mStreamType);
            }
        }
    }

    public void fading() {
        if (!this.mFadingEnable) {
            this.mFading = false;
            return;
        }
        synchronized (this.mSyncObj) {
            try {
                if (Math.abs(this.mTargetVol - this.mCurVol) < 0.1f) {
                    this.mCurVol = this.mTargetVol;
                    this.mFading = false;
                    LogUtil.d("fading finish");
                } else {
                    this.mCurVol += this.mCurFadingPeriod;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AudioTrack audioTrack = this.mAudioTrack;
        float f10 = this.mCurVol;
        audioTrack.setStereoVolume(f10, f10);
    }

    public int getState() {
        return this.mPlaytate;
    }

    public boolean pause() {
        if (this.mPlaytate == 4 || this.mPlaytate == 3) {
            return false;
        }
        LogUtil.d("pause start fade out");
        startFadeOut();
        this.mPlaytate = 3;
        return true;
    }

    public boolean play(com.iflytek.sparkchain.media.record.a aVar) {
        boolean z10;
        LogUtil.d(TAG, "play mPlaytate= " + this.mPlaytate + ",mAudioFocus= " + this.mAudioFocus);
        synchronized (this.mSyncObj) {
            try {
                z10 = false;
                if (this.mPlaytate == 4 || this.mPlaytate == 0 || this.mPlaytate == 3 || this.mThread == null) {
                    if (this.mThread == null) {
                        this.mThread = new d(this, null);
                        this.mPlaytate = 0;
                    }
                    this.mBuffer = aVar;
                    this.isExist.set(false);
                    this.mThread.start();
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public boolean rePlay(com.iflytek.sparkchain.media.record.a aVar) {
        setState(0);
        return play(aVar);
    }

    public boolean reSetStatus() {
        setState(0);
        return true;
    }

    public void release() {
        synchronized (this.mAudioLock) {
            try {
                AudioTrack audioTrack = this.mAudioTrack;
                if (audioTrack != null) {
                    if (audioTrack.getPlayState() == 3) {
                        this.mAudioTrack.stop();
                    }
                    this.mAudioTrack.release();
                    this.mAudioTrack = null;
                }
                LogUtil.d(TAG, "mAudioTrack released");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean resume() {
        boolean state = setState(3, 2);
        FuncAdapter.Lock(this.mContext, Boolean.valueOf(this.mRequestFocus), this.afChangeListener);
        if (state) {
            LogUtil.d("resume start fade in");
            Message.obtain(this.mUihandler, 2).sendToTarget();
            startFadeIn();
        }
        return state;
    }

    public void setAudioFocus(boolean z10) {
        LogUtil.d(TAG, "setAudioFocus " + z10);
        this.mAudioFocus = z10;
    }

    public void setListener(PcmPlayer.PcmPlayerListener pcmPlayerListener) {
        setListener(new c(pcmPlayerListener));
    }

    public void setSilence() {
        LogUtil.d("fading set silence");
        synchronized (this.mSyncObj) {
            try {
                if (Math.abs(CropImageView.DEFAULT_ASPECT_RATIO - this.mTargetVol) < 0.1f) {
                    this.mCurVol = CropImageView.DEFAULT_ASPECT_RATIO;
                    this.mFading = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AudioTrack audioTrack = this.mAudioTrack;
        float f10 = this.mCurVol;
        audioTrack.setStereoVolume(f10, f10);
    }

    public void setState(int i3) {
        this.mPlaytate = i3;
    }

    public void setStreamType(int i3) {
        LogUtil.d(TAG, "setmStreamType || streamType = " + i3);
        this.mStreamType = i3;
    }

    public void startFadeIn() {
        if (this.mFadingEnable) {
            synchronized (this.mSyncObj) {
                LogUtil.d("start fade in");
                this.mFading = true;
                this.mTargetVol = 1.0f;
                this.mCurFadingPeriod = 0.1f;
            }
        }
    }

    public void startFadeOut() {
        if (this.mFadingEnable) {
            synchronized (this.mSyncObj) {
                LogUtil.d("start fade out");
                this.mFading = true;
                this.mTargetVol = CropImageView.DEFAULT_ASPECT_RATIO;
                this.mCurFadingPeriod = -0.1f;
            }
        }
    }

    public boolean stop() {
        if (4 != this.mPlaytate) {
            LogUtil.d("stop start fade out");
            startFadeOut();
        }
        synchronized (this.mSyncObj) {
            this.mPlaytate = 4;
        }
        return true;
    }

    public b(Context context, int i3, boolean z10, boolean z11, boolean z12) {
        this.mAudioTrack = null;
        this.mBuffer = null;
        this.mContext = null;
        this.mThread = null;
        this.listener = null;
        this.mPlaytate = 0;
        this.mAudioFocus = true;
        this.mStreamType = 3;
        this.mRequestFocus = false;
        this.mChangeListenerFlag = false;
        this.mAudioLock = new Object();
        this.mSyncObj = this;
        this.BYTES_OF_PER_SAMPLE = 2;
        this.FADE_TIME = 500;
        this.FADE_PERIOD = 50;
        this.mPerPlaySize = 1600;
        this.MAX_VOL = 1.0f;
        this.MIN_VOL = CropImageView.DEFAULT_ASPECT_RATIO;
        this.PER = 0.1f;
        this.mFadingSize = 16000;
        this.mCurVol = CropImageView.DEFAULT_ASPECT_RATIO;
        this.mTargetVol = 1.0f;
        this.mCurFadingPeriod = 0.1f;
        this.mFading = false;
        this.isExist = new AtomicBoolean(true);
        this.mBufferingFadingEnable = false;
        this.mFadingEnable = false;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.mEndLock = reentrantLock;
        this.mEndCondition = reentrantLock.newCondition();
        this.afChangeListener = new a();
        this.mCurEndPos = 0;
        this.mUihandler = new HandlerC0114b(Looper.getMainLooper());
        this.mContext = context;
        this.mStreamType = i3;
        this.mRequestFocus = z10;
        this.mFadingEnable = z11;
        this.mBufferingFadingEnable = z12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean setState(int i3, int i10) {
        boolean z10;
        synchronized (this.mSyncObj) {
            try {
                if (i3 == this.mPlaytate) {
                    this.mPlaytate = i10;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public void setListener(com.iflytek.sparkchain.media.player.c cVar) {
        this.listener = cVar;
    }
}
