package com.iflytek.sparkchain.core.raasr;

import android.util.Log;
import com.iflytek.sparkchain.core.AiHelper;
import com.iflytek.sparkchain.core.asr.RegionType;
import java.util.HashMap;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RAASR {
    private static final String TAG = "RAASR";
    private RAASRCallbacks cbs;
    protected int sid;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class RaAsrError {
        private String OstSid;
        private String OstTaskId;
        private String OstTaskStatus;
        private String OstTaskType;
        private int code;
        private String errMsg;
        private int failType;
        private String orderId;

        public RaAsrError() {
        }

        public int getCode() {
            return this.code;
        }

        public String getErrMsg() {
            return this.errMsg;
        }

        public int getFailType() {
            return this.failType;
        }

        public String getOrderId() {
            return this.orderId;
        }

        public String getOstSid() {
            return this.OstSid;
        }

        public String getOstTaskId() {
            return this.OstTaskId;
        }

        public String getOstTaskStatus() {
            return this.OstTaskStatus;
        }

        public String getOstTaskType() {
            return this.OstTaskType;
        }

        public void setCode(int i3) {
            this.code = i3;
        }

        public void setErrMsg(String str) {
            this.errMsg = str;
        }

        public void setFailType(int i3) {
            this.failType = i3;
        }

        public void setOrderId(String str) {
            this.orderId = str;
        }

        public void setOstSid(String str) {
            this.OstSid = str;
        }

        public void setOstTaskId(String str) {
            this.OstTaskId = str;
        }

        public void setOstTaskStatus(String str) {
            this.OstTaskStatus = str;
        }

        public void setOstTaskType(String str) {
            this.OstTaskType = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class RaAsrResult {
        private String OstSid;
        private String OstTaskId;
        private String OstTaskStatus;
        private String OstTaskType;
        private int code;
        private long expireTime;
        private String orderId;
        private String orderResult;
        private long originalDuration;
        private long realDuration;
        private int status;
        private int taskEstimateTime;
        private RaAsrTransResult[] transResult;

        public RaAsrResult() {
        }

        public int getCode() {
            return this.code;
        }

        public long getExpireTime() {
            return this.expireTime;
        }

        public String getOrderId() {
            return this.orderId;
        }

        public String getOrderResult() {
            return this.orderResult;
        }

        public long getOriginalDuration() {
            return this.originalDuration;
        }

        public String getOstSid() {
            return this.OstSid;
        }

        public String getOstTaskId() {
            return this.OstTaskId;
        }

        public String getOstTaskStatus() {
            return this.OstTaskStatus;
        }

        public String getOstTaskType() {
            return this.OstTaskType;
        }

        public long getRealDuration() {
            return this.realDuration;
        }

        public int getStatus() {
            return this.status;
        }

        public int getTaskEstimateTime() {
            return this.taskEstimateTime;
        }

        public RaAsrTransResult[] getTransResult() {
            return this.transResult;
        }

        public void setCode(int i3) {
            this.code = i3;
        }

        public void setExpireTime(long j) {
            this.expireTime = j;
        }

        public void setOrderId(String str) {
            this.orderId = str;
        }

        public void setOrderResult(String str) {
            this.orderResult = str;
        }

        public void setOriginalDuration(long j) {
            this.originalDuration = j;
        }

        public void setOstSid(String str) {
            this.OstSid = str;
        }

        public void setOstTaskId(String str) {
            this.OstTaskId = str;
        }

        public void setOstTaskStatus(String str) {
            this.OstTaskStatus = str;
        }

        public void setOstTaskType(String str) {
            this.OstTaskType = str;
        }

        public void setRealDuration(long j) {
            this.realDuration = j;
        }

        public void setStatus(int i3) {
            this.status = i3;
        }

        public void setTaskEstimateTime(int i3) {
            this.taskEstimateTime = i3;
        }

        public void setTransResult(RaAsrTransResult[] raAsrTransResultArr) {
            this.transResult = raAsrTransResultArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class RaAsrTransResult {
        private int bg;
        private String dst;

        /* JADX INFO: renamed from: ed, reason: collision with root package name */
        private int f22586ed;
        private String[] roles;
        private String segId;
        private String[] tags;

        public RaAsrTransResult() {
        }

        public int getBg() {
            return this.bg;
        }

        public String getDst() {
            return this.dst;
        }

        public int getEd() {
            return this.f22586ed;
        }

        public String[] getRoles() {
            return this.roles;
        }

        public String getSegId() {
            return this.segId;
        }

        public String[] getTags() {
            return this.tags;
        }

        public void setBg(int i3) {
            this.bg = i3;
        }

        public void setDst(String str) {
            this.dst = str;
        }

        public void setEd(int i3) {
            this.f22586ed = i3;
        }

        public void setRoles(String[] strArr) {
            this.roles = strArr;
        }

        public void setSegId(String str) {
            this.segId = str;
        }

        public void setTags(String[] strArr) {
            this.tags = strArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f22587a;

        public a(int i3) {
            this.f22587a = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.v(RAASR.TAG, "raasrDestroy:index:" + this.f22587a);
            RAASR.this.raasrDestroy(this.f22587a);
        }
    }

    public RAASR(String str) {
        this.sid = 0;
        this.sid = create(str);
    }

    private native int raasrCreate(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void raasrDestroy(int i3);

    private native int raasrGetResultOnceAsync(int i3, String str, int i10);

    private native int raasrOstCancelTask(int i3, String str, String str2, int i10);

    private native int raasrOstDeleteTask(int i3, String str, String str2, int i10);

    private native int raasrOstRetryTask(int i3, String str, int i10);

    private native int raasrRegionCreate(String str, int i3);

    private native int raasrStop(int i3);

    private native int raasrUploadAsync(int i3, String str, String str2, int i10);

    private native void setRAASRAudioMode(int i3, String str);

    private native void setRAASRAudioUrl(int i3, String str);

    private native void setRAASRCallbackUrl(int i3, String str);

    private native void setRAASRCandidate(int i3, int i10);

    private native void setRAASREngColloqproc(int i3, boolean z10);

    private native void setRAASREngRlang(int i3, int i10);

    private native void setRAASREngSegMax(int i3, int i10);

    private native void setRAASREngSegMin(int i3, int i10);

    private native void setRAASREngSegWeight(int i3, float f10);

    private native void setRAASREngSmoothproc(int i3, boolean z10);

    private native void setRAASREngVadMargin(int i3, int i10);

    private native void setRAASREngVadMdn(int i3, int i10);

    private native void setRAASRHotWord(int i3, String str);

    private native void setRAASRLanguage(int i3, String str);

    private native void setRAASRLanguageType(int i3, int i10);

    private native void setRAASROstAppVer(int i3, String str);

    private native void setRAASROstAudioSize(int i3, int i10);

    private native void setRAASROstAudioSrc(int i3, String str);

    private native void setRAASROstCallbackKey(int i3, String str);

    private native void setRAASROstCallbackSecret(int i3, String str);

    private native void setRAASROstCombineMax(int i3, int i10);

    private native void setRAASROstDeviceId(int i3, String str);

    private native void setRAASROstDeviceImei(int i3, String str);

    private native void setRAASROstDeviceImsi(int i3, String str);

    private native void setRAASROstDeviceMac(int i3, String str);

    private native void setRAASROstDeviceOther(int i3, String str);

    private native void setRAASROstDhw(int i3, String str);

    private native void setRAASROstDuration(int i3, int i10);

    private native void setRAASROstEnableSubtitle(int i3, int i10);

    private native void setRAASROstEncoding(int i3, String str);

    private native void setRAASROstFeatureList(int i3, Vector<String> vector);

    private native void setRAASROstFormat(int i3, String str);

    private native void setRAASROstNbest(int i3, int i10);

    private native void setRAASROstNetIsp(int i3, String str);

    private native void setRAASROstNetType(int i3, String str);

    private native void setRAASROstNunum(int i3, int i10);

    private native void setRAASROstOutputType(int i3, int i10);

    private native void setRAASROstPersonalization(int i3, String str, String str2);

    private native void setRAASROstPostprocOn(int i3, int i10);

    private native void setRAASROstProcinfoOn(int i3, int i10);

    private native void setRAASROstResId(int i3, String str);

    private native void setRAASROstResUrl(int i3, String str);

    private native void setRAASROstResegment(int i3, int i10);

    private native void setRAASROstSpeakerNum(int i3, int i10);

    private native void setRAASROstTaskType(int i3, String str);

    private native void setRAASROstUid(int i3, String str);

    private native void setRAASROstVsppOn(int i3, int i10);

    private native void setRAASROstVto(int i3, int i10);

    private native void setRAASRParamsBool(int i3, String str, boolean z10);

    private native void setRAASRParamsInt(int i3, String str, int i10);

    private native void setRAASRParamsStr(int i3, String str, String str2);

    private native void setRAASRPd(int i3, String str);

    private native void setRAASRResultType(int i3, String str);

    private native void setRAASRRoleNum(int i3, int i10);

    private native void setRAASRRoleType(int i3, int i10);

    private native void setRAASRStandardWav(int i3, int i10);

    private native void setRAASRTrackMode(int i3, int i10);

    private native void setRAASRTransLanguage(int i3, String str);

    private native void setRAASRTransMode(int i3, int i10);

    public void OstAppVer(String str) {
        setRAASROstAppVer(this.sid, str);
    }

    public void OstAudioSize(int i3) {
        setRAASROstAudioSize(this.sid, i3);
    }

    public void OstAudioSrc(String str) {
        setRAASROstAudioSrc(this.sid, str);
    }

    public void OstCallbackKey(String str) {
        setRAASROstCallbackKey(this.sid, str);
    }

    public void OstCallbackSecret(String str) {
        setRAASROstCallbackSecret(this.sid, str);
    }

    public int OstCancelTask(String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return raasrOstCancelTask(this.sid, str, str2, iIncrementAndGet);
    }

    public void OstCombineMax(int i3) {
        setRAASROstCombineMax(this.sid, i3);
    }

    public int OstDeleteTask(String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return raasrOstDeleteTask(this.sid, str, str2, iIncrementAndGet);
    }

    public void OstDeviceId(String str) {
        setRAASROstDeviceId(this.sid, str);
    }

    public void OstDeviceImei(String str) {
        setRAASROstDeviceImei(this.sid, str);
    }

    public void OstDeviceImsi(String str) {
        setRAASROstDeviceImsi(this.sid, str);
    }

    public void OstDeviceMac(String str) {
        setRAASROstDeviceMac(this.sid, str);
    }

    public void OstDeviceOther(String str) {
        setRAASROstDeviceOther(this.sid, str);
    }

    public void OstDhw(String str) {
        setRAASROstDhw(this.sid, str);
    }

    public void OstDuration(int i3) {
        setRAASROstDuration(this.sid, i3);
    }

    public void OstEnableSubtitle(int i3) {
        setRAASROstEnableSubtitle(this.sid, i3);
    }

    public void OstEncoding(String str) {
        setRAASROstEncoding(this.sid, str);
    }

    public void OstFeatureList(Vector<String> vector) {
        setRAASROstFeatureList(this.sid, vector);
    }

    public void OstFormat(String str) {
        setRAASROstFormat(this.sid, str);
    }

    public void OstNbest(int i3) {
        setRAASROstNbest(this.sid, i3);
    }

    public void OstNetIsp(String str) {
        setRAASROstNetIsp(this.sid, str);
    }

    public void OstNetType(String str) {
        setRAASROstNetType(this.sid, str);
    }

    public void OstNunum(int i3) {
        setRAASROstNunum(this.sid, i3);
    }

    public void OstOutputType(int i3) {
        setRAASROstOutputType(this.sid, i3);
    }

    public void OstPersonalization(String str, String str2) {
        setRAASROstPersonalization(this.sid, str, str2);
    }

    public void OstPostprocOn(int i3) {
        setRAASROstPostprocOn(this.sid, i3);
    }

    public void OstProcinfoOn(int i3) {
        setRAASROstProcinfoOn(this.sid, i3);
    }

    public void OstResId(String str) {
        setRAASROstResId(this.sid, str);
    }

    public void OstResUrl(String str) {
        setRAASROstResUrl(this.sid, str);
    }

    public void OstResegment(int i3) {
        setRAASROstResegment(this.sid, i3);
    }

    public int OstRetryTask(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return raasrOstRetryTask(this.sid, str, iIncrementAndGet);
    }

    public void OstSpeakerNum(int i3) {
        setRAASROstSpeakerNum(this.sid, i3);
    }

    public void OstTaskType(String str) {
        setRAASROstTaskType(this.sid, str);
    }

    public void OstUid(String str) {
        setRAASROstUid(this.sid, str);
    }

    public void OstVsppOn(int i3) {
        setRAASROstVsppOn(this.sid, i3);
    }

    public void OstVto(int i3) {
        setRAASROstVto(this.sid, i3);
    }

    public void audioMode(String str) {
        setRAASRAudioMode(this.sid, str);
    }

    public void audioUrl(String str) {
        setRAASRAudioUrl(this.sid, str);
    }

    public void callbackUrl(String str) {
        setRAASRCallbackUrl(this.sid, str);
    }

    public void candidate(int i3) {
        setRAASRCandidate(this.sid, i3);
    }

    public int create(String str) {
        return raasrCreate(str);
    }

    public void engColloqproc(boolean z10) {
        setRAASREngColloqproc(this.sid, z10);
    }

    public void engRlang(int i3) {
        setRAASREngRlang(this.sid, i3);
    }

    public void engSegMax(int i3) {
        setRAASREngSegMax(this.sid, i3);
    }

    public void engSegMin(int i3) {
        setRAASREngSegMin(this.sid, i3);
    }

    public void engSegWeight(float f10) {
        setRAASREngSegWeight(this.sid, f10);
    }

    public void engSmoothproc(boolean z10) {
        setRAASREngSmoothproc(this.sid, z10);
    }

    public void engVadMargin(int i3) {
        setRAASREngVadMargin(this.sid, i3);
    }

    public void engVadMdn(int i3) {
        setRAASREngVadMdn(this.sid, i3);
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new a(this.sid), 1000L);
    }

    public int getResultOnceAsync(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return raasrGetResultOnceAsync(this.sid, str, iIncrementAndGet);
    }

    public void hotWord(String str) {
        setRAASRHotWord(this.sid, str);
    }

    public void language(String str) {
        setRAASRLanguage(this.sid, str);
    }

    public void languageType(int i3) {
        setRAASRLanguageType(this.sid, i3);
    }

    public void pd(String str) {
        setRAASRPd(this.sid, str);
    }

    public void raasrErrorCallback(RaAsrError raAsrError, int i3) {
        Log.i(TAG, "Java raasrErrorCallback");
        RAASRCallbacks rAASRCallbacks = this.cbs;
        if (rAASRCallbacks != null) {
            rAASRCallbacks.onError(raAsrError, this.contextMap.get(Integer.valueOf(i3)));
        }
        this.contextMap.remove(Integer.valueOf(i3));
    }

    public void raasrResultCallback(RaAsrResult raAsrResult, int i3) {
        Log.i(TAG, "Java raasrResultCallback");
        RAASRCallbacks rAASRCallbacks = this.cbs;
        if (rAASRCallbacks != null) {
            rAASRCallbacks.onResult(raAsrResult, this.contextMap.get(Integer.valueOf(i3)));
        }
        this.contextMap.remove(Integer.valueOf(i3));
    }

    public void registerCallbacks(RAASRCallbacks rAASRCallbacks) {
        this.cbs = rAASRCallbacks;
    }

    public void resultType(String str) {
        setRAASRResultType(this.sid, str);
    }

    public void roleNum(int i3) {
        setRAASRRoleNum(this.sid, i3);
    }

    public void roleType(int i3) {
        setRAASRRoleType(this.sid, i3);
    }

    public void setParams(String str, int i3) {
        setRAASRParamsInt(this.sid, str, i3);
    }

    public void standardWav(int i3) {
        setRAASRStandardWav(this.sid, i3);
    }

    public int stop() {
        return raasrStop(this.sid);
    }

    public void trackMode(int i3) {
        setRAASRTrackMode(this.sid, i3);
    }

    public void transLanguage(String str) {
        setRAASRTransLanguage(this.sid, str);
    }

    public void transMode(int i3) {
        setRAASRTransMode(this.sid, i3);
    }

    public int uploadAsync(String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return raasrUploadAsync(this.sid, str, str2, iIncrementAndGet);
    }

    public RAASR(String str, RegionType regionType) {
        this.sid = 0;
        this.sid = create(str == null ? "" : str, regionType);
    }

    public int create(String str, RegionType regionType) {
        return raasrRegionCreate(str, regionType.getValue());
    }

    public void setParams(String str, String str2) {
        setRAASRParamsStr(this.sid, str, str2);
    }

    public void setParams(String str, boolean z10) {
        setRAASRParamsBool(this.sid, str, z10);
    }
}
