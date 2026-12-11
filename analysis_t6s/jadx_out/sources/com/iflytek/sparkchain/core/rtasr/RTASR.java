package com.iflytek.sparkchain.core.rtasr;

import android.util.Log;
import com.iflytek.sparkchain.core.AiHelper;
import com.iflytek.sparkchain.core.asr.RegionType;
import java.util.HashMap;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RTASR {
    private static final String TAG = "RTASR";
    private RTASRCallbacks cbs;
    private int sessionId;
    protected int sid;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();
    private AtomicBoolean isWrite = new AtomicBoolean(false);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class RtAsrError {
        private String OstContextId;
        private int code;
        private String errMsg;
        private String sid;

        public RtAsrError() {
        }

        public int getCode() {
            return this.code;
        }

        public String getErrMsg() {
            return this.errMsg;
        }

        public String getOstContextId() {
            return this.OstContextId;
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

        public void setOstContextId(String str) {
            this.OstContextId = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class RtAsrResult {
        private String OstContextId;
        private String data;
        private String rawResult;
        private String sid;
        private int status;
        private RtTransResult transResult;

        public RtAsrResult() {
        }

        public String getData() {
            return this.data;
        }

        public String getOstContextId() {
            return this.OstContextId;
        }

        public String getRawResult() {
            return this.rawResult;
        }

        public String getSid() {
            return this.sid;
        }

        public int getStatus() {
            return this.status;
        }

        public RtTransResult getTransResult() {
            return this.transResult;
        }

        public void setData(String str) {
            this.data = str;
        }

        public void setOstContextId(String str) {
            this.OstContextId = str;
        }

        public void setRawResult(String str) {
            this.rawResult = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }

        public void setStatus(int i3) {
            this.status = i3;
        }

        public void setTransResult(RtTransResult rtTransResult) {
            this.transResult = rtTransResult;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class RtTransResult {
        private String dst;
        private String src;
        private int status;

        public RtTransResult() {
        }

        public String getDst() {
            return this.dst;
        }

        public String getSrc() {
            return this.src;
        }

        public int getStatus() {
            return this.status;
        }

        public void setDst(String str) {
            this.dst = str;
        }

        public void setSrc(String str) {
            this.src = str;
        }

        public void setStatus(int i3) {
            this.status = i3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f22589a;

        public a(int i3) {
            this.f22589a = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.v(RTASR.TAG, "rtasrDestroy:index:" + this.f22589a);
            RTASR.this.rtasrDestroy(this.f22589a);
        }
    }

    public RTASR(String str) {
        this.sid = 0;
        this.sid = create(str);
    }

    private native int rtasrCreate(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void rtasrDestroy(int i3);

    private native int rtasrRegionCreate(String str, int i3);

    private native int rtasrStart(int i3, int i10);

    private native int rtasrStop(int i3, boolean z10);

    private native int rtasrWrite(int i3, byte[] bArr);

    private native void setRTASREngLangType(int i3, int i10);

    private native void setRTASRLang(int i3, String str);

    private native void setRTASROstAccent(int i3, String str);

    private native void setRTASROstAppVer(int i3, String str);

    private native void setRTASROstContextId(int i3, String str);

    private native void setRTASROstDeviceId(int i3, String str);

    private native void setRTASROstDeviceImei(int i3, String str);

    private native void setRTASROstDeviceImsi(int i3, String str);

    private native void setRTASROstDeviceMac(int i3, String str);

    private native void setRTASROstDeviceOther(int i3, String str);

    private native void setRTASROstDhw(int i3, String str);

    private native void setRTASROstDhwMod(int i3, int i10);

    private native void setRTASROstDid(int i3, String str);

    private native void setRTASROstDomain(int i3, String str);

    private native void setRTASROstDwa(int i3, String str);

    private native void setRTASROstDyhotws(int i3, int i10);

    private native void setRTASROstEncoding(int i3, String str);

    private native void setRTASROstEos(int i3, int i10);

    private native void setRTASROstFeatureList(int i3, Vector<String> vector);

    private native void setRTASROstFormat(int i3, String str);

    private native void setRTASROstFrameId(int i3, int i10);

    private native void setRTASROstLanguageType(int i3, int i10);

    private native void setRTASROstNetIsp(int i3, String str);

    private native void setRTASROstNetType(int i3, String str);

    private native void setRTASROstNunum(int i3, int i10);

    private native void setRTASROstPersonalization(int i3, String str, String str2);

    private native void setRTASROstPgsFlashFreq(int i3, int i10);

    private native void setRTASROstPgsnum(int i3, int i10);

    private native void setRTASROstPptaw(int i3, int i10);

    private native void setRTASROstRequestId(int i3, String str);

    private native void setRTASROstResId(int i3, String str);

    private native void setRTASROstRf(int i3, String str);

    private native void setRTASROstRlang(int i3, int i10);

    private native void setRTASROstRsgid(int i3, int i10);

    private native void setRTASROstSegMax(int i3, int i10);

    private native void setRTASROstSegMin(int i3, int i10);

    private native void setRTASROstSegWeight(int i3, float f10);

    private native void setRTASROstSpeexSize(int i3, int i10);

    private native void setRTASROstSpkdia(int i3, int i10);

    private native void setRTASROstUid(int i3, String str);

    private native void setRTASROstVto(int i3, int i10);

    private native void setRTASRParamsBool(int i3, String str, boolean z10);

    private native void setRTASRParamsInt(int i3, String str, int i10);

    private native void setRTASRParamsStr(int i3, String str, String str2);

    private native void setRTASRPd(int i3, String str);

    private native void setRTASRPunc(int i3, String str);

    private native void setRTASRRoleType(int i3, int i10);

    private native void setRTASRTargetLang(int i3, String str);

    private native void setRTASRTransStrategy(int i3, int i10);

    private native void setRTASRTransType(int i3, String str);

    private native void setRTASRVadMdn(int i3, int i10);

    public void OstAccent(String str) {
        setRTASROstAccent(this.sid, str);
    }

    public void OstAppVer(String str) {
        setRTASROstAppVer(this.sid, str);
    }

    public void OstContextId(String str) {
        setRTASROstContextId(this.sid, str);
    }

    public void OstDeviceId(String str) {
        setRTASROstDeviceId(this.sid, str);
    }

    public void OstDeviceImei(String str) {
        setRTASROstDeviceImei(this.sid, str);
    }

    public void OstDeviceImsi(String str) {
        setRTASROstDeviceImsi(this.sid, str);
    }

    public void OstDeviceMac(String str) {
        setRTASROstDeviceMac(this.sid, str);
    }

    public void OstDeviceOther(String str) {
        setRTASROstDeviceOther(this.sid, str);
    }

    public void OstDhw(String str) {
        setRTASROstDhw(this.sid, str);
    }

    public void OstDhwMod(int i3) {
        setRTASROstDhwMod(this.sid, i3);
    }

    public void OstDid(String str) {
        setRTASROstDid(this.sid, str);
    }

    public void OstDomain(String str) {
        setRTASROstDomain(this.sid, str);
    }

    public void OstDwa(String str) {
        setRTASROstDwa(this.sid, str);
    }

    public void OstDyhotws(int i3) {
        setRTASROstDyhotws(this.sid, i3);
    }

    public void OstEncoding(String str) {
        setRTASROstEncoding(this.sid, str);
    }

    public void OstEos(int i3) {
        setRTASROstEos(this.sid, i3);
    }

    public void OstFeatureList(Vector<String> vector) {
        setRTASROstFeatureList(this.sid, vector);
    }

    public void OstFormat(String str) {
        setRTASROstFormat(this.sid, str);
    }

    public void OstFrameId(int i3) {
        setRTASROstFrameId(this.sid, i3);
    }

    public void OstLanguageType(int i3) {
        setRTASROstLanguageType(this.sid, i3);
    }

    public void OstNetIsp(String str) {
        setRTASROstNetIsp(this.sid, str);
    }

    public void OstNetType(String str) {
        setRTASROstNetType(this.sid, str);
    }

    public void OstNunum(int i3) {
        setRTASROstNunum(this.sid, i3);
    }

    public void OstPersonalization(String str, String str2) {
        setRTASROstPersonalization(this.sid, str, str2);
    }

    public void OstPgsFlashFreq(int i3) {
        setRTASROstPgsFlashFreq(this.sid, i3);
    }

    public void OstPgsnum(int i3) {
        setRTASROstPgsnum(this.sid, i3);
    }

    public void OstPptaw(int i3) {
        setRTASROstPptaw(this.sid, i3);
    }

    public void OstRequestId(String str) {
        setRTASROstRequestId(this.sid, str);
    }

    public void OstResId(String str) {
        setRTASROstResId(this.sid, str);
    }

    public void OstRf(String str) {
        setRTASROstRf(this.sid, str);
    }

    public void OstRlang(int i3) {
        setRTASROstRlang(this.sid, i3);
    }

    public void OstRsgid(int i3) {
        setRTASROstRsgid(this.sid, i3);
    }

    public void OstSegMax(int i3) {
        setRTASROstSegMax(this.sid, i3);
    }

    public void OstSegMin(int i3) {
        setRTASROstSegMin(this.sid, i3);
    }

    public void OstSegWeight(float f10) {
        setRTASROstSegWeight(this.sid, f10);
    }

    public void OstSpeexSize(int i3) {
        setRTASROstSpeexSize(this.sid, i3);
    }

    public void OstSpkdia(int i3) {
        setRTASROstSpkdia(this.sid, i3);
    }

    public void OstUid(String str) {
        setRTASROstUid(this.sid, str);
    }

    public void OstVto(int i3) {
        setRTASROstVto(this.sid, i3);
    }

    public int create(String str) {
        return rtasrCreate(str);
    }

    public void engLangType(int i3) {
        setRTASREngLangType(this.sid, i3);
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new a(this.sid), 1000L);
    }

    public void lang(String str) {
        setRTASRLang(this.sid, str);
    }

    public void pd(String str) {
        setRTASRPd(this.sid, str);
    }

    public void punc(String str) {
        setRTASRPunc(this.sid, str);
    }

    public void registerCallbacks(RTASRCallbacks rTASRCallbacks) {
        this.cbs = rTASRCallbacks;
    }

    public void roleType(int i3) {
        setRTASRRoleType(this.sid, i3);
    }

    public void rtasrErrorCallback(RtAsrError rtAsrError, int i3) {
        Log.i(TAG, "Java rtasrErrorCallback");
        RTASRCallbacks rTASRCallbacks = this.cbs;
        if (rTASRCallbacks != null) {
            rTASRCallbacks.onError(rtAsrError, this.contextMap.get(Integer.valueOf(i3)));
        }
        this.sessionId = i3;
        this.contextMap.remove(Integer.valueOf(i3));
    }

    public void rtasrResultCallback(RtAsrResult rtAsrResult, int i3) {
        Log.i(TAG, "Java rtasrResultCallback");
        if (rtAsrResult == null) {
            return;
        }
        this.sessionId = i3;
        RTASRCallbacks rTASRCallbacks = this.cbs;
        if (rTASRCallbacks != null) {
            rTASRCallbacks.onResult(rtAsrResult, this.contextMap.get(Integer.valueOf(i3)));
        }
        if (rtAsrResult.getStatus() == 3) {
            this.contextMap.remove(Integer.valueOf(i3));
        }
    }

    public void setParams(String str, int i3) {
        setRTASRParamsInt(this.sid, str, i3);
    }

    public int start(Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return rtasrStart(this.sid, iIncrementAndGet);
    }

    public int stop() {
        return rtasrStop(this.sid, false);
    }

    public void targetLang(String str) {
        setRTASRTargetLang(this.sid, str);
    }

    public void transStrategy(int i3) {
        setRTASRTransStrategy(this.sid, i3);
    }

    public void transType(String str) {
        setRTASRTransType(this.sid, str);
    }

    public void vadMdn(int i3) {
        setRTASRVadMdn(this.sid, i3);
    }

    public int write(byte[] bArr) {
        return rtasrWrite(this.sid, bArr);
    }

    public RTASR(String str, RegionType regionType) {
        this.sid = 0;
        this.sid = create(str == null ? "" : str, regionType);
    }

    public int create(String str, RegionType regionType) {
        return rtasrRegionCreate(str, regionType.getValue());
    }

    public void setParams(String str, String str2) {
        setRTASRParamsStr(this.sid, str, str2);
    }

    public int stop(boolean z10) {
        return rtasrStop(this.sid, z10);
    }

    public void setParams(String str, boolean z10) {
        setRTASRParamsBool(this.sid, str, z10);
    }
}
