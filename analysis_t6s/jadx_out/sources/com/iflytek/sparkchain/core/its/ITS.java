package com.iflytek.sparkchain.core.its;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.baidu.location.LocationClientOption;
import com.iflytek.sparkchain.core.AiHelper;
import com.iflytek.sparkchain.utils.log.LogUtil;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ITS {
    private static final String API_KEY = "AIzaSyD7C3AP2BpR9z79jkIqR3QdIZsYjsdwZfY";
    private static final String API_URL = "https://translation.googleapis.com/language/translate/v2?key=AIzaSyD7C3AP2BpR9z79jkIqR3QdIZsYjsdwZfY";
    private static final int MSG_EXECUTE_TRANSLATE = 0;
    private static final int MSG_TRANSLATION_ERROR = 2;
    private static final int MSG_TRANSLATION_SUCCESS = 1;
    private static final String TAG = "ITS";
    private ITSCallbacks cbs;
    private HashMap<Integer, Object> contextMap;
    private ITSError error;
    private ITSResult itsResult;
    private String mFormat;
    private String mSource;
    private String mTarget;
    private b mTransHandle;
    private c mTransThread;
    private TransType mType;
    protected int sid;
    private TransResult transResult;
    private AtomicInteger usrTagId;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ITSError {
        private int code;
        private String errMsg;
        private String sid;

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
    public static class ITSResult {
        private String from;
        private String sid;
        private int status;
        private String to;
        private TransResult transResult;

        public String getFrom() {
            return this.from;
        }

        public String getSid() {
            return this.sid;
        }

        public int getStatus() {
            return this.status;
        }

        public String getTo() {
            return this.to;
        }

        public TransResult getTransResult() {
            return this.transResult;
        }

        public void setFrom(String str) {
            this.from = str;
        }

        public void setSid(String str) {
            this.sid = str;
        }

        public void setStatus(int i3) {
            this.status = i3;
        }

        public void setTo(String str) {
            this.to = str;
        }

        public void setTransResult(TransResult transResult) {
            this.transResult = transResult;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class TransResult {
        private String dst;
        private String src;

        public String getDst() {
            return this.dst;
        }

        public String getSrc() {
            return this.src;
        }

        public void setDst(String str) {
            this.dst = str;
        }

        public void setSrc(String str) {
            this.src = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f22582a;

        public a(int i3) {
            this.f22582a = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            LogUtil.v(ITS.TAG, "rtasrDestroy:index:" + this.f22582a);
            ITS.this.itsDestroy(this.f22582a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class b extends Handler {
        private b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws Throwable {
            if (message.what != 0) {
                return;
            }
            Log.d(ITS.TAG, "TransThread msg type:0");
            ITS.this.executeTrans(message.getData().getString("txt"), message.obj);
        }

        public /* synthetic */ b(ITS its, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class c extends Thread {
        public c() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Log.d(ITS.TAG, "TransThread started.");
            Looper.prepare();
            ITS.this.mTransHandle = new b(ITS.this, null);
            Looper.loop();
        }
    }

    public ITS() {
        this.sid = 0;
        this.usrTagId = new AtomicInteger(0);
        this.contextMap = new HashMap<>();
        TransType transType = TransType.ITRANS;
        this.mType = transType;
        this.mSource = "";
        this.mTarget = "";
        this.mFormat = "text";
        this.itsResult = new ITSResult();
        this.transResult = new TransResult();
        this.error = new ITSError();
        this.sid = create(transType);
    }

    private int createGoogleTrans(String str, Object obj) {
        JSONObject jSONObject = new JSONObject();
        if (this.mSource.isEmpty() || this.mTarget.isEmpty()) {
            return 18501;
        }
        try {
            jSONObject.put("q", str);
            jSONObject.put("source", this.mSource);
            jSONObject.put("format", this.mFormat);
            jSONObject.put("target", this.mTarget);
            if (this.mTransThread != null && this.mTransHandle != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString("txt", jSONObject.toString());
                Log.d(TAG, "request txt:" + jSONObject.toString());
                messageObtain.obj = obj;
                messageObtain.setData(bundle);
                messageObtain.what = 0;
                this.mTransHandle.sendMessage(messageObtain);
            }
            return 0;
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x0105 A[Catch: IOException -> 0x00bd, TRY_ENTER, TryCatch #6 {IOException -> 0x00bd, blocks: (B:25:0x00b4, B:27:0x00b9, B:30:0x00bf, B:44:0x0105, B:46:0x010a, B:48:0x010f), top: B:66:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x010a A[Catch: IOException -> 0x00bd, TryCatch #6 {IOException -> 0x00bd, blocks: (B:25:0x00b4, B:27:0x00b9, B:30:0x00bf, B:44:0x0105, B:46:0x010a, B:48:0x010f), top: B:66:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x010f A[Catch: IOException -> 0x00bd, TRY_LEAVE, TryCatch #6 {IOException -> 0x00bd, blocks: (B:25:0x00b4, B:27:0x00b9, B:30:0x00bf, B:44:0x0105, B:46:0x010a, B:48:0x010f), top: B:66:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0122 A[Catch: IOException -> 0x011e, TryCatch #7 {IOException -> 0x011e, blocks: (B:54:0x011a, B:58:0x0122, B:60:0x0127), top: B:67:0x011a }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0127 A[Catch: IOException -> 0x011e, TRY_LEAVE, TryCatch #7 {IOException -> 0x011e, blocks: (B:54:0x011a, B:58:0x0122, B:60:0x0127), top: B:67:0x011a }] */
    /* JADX WARN: Code duplicated, block: B:67:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public void executeTrans(String str, Object obj) throws Throwable {
        OutputStream outputStream;
        BufferedReader bufferedReader;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream2;
        HttpURLConnection httpURLConnection2 = null;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(API_URL).openConnection();
                try {
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setConnectTimeout(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
                    httpURLConnection.setReadTimeout(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
                    outputStream = httpURLConnection.getOutputStream();
                    try {
                        outputStream.write(str.getBytes("UTF-8"));
                        outputStream.flush();
                        int responseCode = httpURLConnection.getResponseCode();
                        Log.d(TAG, "request code: " + responseCode);
                        if (responseCode == 200) {
                            bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                            try {
                                StringBuilder sb2 = new StringBuilder();
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    } else {
                                        sb2.append(line);
                                    }
                                }
                                handleResult(sb2.toString(), str, obj);
                                bufferedReader2 = bufferedReader;
                            } catch (IOException e10) {
                                e = e10;
                                outputStream2 = outputStream;
                                try {
                                    Log.d(TAG, "error msg: " + e.getMessage());
                                    ITSError iTSError = new ITSError();
                                    iTSError.setCode(-1);
                                    iTSError.setErrMsg(e.getMessage());
                                    this.cbs.onError(iTSError, obj);
                                    if (outputStream2 != null) {
                                        outputStream2.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    outputStream = outputStream2;
                                    httpURLConnection2 = httpURLConnection;
                                    httpURLConnection = httpURLConnection2;
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                            if (bufferedReader != null) {
                                                bufferedReader.close();
                                            }
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                        } catch (IOException e11) {
                                            e11.printStackTrace();
                                            throw th;
                                        }
                                    } else {
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (outputStream != null) {
                                    outputStream.close();
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                } else {
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                }
                                throw th;
                            }
                        } else {
                            Log.d(TAG, "request code: " + responseCode + "request msg: " + httpURLConnection.getResponseMessage());
                            ITSError iTSError2 = new ITSError();
                            iTSError2.setCode(-1);
                            iTSError2.setErrMsg("result is null.");
                            this.cbs.onError(iTSError2, obj);
                        }
                        outputStream.close();
                        if (bufferedReader2 != null) {
                            bufferedReader2.close();
                        }
                        httpURLConnection.disconnect();
                    } catch (IOException e12) {
                        e = e12;
                        bufferedReader = null;
                        outputStream2 = outputStream;
                        Log.d(TAG, "error msg: " + e.getMessage());
                        ITSError iTSError3 = new ITSError();
                        iTSError3.setCode(-1);
                        iTSError3.setErrMsg(e.getMessage());
                        this.cbs.onError(iTSError3, obj);
                        if (outputStream2 != null) {
                            outputStream2.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = null;
                        httpURLConnection2 = httpURLConnection;
                        httpURLConnection = httpURLConnection2;
                        if (outputStream != null) {
                            outputStream.close();
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                        } else {
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e13) {
                    e = e13;
                    outputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    outputStream = null;
                    bufferedReader = null;
                }
            } catch (IOException e14) {
                e14.printStackTrace();
            }
        } catch (IOException e15) {
            e = e15;
            httpURLConnection = null;
            outputStream = null;
        } catch (Throwable th5) {
            th = th5;
            outputStream = null;
            bufferedReader = null;
            httpURLConnection = httpURLConnection2;
            if (outputStream != null) {
                outputStream.close();
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            } else {
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            }
            throw th;
        }
    }

    private void handleResult(String str, String str2, Object obj) {
        if (str != null) {
            System.out.println("Response: ".concat(str));
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("data")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                    if (jSONObject2.has("translations")) {
                        JSONArray jSONArray = jSONObject2.getJSONArray("translations");
                        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i3);
                            this.itsResult.setStatus(3);
                            this.transResult.setDst(jSONObject3.getString("translatedText"));
                            this.transResult.setSrc(str2);
                            this.itsResult.setTransResult(this.transResult);
                            this.cbs.onResult(this.itsResult, obj);
                        }
                        return;
                    }
                    this.error.setCode(-1);
                    this.error.setErrMsg("result translatedText is null.");
                } else {
                    this.error.setCode(-1);
                    this.error.setErrMsg("result data is null.");
                }
                this.cbs.onError(this.error, obj);
                return;
            } catch (JSONException e10) {
                this.error.setCode(-1);
                this.error.setErrMsg(e10.getMessage());
            }
        } else {
            this.error.setCode(-1);
            this.error.setErrMsg("result is null.");
        }
        this.cbs.onError(this.error, obj);
    }

    private native int itsArun(int i3, String str, int i10);

    private native int itsCreate(String str, String str2, int i3);

    private native int itsCreateType(int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public native void itsDestroy(int i3);

    private native void setITSFromlanguage(int i3, String str);

    private native void setITSResId(int i3, String str);

    private native void setITSTolanguage(int i3, String str);

    public int arun(String str, Object obj) {
        if (this.mType == TransType.GOOGLE_TRANS) {
            return createGoogleTrans(str, obj);
        }
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return itsArun(this.sid, str, iIncrementAndGet);
    }

    public int create(TransType transType) {
        if (transType != TransType.GOOGLE_TRANS) {
            return itsCreateType(transType.ordinal());
        }
        this.mType = transType;
        return 0;
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new a(this.sid), 1000L);
    }

    public void fromlanguage(String str) {
        if (this.mType == TransType.GOOGLE_TRANS) {
            this.mSource = str;
        } else {
            setITSFromlanguage(this.sid, str);
        }
    }

    public void itsErrorCallback(ITSError iTSError, int i3) {
        Log.i(TAG, "Java itsErrorCallback");
        ITSCallbacks iTSCallbacks = this.cbs;
        if (iTSCallbacks != null) {
            iTSCallbacks.onError(iTSError, this.contextMap.get(Integer.valueOf(i3)));
        }
        this.contextMap.remove(Integer.valueOf(i3));
    }

    public void itsResultCallback(ITSResult iTSResult, int i3) {
        Log.i(TAG, "Java itsResultCallback");
        ITSCallbacks iTSCallbacks = this.cbs;
        if (iTSCallbacks != null) {
            iTSCallbacks.onResult(iTSResult, this.contextMap.get(Integer.valueOf(i3)));
        }
        if (iTSResult.getStatus() == 3) {
            this.contextMap.remove(Integer.valueOf(i3));
        }
    }

    public void registerCallbacks(ITSCallbacks iTSCallbacks) {
        this.cbs = iTSCallbacks;
    }

    public void resId(String str) {
        setITSResId(this.sid, str);
    }

    public void tolanguage(String str) {
        if (this.mType == TransType.GOOGLE_TRANS) {
            this.mTarget = str;
        } else {
            setITSTolanguage(this.sid, str);
        }
    }

    public ITS(TransType transType) {
        this.sid = 0;
        this.usrTagId = new AtomicInteger(0);
        this.contextMap = new HashMap<>();
        this.mType = TransType.ITRANS;
        this.mSource = "";
        this.mTarget = "";
        this.mFormat = "text";
        this.itsResult = new ITSResult();
        this.transResult = new TransResult();
        this.error = new ITSError();
        this.sid = create(transType);
    }

    public int create(String str, String str2, TransType transType) {
        if (transType != TransType.GOOGLE_TRANS) {
            return itsCreate(str, str2, transType.ordinal());
        }
        this.mType = transType;
        return 0;
    }

    public ITS(String str, String str2, TransType transType) {
        this.sid = 0;
        this.usrTagId = new AtomicInteger(0);
        this.contextMap = new HashMap<>();
        this.mType = TransType.ITRANS;
        this.mSource = "";
        this.mTarget = "";
        this.mFormat = "text";
        this.itsResult = new ITSResult();
        this.transResult = new TransResult();
        this.error = new ITSError();
        c cVar = new c();
        this.mTransThread = cVar;
        cVar.start();
        try {
            Thread.sleep(50L);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.mSource = str;
        this.mTarget = str2;
        this.sid = create(str, str2, transType);
    }
}
