package com.startburst.sdk.resp;

import android.content.Context;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.startburst.sdk.req.WsAsrReq;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class AudioPlayer {
    private Handler audioHandler;
    private AudioLooperThread audioLooperThread;
    private AudioPlayStateChangeListener audioPlayStateChangeListener;
    private AudioTrack audioTrack;
    private int bufferSize;
    private Context context;
    private final int MSG_PLAY = 101;
    private final int MSG_PLAY_OVER = 102;
    private String TAG = "AudioPlayer";
    private List<byte[]> playList = new ArrayList();
    private boolean isPlaying = false;
    private Queue<byte[]> queueMsg = new ConcurrentLinkedQueue();
    private final Object lock = new Object();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class AudioLooperThread extends Thread {
        private AudioLooperThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            Looper.prepare();
            AudioPlayer.this.audioHandler = new Handler() { // from class: com.startburst.sdk.resp.AudioPlayer.AudioLooperThread.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    super.handleMessage(message);
                    int i3 = message.what;
                    if (i3 != 101) {
                        if (i3 != 102) {
                            return;
                        }
                        AudioPlayer.this.isPlaying = false;
                        Log.i(AudioPlayer.this.TAG, "MSG_PLAY_OVER");
                        if (AudioPlayer.this.audioPlayStateChangeListener != null) {
                            AudioPlayer.this.audioPlayStateChangeListener.onStateChange(AudioPlayer.this.isPlaying);
                            return;
                        }
                        return;
                    }
                    synchronized (AudioPlayer.this.lock) {
                        try {
                            AudioPlayer.this.audioHandler.removeMessages(102);
                            Log.i(AudioPlayer.this.TAG, "play---111---");
                            byte[] bArr = (byte[]) AudioPlayer.this.queueMsg.poll();
                            if (bArr == null) {
                                Log.i(AudioPlayer.this.TAG, "play data == null");
                                AudioPlayer.this.audioHandler.sendEmptyMessageDelayed(102, 1000L);
                                return;
                            }
                            if (AudioPlayer.this.audioTrack != null && AudioPlayer.this.isPlaying) {
                                AudioPlayer.this.audioTrack.play();
                                int length = bArr.length;
                                while (length > 0 && AudioPlayer.this.audioTrack != null && AudioPlayer.this.isPlaying) {
                                    try {
                                        length -= AudioPlayer.this.audioTrack.write(bArr, 0, length);
                                    } catch (Exception e10) {
                                        Log.e(AudioPlayer.this.TAG, "play---Exception---" + e10.getMessage());
                                    }
                                }
                                Log.i(AudioPlayer.this.TAG, "play---end---");
                            }
                            AudioPlayer.this.audioHandler.sendEmptyMessage(101);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            };
            Looper.loop();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface AudioPlayStateChangeListener {
        void onStateChange(boolean z10);
    }

    public AudioPlayer(int i3, int i10, int i11) {
        this.bufferSize = AudioTrack.getMinBufferSize(i3, i10, i11);
        this.audioTrack = new AudioTrack(3, i3, i10, i11, this.bufferSize, 1);
    }

    private void init(Context context) {
        this.bufferSize = AudioTrack.getMinBufferSize(16000, 12, 3);
        AudioTrack audioTrack = new AudioTrack(3, 16000, 4, 2, this.bufferSize, 1);
        this.audioTrack = audioTrack;
        audioTrack.setPositionNotificationPeriod(this.bufferSize);
        AudioLooperThread audioLooperThread = new AudioLooperThread();
        this.audioLooperThread = audioLooperThread;
        audioLooperThread.start();
    }

    public boolean isPlaying() {
        AudioTrack audioTrack = this.audioTrack;
        return audioTrack != null && audioTrack.getState() == 3;
    }

    public void play(byte[] bArr) {
        if (this.audioTrack == null) {
            init(this.context);
        }
        this.queueMsg.add(bArr);
        if (!this.isPlaying) {
            this.isPlaying = true;
            AudioPlayStateChangeListener audioPlayStateChangeListener = this.audioPlayStateChangeListener;
            if (audioPlayStateChangeListener != null) {
                audioPlayStateChangeListener.onStateChange(true);
            }
        }
        this.audioHandler.sendEmptyMessage(101);
    }

    public void setAudioPlayStateChangeListener(AudioPlayStateChangeListener audioPlayStateChangeListener) {
        this.audioPlayStateChangeListener = audioPlayStateChangeListener;
    }

    public void stop() {
        Log.d(this.TAG, WsAsrReq.TYPE_STOP);
        this.isPlaying = false;
        this.queueMsg.clear();
        this.audioHandler.removeMessages(101);
        this.audioHandler.removeMessages(102);
        this.isPlaying = false;
        new Thread() { // from class: com.startburst.sdk.resp.AudioPlayer.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                if (AudioPlayer.this.audioPlayStateChangeListener != null) {
                    AudioPlayer.this.audioPlayStateChangeListener.onStateChange(AudioPlayer.this.isPlaying);
                }
            }
        }.start();
        AudioTrack audioTrack = this.audioTrack;
        if (audioTrack != null) {
            audioTrack.stop();
        }
        synchronized (this.lock) {
            try {
                AudioTrack audioTrack2 = this.audioTrack;
                if (audioTrack2 != null) {
                    audioTrack2.release();
                    this.audioTrack = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public AudioPlayer(Context context) {
        this.context = context.getApplicationContext();
        init(context);
    }
}
