package com.iflytek.sparkchain.core.ist;

import android.util.Log;
import com.iflytek.sparkchain.core.AiHelper;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class IST {
    private static final String TAG = "IST";
    private ISTCallbacks cbs;
    protected int sid;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class ISTError {
        private int code;
        private String errMsg;
        private String key;
        private String sid;

        public ISTError() {
        }

        public int getCode() {
            return this.code;
        }

        public String getErrMsg() {
            return this.errMsg;
        }

        public String getKey() {
            return this.key;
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

        public void setKey(String str) {
            this.key = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class ISTResult {
        private int code;
        private String key;
        private String rawResult;
        private String result;
        private String sid;
        private String taskId;
        private String taskStatus;
        private String taskType;
        private String url;

        public ISTResult() {
        }

        public int getCode() {
            return this.code;
        }

        public String getKey() {
            return this.key;
        }

        public String getRawResult() {
            return this.rawResult;
        }

        public String getResult() {
            return this.result;
        }

        public String getSid() {
            return this.sid;
        }

        public String getTaskId() {
            return this.taskId;
        }

        public String getTaskStatus() {
            return this.taskStatus;
        }

        public String getTaskType() {
            return this.taskType;
        }

        public String getUrl() {
            return this.url;
        }

        public void setCode(int i3) {
            this.code = i3;
        }

        public void setKey(String str) {
            this.key = str;
        }

        public void setRawResult(String str) {
            this.rawResult = str;
        }

        public void setResult(String str) {
            this.result = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }

        public void setTaskId(String str) {
            this.taskId = str;
        }

        public void setTaskStatus(String str) {
            this.taskStatus = str;
        }

        public void setTaskType(String str) {
            this.taskType = str;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f22580a;

        public a(int i3) {
            this.f22580a = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.v(IST.TAG, "raasrDestroy:index:" + this.f22580a);
            IST.this.istDestroy(this.f22580a);
        }
    }

    public IST() {
        this.sid = 0;
        this.sid = create();
    }

    private native int istCreate();

    private native int istCreateTask(int i3, String str, String str2, String str3, String str4, int i10);

    /* JADX INFO: Access modifiers changed from: private */
    public native void istDestroy(int i3);

    private native int istMpUpload(int i3, String str, String str2, int i10, int i11);

    private native int istQueryTask(int i3, String str, int i10);

    private native int istStop(int i3);

    private native int istUpload(int i3, String str, String str2, int i10);

    private native void setISTAccent(int i3, String str);

    private native void setISTCallbackUrl(int i3, String str);

    private native void setISTColloqproc(int i3, boolean z10);

    private native void setISTDhw(int i3, String str);

    private native void setISTDomain(int i3, String str);

    private native void setISTDuration(int i3, int i10);

    private native void setISTEnableSubtitle(int i3, int i10);

    private native void setISTLanguage(int i3, String str);

    private native void setISTLanguageType(int i3, int i10);

    private native void setISTOutputType(int i3, int i10);

    private native void setISTParamsBool(int i3, String str, boolean z10);

    private native void setISTParamsInt(int i3, String str, int i10);

    private native void setISTParamsStr(int i3, String str, String str2);

    private native void setISTPd(int i3, String str);

    private native void setISTPostprocON(int i3, int i10);

    private native void setISTRequestId(int i3, String str);

    private native void setISTSmoothproc(int i3, boolean z10);

    private native void setISTSpeakerNum(int i3, int i10);

    private native void setISTVsppOn(int i3, int i10);

    private native void setISTVto(int i3, int i10);

    public void accent(String str) {
        setISTAccent(this.sid, str);
    }

    public void callbackUrl(String str) {
        setISTCallbackUrl(this.sid, str);
    }

    public void colloqproc(boolean z10) {
        setISTColloqproc(this.sid, z10);
    }

    public int create() {
        return istCreate();
    }

    public int createTask(String str, String str2, String str3, String str4, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return istCreateTask(this.sid, str, str2, str3, str4, iIncrementAndGet);
    }

    public void dhw(String str) {
        setISTDhw(this.sid, str);
    }

    public void domain(String str) {
        setISTDomain(this.sid, str);
    }

    public void duration(int i3) {
        setISTDuration(this.sid, i3);
    }

    public void enableSubtitle(int i3) {
        setISTEnableSubtitle(this.sid, i3);
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new a(this.sid), 1000L);
    }

    public void istErrorCallback(ISTError iSTError, int i3) {
        Log.i(TAG, "Java istErrorCallback");
        ISTCallbacks iSTCallbacks = this.cbs;
        if (iSTCallbacks != null) {
            iSTCallbacks.onError(iSTError, this.contextMap.get(Integer.valueOf(i3)));
        }
        this.contextMap.remove(Integer.valueOf(i3));
    }

    public void istProcessCallback(String str, int i3) {
        Log.i(TAG, "Java istProcessCallback");
        ISTCallbacks iSTCallbacks = this.cbs;
        if (iSTCallbacks != null) {
            iSTCallbacks.onProcess(str, this.contextMap.get(Integer.valueOf(i3)));
        }
    }

    public void istResultCallback(ISTResult iSTResult, int i3) {
        Log.i(TAG, "Java itsResultCallback");
        ISTCallbacks iSTCallbacks = this.cbs;
        if (iSTCallbacks != null) {
            iSTCallbacks.onResult(iSTResult, this.contextMap.get(Integer.valueOf(i3)));
        }
        if (iSTResult.getKey().equals("initUpload") || iSTResult.getKey().equals("uploadChunk")) {
            return;
        }
        this.contextMap.remove(Integer.valueOf(i3));
    }

    public void language(String str) {
        setISTLanguage(this.sid, str);
    }

    public void languageType(int i3) {
        setISTLanguageType(this.sid, i3);
    }

    public int mpUpload(String str, String str2, int i3, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return istMpUpload(this.sid, str, str2, i3, iIncrementAndGet);
    }

    public void outputType(int i3) {
        setISTOutputType(this.sid, i3);
    }

    public void pd(String str) {
        setISTPd(this.sid, str);
    }

    public void postprocON(int i3) {
        setISTPostprocON(this.sid, i3);
    }

    public int queryTask(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return istQueryTask(this.sid, str, iIncrementAndGet);
    }

    public void registerCallbacks(ISTCallbacks iSTCallbacks) {
        this.cbs = iSTCallbacks;
    }

    public void requestId(String str) {
        setISTRequestId(this.sid, str);
    }

    public void setParams(String str, int i3) {
        setISTParamsInt(this.sid, str, i3);
    }

    public void smoothproc(boolean z10) {
        setISTSmoothproc(this.sid, z10);
    }

    public void speakerNum(int i3) {
        setISTSpeakerNum(this.sid, i3);
    }

    public int stop() {
        return istStop(this.sid);
    }

    public int upload(String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return istUpload(this.sid, str, str2, iIncrementAndGet);
    }

    public void vsppOn(int i3) {
        setISTVsppOn(this.sid, i3);
    }

    public void vto(int i3) {
        setISTVto(this.sid, i3);
    }

    public void setParams(String str, String str2) {
        setISTParamsStr(this.sid, str, str2);
    }

    public void setParams(String str, boolean z10) {
        setISTParamsBool(this.sid, str, z10);
    }
}
