package com.iflytek.sparkchain.media.record;

import android.content.Context;
import android.media.AudioTrack;
import android.os.MemoryFile;
import android.util.Log;
import androidx.compose.foundation.text.o;
import com.iflytek.sparkchain.utils.FileUtil;
import com.iflytek.sparkchain.utils.log.LogUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static final int DEF_PROC_SCALE = 100;
    private ArrayList<C0115a> mAudioInfo;
    private Context mContext;
    private String mLocal_save_path;
    private int mMaxFileSize;
    private volatile long mPercent;
    private int mProcScale;
    private int mRate;
    public volatile long mTotalSize;
    private final int DEF_BYTE = 2;
    private final int DEF_CHANNEL = 1;
    private final int DEF_RATE = 16000;
    private final int DEF_MIN_BUF_SEC = 60;
    private final int BLANK_BLOCK_MS = 500;
    private final int DEF_MIN_BUF_SIZE = 1920000;
    private MemoryFile memFile = null;
    private volatile int mReadOffset = 0;
    private C0115a mTempAudio = null;
    private String mFilepath = "";
    private byte[] mAudioBuf = null;
    private int mBufOffset = 0;
    private int mBufLen = 0;
    private final float MAX_PLAYABLE_PERCANT = 0.95f;
    private boolean mEndWithNull = true;
    private int audioTrackBuffSize = 0;

    /* JADX INFO: renamed from: com.iflytek.sparkchain.media.record.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class C0115a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f22601b;
        public long c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f22602d;

        public C0115a(long j, long j2, int i3, int i10) {
            this.f22601b = j;
            this.c = j2;
            this.f22602d = i3;
            this.f22600a = i10;
        }
    }

    public a(Context context, int i3, int i10, String str, int i11) {
        this.mMaxFileSize = 1920000;
        this.mAudioInfo = null;
        this.mContext = null;
        this.mRate = 16000;
        this.mPercent = 0L;
        this.mTotalSize = 0L;
        this.mLocal_save_path = null;
        this.mProcScale = 100;
        this.mContext = context;
        this.mPercent = 0L;
        this.mAudioInfo = new ArrayList<>();
        this.mTotalSize = 0L;
        this.mRate = i3;
        this.mLocal_save_path = str;
        this.mProcScale = i11;
        this.mMaxFileSize = (i3 * 2 * i10) + 1920000;
        StringBuilder sbP = D0.c.p(i10, "min audio seconds: ", ", max audio buf size: ");
        sbP.append(this.mMaxFileSize);
        LogUtil.d(sbP.toString());
    }

    private String genFileName() {
        StringBuilder sbW = o.w(FileUtil.getUserPath(this.mContext));
        sbW.append(System.currentTimeMillis());
        sbW.append("tts.pcm");
        return sbW.toString();
    }

    private void readAudio(int i3) throws IOException {
        if (this.mAudioBuf == null) {
            this.mAudioBuf = new byte[i3 * 10];
        }
        int length = this.mAudioBuf.length;
        int i10 = (int) (this.mTotalSize - ((long) this.mReadOffset));
        if (i10 < length) {
            length = i10;
        }
        this.memFile.readBytes(this.mAudioBuf, this.mReadOffset, 0, length);
        this.mReadOffset += length;
        this.mBufOffset = 0;
        this.mBufLen = length;
        LogUtil.d("readAudio leave, dataSize=" + length + ", bufLen=" + i10);
    }

    private void writeToFile(byte[] bArr) throws IOException {
        String str;
        String str2;
        if (bArr == null || bArr.length == 0) {
            return;
        }
        if (this.memFile == null) {
            this.mFilepath = genFileName();
            try {
                MemoryFile memoryFile = new MemoryFile(this.mFilepath, this.mMaxFileSize);
                this.memFile = memoryFile;
                memoryFile.allowPurging(false);
                this.memFile.writeBytes(bArr, 0, (int) this.mTotalSize, bArr.length);
                this.mTotalSize += (long) bArr.length;
                str = "mTotalSize : " + this.mTotalSize;
                str2 = "TAG";
            } catch (Exception e10) {
                str = "PcmBuffer:writeToFile:" + e10.toString();
                str2 = "AEE";
            }
        } else {
            this.memFile.writeBytes(bArr, 0, (int) this.mTotalSize, bArr.length);
            this.mTotalSize += (long) bArr.length;
            str = "mTotalSize : " + this.mTotalSize;
            str2 = "TAG";
        }
        Log.e(str2, str);
    }

    public void beginRead() throws IOException {
        this.mReadOffset = 0;
        this.mTempAudio = null;
        if (this.mAudioInfo.size() > 0) {
            this.mTempAudio = this.mAudioInfo.get(0);
        }
    }

    public void deleteFile() {
        LogUtil.d("deleteFile");
        try {
            MemoryFile memoryFile = this.memFile;
            if (memoryFile != null) {
                memoryFile.close();
                this.memFile = null;
            }
        } catch (Exception e10) {
            LogUtil.e(e10);
        }
    }

    public void finalize() throws Throwable {
        deleteFile();
        super.finalize();
    }

    public boolean getEndWithNull() {
        return this.mEndWithNull;
    }

    public int getMemFileLenth() {
        MemoryFile memoryFile = this.memFile;
        if (memoryFile != null) {
            return memoryFile.length();
        }
        return 0;
    }

    public C0115a getPalyAudioInfo() {
        if (this.mTempAudio == null) {
            return null;
        }
        long j = this.mReadOffset - (this.mBufLen - this.mBufOffset);
        C0115a c0115a = this.mTempAudio;
        if (j >= c0115a.f22601b && j <= c0115a.c) {
            return c0115a;
        }
        synchronized (this.mAudioInfo) {
            try {
                for (C0115a c0115a2 : this.mAudioInfo) {
                    this.mTempAudio = c0115a2;
                    if (j >= c0115a2.f22601b && j <= c0115a2.c) {
                        return c0115a2;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getPlayPercent() {
        if (this.mTotalSize <= 0) {
            return 0;
        }
        return (int) ((((long) (this.mReadOffset - (this.mBufLen - this.mBufOffset))) * this.mPercent) / this.mTotalSize);
    }

    public int getRate() {
        return this.mRate;
    }

    public long getTotalSize() {
        return this.mTotalSize;
    }

    public boolean hasMoreBuffer(int i3) {
        return ((long) i3) <= ((this.mTotalSize - ((long) this.mReadOffset)) + ((long) this.mBufLen)) - ((long) this.mBufOffset);
    }

    public boolean isBufferingFinished() {
        return ((long) this.mProcScale) == this.mPercent;
    }

    public boolean isOver() {
        return ((long) this.mProcScale) == this.mPercent && ((long) this.mReadOffset) >= this.mTotalSize && this.mBufOffset >= this.mBufLen;
    }

    public boolean playAble() {
        return ((long) this.mReadOffset) < this.mTotalSize || this.mBufOffset < this.mBufLen;
    }

    public boolean readyToPlay(int i3) {
        if (this.mPercent > this.mProcScale * 0.95f) {
            return true;
        }
        return this.mTotalSize / 32 >= ((long) i3) && 0 < this.mTotalSize;
    }

    public boolean renameToLocal(String str) {
        StringBuilder sbS = D0.c.s("save to local: format = ", str, " totalSize = ");
        sbS.append(this.mTotalSize);
        sbS.append(" maxSize=");
        sbS.append(this.mMaxFileSize);
        LogUtil.d(sbS.toString());
        if (FileUtil.saveFile(this.memFile, this.mTotalSize, this.mLocal_save_path)) {
            return FileUtil.formatPcm(str, this.mLocal_save_path, getRate());
        }
        return false;
    }

    public void reset(Context context, int i3, int i10, String str, int i11) {
        this.mContext = context;
        this.mPercent = 0L;
        this.mAudioInfo = new ArrayList<>();
        this.mTotalSize = 0L;
        this.mRate = i3;
        this.mLocal_save_path = str;
        this.mProcScale = i11;
        this.mReadOffset = 0;
        this.mBufOffset = 0;
        this.mBufLen = 0;
        this.mMaxFileSize = (this.mRate * 2 * i10) + 1920000;
        StringBuilder sbP = D0.c.p(i10, "min audio seconds: ", ", max audio buf size: ");
        sbP.append(this.mMaxFileSize);
        LogUtil.d(sbP.toString());
    }

    public void setAudioTrackBuffSize(int i3) {
        this.audioTrackBuffSize = i3;
    }

    public void setEndWithNull(boolean z10) {
        this.mEndWithNull = z10;
    }

    public void setMaxFileSize(int i3) {
        this.mMaxFileSize = i3;
    }

    public void setPercent(int i3) {
        if (i3 < 0 || i3 > this.mProcScale) {
            return;
        }
        this.mPercent = i3;
    }

    public void writeBuffer(ConcurrentLinkedQueue<byte[]> concurrentLinkedQueue) throws IOException {
        if (concurrentLinkedQueue == null) {
            return;
        }
        Iterator<byte[]> it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            writeToFile(it.next());
        }
    }

    public boolean writeStream(ArrayList<byte[]> arrayList, int i3, int i10, int i11) {
        a aVar;
        boolean z10 = false;
        try {
            LogUtil.i("buffer percent = " + i3 + ", beg=" + i10 + ", end=" + i11);
            aVar = this;
            try {
                C0115a c0115a = aVar.new C0115a(this.mTotalSize, this.mTotalSize, i10, i11);
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    writeToFile(arrayList.get(i12));
                }
                c0115a.c = aVar.mTotalSize;
                aVar.mPercent = i3;
                synchronized (aVar.mAudioInfo) {
                    aVar.mAudioInfo.add(c0115a);
                }
                z10 = true;
            } catch (IOException e10) {
                e = e10;
                IOException iOException = e;
                LogUtil.i(iOException.getMessage() + " ");
                iOException.printStackTrace();
            }
        } catch (IOException e11) {
            e = e11;
            aVar = this;
        }
        LogUtil.i("allSize = " + aVar.mTotalSize + " maxSize=" + aVar.mMaxFileSize);
        return z10;
    }

    public void writeTrack(AudioTrack audioTrack, int i3) throws IOException {
        if (this.mBufOffset >= this.mBufLen) {
            readAudio(i3);
        }
        int i10 = i3 * 2;
        int i11 = this.mBufLen;
        int i12 = this.mBufOffset;
        int i13 = i11 - i12;
        if (i10 <= i13) {
            i13 = i3;
        }
        audioTrack.write(this.mAudioBuf, i12, i13);
        this.mBufOffset += i13;
        if (isOver() && getEndWithNull()) {
            writeTrackBlankBlock(audioTrack, i3);
        }
    }

    public void writeTrackBlankBlock(AudioTrack audioTrack, int i3) {
        long j = this.mTotalSize;
        long j2 = this.audioTrackBuffSize;
        if (j < j2) {
            int i10 = (int) (j2 - this.mTotalSize);
            LogUtil.i("mBuffer.writeTrack writeTrackBlankBlock size: " + i10);
            audioTrack.write(new byte[i10], 0, i10);
        }
    }
}
