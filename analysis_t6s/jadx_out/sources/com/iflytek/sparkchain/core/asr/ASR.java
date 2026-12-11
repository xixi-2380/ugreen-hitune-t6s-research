package com.iflytek.sparkchain.core.asr;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.uimanager.ViewProps;
import com.iflytek.sparkchain.core.AiHelper;
import com.quick.qt.analytics.pro.az;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ASR {
    private static final String TAG = "AEE_ASR";
    private int sessionId;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();
    private AsrCallbacks cbs = null;
    private AtomicBoolean isWrite = new AtomicBoolean(false);
    private final int index = asrCreate();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class ASRError {
        private int code;
        private String errMsg;
        private String sid;

        public ASRError() {
        }

        public int getCode() {
            return this.code;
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

        public void setErrMsg(String str) {
            this.errMsg = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class ASRResult {
        private int begin;
        private String bestMatchText;
        private int end;
        private String sid;
        private int status;
        private List<Transcription> transcriptions;
        private List<Vad> vads;

        public ASRResult() {
        }

        public int getBegin() {
            return this.begin;
        }

        public String getBestMatchText() {
            return this.bestMatchText;
        }

        public int getEnd() {
            return this.end;
        }

        public String getSid() {
            return this.sid;
        }

        public int getStatus() {
            return this.status;
        }

        public List<Transcription> getTranscriptions() {
            return this.transcriptions;
        }

        public List<Vad> getVads() {
            return this.vads;
        }

        public void setBegin(int i3) {
            this.begin = i3;
        }

        public void setBestMatchText(String str) {
            this.bestMatchText = str;
        }

        public void setEnd(int i3) {
            this.end = i3;
        }

        public void setSid(String str) {
            this.sid = str;
        }

        public void setStatus(int i3) {
            this.status = i3;
        }

        public void setTranscriptions(List<Transcription> list) {
            this.transcriptions = list;
        }

        public void setVads(List<Vad> list) {
            this.vads = list;
        }
    }

    public ASR() {
    }

    private native int asrCreate();

    /* JADX INFO: Access modifiers changed from: private */
    public native void asrDestroy(int i3);

    private native void asrSetParamsBool(int i3, String str, boolean z10);

    private native void asrSetParamsInt(int i3, String str, int i10);

    private native void asrSetParamsStr(int i3, String str, String str2);

    private native int asrStart(int i3, int i10);

    private native int asrStartWithAudioAttributes(int i3, int i10, int i11, String str, int i12, int i13, int i14);

    private native int asrStop(int i3, boolean z10);

    private native int asrWrite(int i3, byte[] bArr);

    private ASRResult parseJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            ASRResult aSRResult = new ASRResult();
            aSRResult.setBegin(jSONObject.optInt("begin"));
            aSRResult.setEnd(jSONObject.optInt(ViewProps.END));
            aSRResult.setSid(jSONObject.optString(az.bq));
            aSRResult.setBestMatchText(jSONObject.optString("bestMatchText"));
            aSRResult.setStatus(jSONObject.optInt("status"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("transcriptions");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i3);
                    Transcription transcription = new Transcription();
                    transcription.setIndex(jSONObject2.optInt(MapBundleKey.MapObjKey.OBJ_SL_INDEX));
                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("segments");
                    ArrayList arrayList2 = new ArrayList();
                    if (jSONArrayOptJSONArray2 != null) {
                        for (int i10 = 0; i10 < jSONArrayOptJSONArray2.length(); i10++) {
                            JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i10);
                            Segment segment = new Segment();
                            segment.setScore(jSONObject3.optInt("score"));
                            segment.setText(jSONObject3.optString("text"));
                            segment.setLg(jSONObject3.optString("lg"));
                            arrayList2.add(segment);
                        }
                    }
                    transcription.setSegments(arrayList2);
                    arrayList.add(transcription);
                }
            }
            aSRResult.setTranscriptions(arrayList);
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("vads");
            ArrayList arrayList3 = new ArrayList();
            if (jSONArrayOptJSONArray3 != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray3.length(); i11++) {
                    JSONObject jSONObject4 = jSONArrayOptJSONArray3.getJSONObject(i11);
                    Vad vad = new Vad();
                    vad.setBegin(jSONObject4.optInt("begin"));
                    vad.setEnd(jSONObject4.optInt(ViewProps.END));
                    arrayList3.add(vad);
                }
            }
            aSRResult.setVads(arrayList3);
            return aSRResult;
        } catch (JSONException e10) {
            Log.w(TAG, "Java tts parseJson:" + e10.toString());
            return null;
        }
    }

    private native void setAsrAccent(int i3, String str);

    private native void setAsrDomain(int i3, String str);

    private native void setAsrDwa(int i3, String str);

    private native void setAsrLanguage(int i3, String str);

    private native void setAsrNbest(int i3, int i10);

    private native void setAsrNunum(int i3, boolean z10);

    private native void setAsrPd(int i3, String str);

    private native void setAsrPtt(int i3, boolean z10);

    private native void setAsrRlang(int i3, String str);

    private native void setAsrSpeexSize(int i3, int i10);

    private native void setAsrVadEos(int i3, int i10);

    private native void setAsrVinfo(int i3, boolean z10);

    private native void setAsrWbest(int i3, int i10);

    private native void setDhw(int i3, String str);

    private native void setLn(int i3, String str);

    private native void setLtc(int i3, int i10);

    private native void setOpt(int i3, int i10);

    private native void setProc(int i3, boolean z10);

    private native void setRegion(int i3, int i10);

    private native void setSmth(int i3, boolean z10);

    private native void setSvad(int i3, int i10);

    private native void setTargetLanguages(int i3, String str);

    private native void setVadEnable(int i3, boolean z10);

    private native void setVgap(int i3, int i10);

    public void accent(String str) {
        setAsrAccent(this.index, str);
    }

    public void asrErrorCallback(ASRError aSRError, int i3) {
        Log.i(TAG, "Java ttsErrorCallback");
        this.sessionId = i3;
        AsrCallbacks asrCallbacks = this.cbs;
        if (asrCallbacks != null) {
            asrCallbacks.onError(aSRError, this.contextMap.get(Integer.valueOf(i3)));
        }
        this.contextMap.remove(Integer.valueOf(i3));
    }

    public void asrResultCallback(String str, int i3) {
        ASRResult json;
        Log.i(TAG, "Java ttsResultCallback");
        if (TextUtils.isEmpty(str) || (json = parseJson(str)) == null) {
            return;
        }
        this.sessionId = i3;
        AsrCallbacks asrCallbacks = this.cbs;
        if (asrCallbacks != null) {
            asrCallbacks.onResult(json, this.contextMap.get(Integer.valueOf(i3)));
        }
        if (json.getStatus() == 2) {
            this.contextMap.remove(Integer.valueOf(i3));
        }
    }

    public void dhw(String str) {
        setDhw(this.index, str);
    }

    public void domain(String str) {
        setAsrDomain(this.index, str);
    }

    public void dwa(String str) {
        setAsrDwa(this.index, str);
    }

    public void finalize() throws Throwable {
        super.finalize();
        final int i3 = this.index;
        AiHelper.getInst().getHandler().postDelayed(new Runnable() { // from class: com.iflytek.sparkchain.core.asr.ASR.1
            @Override // java.lang.Runnable
            public void run() {
                Log.v(ASR.TAG, "asrDestroy:index:" + ASR.this.index);
                ASR.this.asrDestroy(i3);
            }
        }, 1000L);
    }

    public void language(String str) {
        setAsrLanguage(this.index, str);
    }

    public void ln(String str) {
        setLn(this.index, str);
    }

    public void ltc(int i3) {
        setLtc(this.index, i3);
    }

    public void nbest(int i3) {
        setAsrNbest(this.index, i3);
    }

    public void nunum(boolean z10) {
        setAsrNunum(this.index, z10);
    }

    public void opt(int i3) {
        setOpt(this.index, i3);
    }

    public void pd(String str) {
        setAsrPd(this.index, str);
    }

    public void proc(boolean z10) {
        setProc(this.index, z10);
    }

    public void ptt(boolean z10) {
        setAsrPtt(this.index, z10);
    }

    public void region(int i3) {
        setRegion(this.index, i3);
    }

    public void registerCallbacks(AsrCallbacks asrCallbacks) {
        this.cbs = asrCallbacks;
    }

    public void rlang(String str) {
        setAsrRlang(this.index, str);
    }

    public void setParams(String str, int i3) {
        asrSetParamsInt(this.index, str, i3);
    }

    public void smth(boolean z10) {
        setSmth(this.index, z10);
    }

    public void speexSize(int i3) {
        setAsrSpeexSize(this.index, i3);
    }

    public int start(AudioAttributes audioAttributes, Object obj) {
        if (audioAttributes == null) {
            return start(obj);
        }
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return asrStartWithAudioAttributes(this.index, iIncrementAndGet, audioAttributes.getSampleRate(), audioAttributes.getEncoding(), audioAttributes.getChannels(), audioAttributes.getBitdepth(), audioAttributes.getFrameSize());
    }

    public int stop(boolean z10) {
        return asrStop(this.index, z10);
    }

    public void svad(int i3) {
        setSvad(this.index, i3);
    }

    public void targetLanguages(String str) {
        setTargetLanguages(this.index, str);
    }

    public void vadEnable(boolean z10) {
        setVadEnable(this.index, z10);
    }

    public void vadEos(int i3) {
        setAsrVadEos(this.index, i3);
    }

    public void vgap(int i3) {
        setVgap(this.index, i3);
    }

    public void vinfo(boolean z10) {
        setAsrVinfo(this.index, z10);
    }

    public void wbest(int i3) {
        setAsrWbest(this.index, i3);
    }

    public int write(byte[] bArr) {
        return asrWrite(this.index, bArr);
    }

    public ASR(String str, String str2, String str3) {
        language(str);
        domain(str2);
        accent(str3);
    }

    public void setParams(String str, String str2) {
        asrSetParamsStr(this.index, str, str2);
    }

    public int start(Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return asrStart(this.index, iIncrementAndGet);
    }

    public ASR(String str, String str2, String str3, RegionType regionType) {
        language(str);
        domain(str2);
        accent(str3);
        region(regionType.getValue());
    }

    public void setParams(String str, boolean z10) {
        asrSetParamsBool(this.index, str, z10);
    }
}
