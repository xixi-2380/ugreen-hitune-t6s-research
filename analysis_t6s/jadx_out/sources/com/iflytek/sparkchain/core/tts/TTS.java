package com.iflytek.sparkchain.core.tts;

import android.util.Log;
import com.iflytek.sparkchain.core.AiHelper;
import com.iflytek.sparkchain.core.Const;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class TTS {
    private static final String TAG = "TTS";
    private TTSCallbacks cbs;
    protected int sid;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum RequestType implements Const {
        Auto(0),
        OffLine(1),
        Online(2);

        private final int value;

        RequestType(int i3) {
            this.value = i3;
        }

        @Override // com.iflytek.sparkchain.core.Const
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class TTSError {
        private int code;
        private int engineType;
        private String errMsg;
        private String sid;

        public TTSError() {
        }

        public int getCode() {
            return this.code;
        }

        public int getEngineType() {
            return this.engineType;
        }

        public String getErrMsg() {
            return this.errMsg;
        }

        public String getSid() {
            return this.sid;
        }

        public void setCode(int i3) {
            this.code = i3;
        }

        public void setEngineType(int i3) {
            this.engineType = i3;
        }

        public void setErrMsg(String str) {
            this.errMsg = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class TTSEvent {
        private int engineType;
        private String phoneme;
        private String progressLen;
        private String progressPoi;
        private String sid;
        private int type;

        public TTSEvent() {
        }

        public int getEngineType() {
            return this.engineType;
        }

        public String getPhoneme() {
            return this.phoneme;
        }

        public String getProgressLen() {
            return this.progressLen;
        }

        public String getProgressPoi() {
            return this.progressPoi;
        }

        public String getSid() {
            return this.sid;
        }

        public int getType() {
            return this.type;
        }

        public void setEngineType(int i3) {
            this.engineType = i3;
        }

        public void setPhoneme(String str) {
            this.phoneme = str;
        }

        public void setProgressLen(String str) {
            this.progressLen = str;
        }

        public void setProgressPoi(String str) {
            this.progressPoi = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }

        public void setType(int i3) {
            this.type = i3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class TTSResult {
        private String ced;
        private byte[] data;
        private int engineType;
        private int len;
        private String pybuf;
        private int seq;
        private String sid;
        private int status;
        private String version;

        public TTSResult() {
        }

        public String getCed() {
            return this.ced;
        }

        public byte[] getData() {
            return this.data;
        }

        public int getEngineType() {
            return this.engineType;
        }

        public int getLen() {
            return this.len;
        }

        public String getPybuf() {
            return this.pybuf;
        }

        public int getSeq() {
            return this.seq;
        }

        public String getSid() {
            return this.sid;
        }

        public int getStatus() {
            return this.status;
        }

        public String getVersion() {
            return this.version;
        }

        public void setCed(String str) {
            this.ced = str;
        }

        public void setData(byte[] bArr) {
            this.data = bArr;
        }

        public void setEngineType(int i3) {
            this.engineType = i3;
        }

        public void setLen(int i3) {
            this.len = i3;
        }

        public void setPybuf(String str) {
            this.pybuf = str;
        }

        public void setSeq(int i3) {
            this.seq = i3;
        }

        public void setSid(String str) {
            this.sid = str;
        }

        public void setStatus(int i3) {
            this.status = i3;
        }

        public void setVersion(String str) {
            this.version = str;
        }
    }

    public TTS(String str) {
        this.sid = 0;
        this.sid = create(str);
    }

    private native void setTTSBgs(int i3, int i10);

    private native void setTTSBitDepth(int i3, int i10);

    private native void setTTSChannels(int i3, int i10);

    private native void setTTSEmotion(int i3, int i10);

    private native void setTTSEncoding(int i3, String str);

    private native void setTTSFrameSize(int i3, int i10);

    private native void setTTSL5SilLen(int i3, int i10);

    private native void setTTSParagraphSilLen(int i3, int i10);

    private native void setTTSPitch(int i3, int i10);

    private native void setTTSRdn(int i3, int i10);

    private native void setTTSReg(int i3, int i10);

    private native void setTTSRhy(int i3, boolean z10);

    private native void setTTSSampleRate(int i3, int i10);

    private native void setTTSScn(int i3, int i10);

    private native void setTTSSpeed(int i3, int i10);

    private native void setTTSVcn(int i3, String str);

    private native void setTTSVersion(int i3, boolean z10);

    private native void setTTSVolume(int i3, int i10);

    private native int ttsArun(int i3, String str, int i10);

    private native int ttsArunStream(int i3, String str, int i10, int i11);

    private native int ttsCreate(String str, String str2, int i3);

    private native void ttsSetParamsBool(int i3, String str, boolean z10);

    private native void ttsSetParamsInt(int i3, String str, int i10);

    private native void ttsSetParamsStr(int i3, String str, String str2);

    private native void ttsStop(int i3);

    public int aRun(String str) {
        return ttsArunStream(this.sid, str, 2, 0);
    }

    public void bgs(int i3) {
        setTTSBgs(this.sid, i3);
    }

    public void bitDepth(int i3) {
        setTTSBitDepth(this.sid, i3);
    }

    public void channels(int i3) {
        setTTSChannels(this.sid, i3);
    }

    public int create(String str) {
        return create(str, RequestType.Online.getValue());
    }

    public void emotion(int i3) {
        setTTSEmotion(this.sid, i3);
    }

    public void encoding(String str) {
        setTTSEncoding(this.sid, str);
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().ttsObjDestroy(this.sid);
    }

    public void frameSize(int i3) {
        setTTSFrameSize(this.sid, i3);
    }

    public void l5SilLen(int i3) {
        setTTSL5SilLen(this.sid, i3);
    }

    public void paragraphSilLen(int i3) {
        setTTSParagraphSilLen(this.sid, i3);
    }

    public void pitch(int i3) {
        setTTSPitch(this.sid, i3);
    }

    public void rdn(int i3) {
        setTTSRdn(this.sid, i3);
    }

    public void reg(int i3) {
        setTTSReg(this.sid, i3);
    }

    public void registerCallbacks(TTSCallbacks tTSCallbacks) {
        this.cbs = tTSCallbacks;
    }

    public void rhy(boolean z10) {
        setTTSRhy(this.sid, z10);
    }

    public void sampleRate(int i3) {
        setTTSSampleRate(this.sid, i3);
    }

    public void scn(int i3) {
        setTTSScn(this.sid, i3);
    }

    public void setParams(String str, int i3) {
        ttsSetParamsInt(this.sid, str, i3);
    }

    public void speed(int i3) {
        setTTSSpeed(this.sid, i3);
    }

    public void stop() {
        ttsStop(this.sid);
    }

    public void ttsErrorCallback(TTSError tTSError, int i3) {
        Log.i(TAG, "Java ttsErrorCallback");
        TTSCallbacks tTSCallbacks = this.cbs;
        if (tTSCallbacks != null) {
            tTSCallbacks.onError(tTSError, this.contextMap.get(Integer.valueOf(i3)));
        }
        this.contextMap.remove(Integer.valueOf(i3));
    }

    public void ttsEventCallback(TTSEvent tTSEvent, int i3) {
        Log.i(TAG, "Java ttsEventCallback");
        TTSCallbacks tTSCallbacks = this.cbs;
        if (tTSCallbacks != null) {
            tTSCallbacks.onEvent(tTSEvent, this.contextMap.get(Integer.valueOf(i3)));
        }
        if (tTSEvent.getType() == 2) {
            this.contextMap.remove(Integer.valueOf(i3));
        }
    }

    public void ttsResultCallback(TTSResult tTSResult, int i3) {
        Log.i(TAG, "Java ttsResultCallback");
        TTSCallbacks tTSCallbacks = this.cbs;
        if (tTSCallbacks != null) {
            tTSCallbacks.onResult(tTSResult, this.contextMap.get(Integer.valueOf(i3)));
        }
        if (tTSResult.getStatus() == 2) {
            this.contextMap.remove(Integer.valueOf(i3));
        }
    }

    public void vcn(String str) {
        setTTSVcn(this.sid, str);
    }

    public void version(boolean z10) {
        setTTSVersion(this.sid, z10);
    }

    public void volume(int i3) {
        setTTSVolume(this.sid, i3);
    }

    public TTS(String str, int i3) {
        this.sid = 0;
        this.sid = create(str, i3);
    }

    public int aRun(String str, int i3) {
        return ttsArunStream(this.sid, str, i3, 0);
    }

    public int create(String str, int i3) {
        return create(str, str, i3);
    }

    public void setParams(String str, String str2) {
        ttsSetParamsStr(this.sid, str, str2);
    }

    public TTS(String str, String str2, int i3) {
        this.sid = 0;
        this.sid = create(str, str2, i3);
    }

    public int aRun(String str, int i3, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return ttsArunStream(this.sid, str, i3, iIncrementAndGet);
    }

    public int create(String str, String str2, int i3) {
        return ttsCreate(str, str2, i3);
    }

    public void setParams(String str, boolean z10) {
        ttsSetParamsBool(this.sid, str, z10);
    }

    public int aRun(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return ttsArun(this.sid, str, iIncrementAndGet);
    }
}
