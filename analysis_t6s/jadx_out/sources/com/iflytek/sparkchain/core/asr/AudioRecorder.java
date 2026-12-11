package com.iflytek.sparkchain.core.asr;

import android.media.AudioRecord;
import android.os.Process;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AudioRecorder {
    private static AudioRecorder mInstance;
    private final String TAG;
    private int audioFormat;
    private int bufferSize;
    private AudioDataCallback callback;
    private int channels;
    private AtomicBoolean isStart;
    private AudioRecord mRecorder;
    private String path;
    Runnable recordRunnable;
    private Thread recordThread;
    private int sampleRateInHz;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface AudioDataCallback {
        void onAudioData(byte[] bArr, int i3);

        void onAudioVolume(double d10, int i3);
    }

    public AudioRecorder() {
        this(16000, 2, 16);
    }

    public static AudioRecorder getInstance() {
        if (mInstance == null) {
            synchronized (AudioRecorder.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new AudioRecorder();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    private void startThread() {
        destroyThread();
        this.isStart.set(true);
        StringBuilder sb2 = new StringBuilder("recordThread：");
        sb2.append(this.recordThread == null);
        Log.i("AudioRecorder", sb2.toString());
        if (this.recordThread == null) {
            Thread thread = new Thread(this.recordRunnable);
            this.recordThread = thread;
            thread.start();
        }
    }

    public void destroyThread() {
        synchronized (this) {
            try {
                try {
                    try {
                        this.isStart.set(false);
                        Thread thread = this.recordThread;
                        if (thread != null) {
                            try {
                                if (thread.isAlive()) {
                                    try {
                                        this.recordThread.interrupt();
                                        this.recordThread.join();
                                    } catch (Exception e10) {
                                        e10.printStackTrace();
                                    }
                                    this.recordThread = null;
                                }
                            } catch (Throwable th) {
                                this.recordThread = null;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                this.recordThread = null;
            } catch (Throwable th3) {
                this.recordThread = null;
                throw th3;
            }
        }
    }

    public void registerCallBack(AudioDataCallback audioDataCallback) {
        this.callback = audioDataCallback;
    }

    public void startRecord() {
        try {
            startThread();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void stopRecord() {
        destroyThread();
        synchronized (this) {
            try {
                try {
                    try {
                        if (this.callback != null) {
                            this.callback = null;
                        }
                        AudioRecord audioRecord = this.mRecorder;
                        if (audioRecord != null) {
                            if (audioRecord.getState() == 1) {
                                this.mRecorder.stop();
                            }
                            AudioRecord audioRecord2 = this.mRecorder;
                            if (audioRecord2 != null) {
                                audioRecord2.release();
                            }
                            this.mRecorder = null;
                        }
                        if (mInstance != null) {
                            mInstance = null;
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    mInstance = null;
                } catch (Throwable th) {
                    mInstance = null;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void writeDataToFile(String str, byte[] bArr, boolean z10) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                file.createNewFile();
            }
            FileChannel channel = new FileOutputStream(str, z10).getChannel();
            channel.write(ByteBuffer.wrap(bArr));
            channel.force(true);
            channel.close();
        } catch (FileNotFoundException e10) {
            e10.printStackTrace();
        } catch (IOException e11) {
            Log.e("AudioRecorder", "writeFile:" + e11.toString());
        }
    }

    public AudioRecorder(int i3, int i10, int i11) {
        this.TAG = "AudioRecorder";
        this.sampleRateInHz = 16000;
        this.audioFormat = 2;
        this.channels = 16;
        this.isStart = new AtomicBoolean();
        this.path = "/sdcard/iflytek/audio.wav";
        this.recordRunnable = new Runnable() { // from class: com.iflytek.sparkchain.core.asr.AudioRecorder.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        if (AudioRecorder.this.mRecorder != null) {
                            Process.setThreadPriority(-19);
                            byte[] bArr = new byte[AudioRecorder.this.bufferSize];
                            if (AudioRecorder.this.mRecorder.getState() != 1) {
                                AudioRecorder.this.stopRecord();
                                if (AudioRecorder.this.mRecorder != null) {
                                    AudioRecorder.this.mRecorder.stop();
                                    AudioRecorder.this.mRecorder.release();
                                    AudioRecorder.this.mRecorder = null;
                                    return;
                                }
                                return;
                            }
                            AudioRecorder.this.mRecorder.startRecording();
                            while (AudioRecorder.this.isStart.get()) {
                                synchronized (this) {
                                    try {
                                        if (AudioRecorder.this.mRecorder != null) {
                                            int i12 = AudioRecorder.this.mRecorder.read(bArr, 0, AudioRecorder.this.bufferSize);
                                            if (i12 != -3 && i12 != -2) {
                                                if (i12 != 0 && i12 != -1 && AudioRecorder.this.isStart.get()) {
                                                    int i13 = i12 / 2;
                                                    double d10 = 0.0d;
                                                    for (int i14 = 0; i14 < i12; i14 += 2) {
                                                        double d11 = (short) ((bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8));
                                                        d10 += d11 * d11;
                                                    }
                                                    double dSqrt = Math.sqrt(d10 / ((double) i13));
                                                    double dLog10 = dSqrt > 1.0E-10d ? Math.log10(dSqrt / 32767.0d) * 20.0d : -120.0d;
                                                    AudioRecorder.this.callback.onAudioVolume(dLog10, dLog10 > -60.0d ? (int) Math.min(9.0d, Math.max(0.0d, ((60.0d + dLog10) * 9.0d) / 40.0d)) : 0);
                                                    AudioRecorder.this.callback.onAudioData(bArr, i12);
                                                }
                                            }
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        }
                        if (AudioRecorder.this.mRecorder == null) {
                            return;
                        }
                    } catch (Exception e10) {
                        Log.w("AudioRecorder", "录音异常:" + e10.toString());
                        e10.printStackTrace();
                        if (AudioRecorder.this.mRecorder == null) {
                            return;
                        }
                    }
                    AudioRecorder.this.mRecorder.stop();
                    AudioRecorder.this.mRecorder.release();
                    AudioRecorder.this.mRecorder = null;
                } catch (Throwable th2) {
                    if (AudioRecorder.this.mRecorder != null) {
                        AudioRecorder.this.mRecorder.stop();
                        AudioRecorder.this.mRecorder.release();
                        AudioRecorder.this.mRecorder = null;
                    }
                    throw th2;
                }
            }
        };
        this.sampleRateInHz = i3;
        this.audioFormat = i10;
        this.channels = i11;
        this.bufferSize = AudioRecord.getMinBufferSize(i3, i11, i10);
        this.mRecorder = new AudioRecord(1, i3, i11, i10, this.bufferSize);
    }
}
