package com.iflytek.sparkchain.core;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import com.iflytek.sparkchain.core.media.player.PcmPlayer;
import com.iflytek.sparkchain.core.media.record.IFlyAudioManager;
import com.iflytek.sparkchain.media.PcmPlayerHelper;
import com.iflytek.sparkchain.media.RecorderHelper;
import com.iflytek.sparkchain.media.record.PcmRecorder;
import com.iflytek.sparkchain.media.speech.SpeechError;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AiHelper extends BaseLibrary implements AiAbilityApi {
    private static final String AIKit_VERSION = "2.0";
    private static final int HANDLE_EMPTY = 8305;
    private static final String TAG = "AiHelper";
    protected static Handler handler;
    private final ChatListener chatListener;
    private int contextId;
    private AtomicBoolean isRecord;
    private final AiResponseListener listener;
    private final HashMap<String, AiListener> listeners;
    private AiResponseListener userListener;
    private ChatListener usrChatListener;
    private SparseArray usrContextMap;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Holder {
        private static final AiHelper instance = new AiHelper();

        private Holder() {
        }
    }

    static {
        try {
            System.loadLibrary("SparkChain");
            System.loadLibrary("spark");
        } catch (Exception e10) {
            Log.e(TAG, "loadLibrary:" + e10.toString());
        }
        handler = new Handler(Looper.getMainLooper());
    }

    private AiHelper() {
        this.usrContextMap = new SparseArray();
        this.contextId = 0;
        this.isRecord = new AtomicBoolean(false);
        this.listeners = new HashMap<>();
        this.usrChatListener = null;
        this.chatListener = new ChatListener() { // from class: com.iflytek.sparkchain.core.AiHelper.3
            @Override // com.iflytek.sparkchain.core.ChatListener
            public void onChatError(AIChatHandle aIChatHandle, int i3, String str) {
                if (AiHelper.this.usrChatListener != null) {
                    AiHelper.this.usrChatListener.onChatError(aIChatHandle, i3, str);
                }
                AiHelper.this.usrContextMap.remove(aIChatHandle.getUsrContextIndex());
            }

            @Override // com.iflytek.sparkchain.core.ChatListener
            public void onChatOutput(AIChatHandle aIChatHandle, String str, String str2, String str3, int i3) {
                if (AiHelper.this.usrChatListener != null) {
                    AiHelper.this.usrChatListener.onChatOutput(aIChatHandle, str, str2, str3, i3);
                }
            }

            @Override // com.iflytek.sparkchain.core.ChatListener
            public void onChatToken(AIChatHandle aIChatHandle, int i3, int i10, int i11) {
                if (AiHelper.this.usrChatListener != null) {
                    AiHelper.this.usrChatListener.onChatToken(aIChatHandle, i3, i10, i11);
                }
                AiHelper.this.usrContextMap.remove(aIChatHandle.getUsrContextIndex());
            }
        };
        this.userListener = null;
        this.listener = new AiResponseListener() { // from class: com.iflytek.sparkchain.core.AiHelper.4
            @Override // com.iflytek.sparkchain.core.AiResponseListener
            public void onError(String str, int i3, int i10, String str2, Object obj) {
                AiListener aiListener = (AiListener) AiHelper.this.listeners.get(str);
                if (aiListener != null) {
                    aiListener.onError(i3, i10, str2, obj);
                } else if (AiHelper.this.userListener != null) {
                    AiHelper.this.userListener.onError(str, i3, i10, str2, obj);
                }
            }

            @Override // com.iflytek.sparkchain.core.AiResponseListener
            public void onEvent(String str, int i3, int i10, List<AiResponse> list, Object obj) {
                AiListener aiListener = (AiListener) AiHelper.this.listeners.get(str);
                if (aiListener != null) {
                    aiListener.onEvent(i3, i10, list, obj);
                } else if (AiHelper.this.userListener != null) {
                    AiHelper.this.userListener.onEvent(str, i3, i10, list, obj);
                }
            }

            @Override // com.iflytek.sparkchain.core.AiResponseListener
            public void onResult(String str, int i3, List<AiResponse> list, Object obj) {
                AiListener aiListener = (AiListener) AiHelper.this.listeners.get(str);
                if (aiListener != null) {
                    aiListener.onResult(i3, list, obj);
                } else if (AiHelper.this.userListener != null) {
                    AiHelper.this.userListener.onResult(str, i3, list, obj);
                }
            }
        };
    }

    private int genUsrContextId(Object obj) {
        int i3;
        if (obj == null) {
            return 0;
        }
        synchronized (Holder.instance) {
            i3 = this.contextId + 1;
            this.contextId = i3;
            this.usrContextMap.put(i3, obj);
        }
        return i3;
    }

    public static AiHelper getInst() {
        return Holder.instance;
    }

    public native int aiKitCodec(String str, String str2, int i3, String str3, int i10);

    public native int aikitAsyncChat(Object obj, String str, int i3, long j);

    public native int aikitEnd(int i3, int i10);

    public native int aikitEndChat(int i3, int i10);

    public native int aikitEngineInit(String str, long j);

    public native int aikitEngineInitNoParams(String str);

    public native int aikitEngineUnInit(String str);

    public native int aikitFreeAbility(String str);

    public native JniCallback.JniAuthTimer aikitGetAuthLeftTime(String str);

    public native int aikitLoadData(String str, long j);

    public native int aikitLoadDataSpeakable(String str, long j);

    public int aikitLoadDataSpeakable(String str, AiRequest aiRequest) {
        return aikitLoadDataSpeakable(str, aiRequest.getHandle());
    }

    public native int aikitOneShot(String str, long j, long j2, int i3);

    public native int aikitOneShotAsync(String str, long j);

    public native JniCallback.JniOutput aikitOneShotSync(String str, long j, int i3);

    public native int aikitPreProcess(String str, long j);

    public native int aikitRead(String str, int i3);

    public native JniCallback.JniOutput aikitReadSync(String str, int i3);

    public native int aikitSetBoolConfig(String str, boolean z10);

    public native int aikitSetConfig(String str, String str2);

    public native int aikitSetDoubleConfig(String str, double d10);

    public native int aikitSetIntConfig(String str, int i3);

    public native int aikitSetLogInfo(int i3, int i10, String str);

    public native int aikitSetLogLevel(int i3);

    public native int aikitSetLogMode(int i3);

    public native int aikitSetLogPath(String str);

    public native int aikitSetMemoryMode(String str, int i3);

    public native int aikitSpecifyDataSet(String str, String str2, int[] iArr);

    public native int[] aikitStart(String str, long j, int i3);

    public native int[] aikitStartChat(Object obj, int i3, long j);

    public native int[] aikitStartNoParam(String str, int i3);

    public native int aikitUnLoadData(String str, String str2, int i3);

    public native int aikitWrite(long j, int i3);

    public native int aikitWriteChat(String str, int i3);

    public int asyncChat(ChatParam chatParam, String str, Object obj) {
        if (chatParam == null) {
            return -1;
        }
        return aikitAsyncChat(chatParam, str, genUsrContextId(obj), chatParam.getParamListHandle());
    }

    public int codeC(String str, String str2, CodeType codeType, AudioType audioType, int i3) {
        return aiKitCodec(str, str2, codeType.getValue(), audioType.getValue(), i3);
    }

    public native void delBuilder(long j);

    public int end(AIChatHandle aIChatHandle) {
        if (aIChatHandle == null) {
            return HANDLE_EMPTY;
        }
        this.usrContextMap.remove(aIChatHandle.getUsrContextIndex());
        return aikitEndChat(aIChatHandle.getHandleId(), aIChatHandle.getUsrContextIndex());
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int engineInit(String str) {
        return aikitEngineInitNoParams(str);
    }

    @Deprecated
    public int engineInitNoParams(String str) {
        return engineInit(str);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int engineUnInit(String str) {
        return aikitEngineUnInit(str);
    }

    public int freeAbility(String str) {
        return aikitFreeAbility(str);
    }

    public JniCallback.JniAuthTimer getAuthLeftTime(String str) {
        return aikitGetAuthLeftTime(str);
    }

    public ChatListener getChatListener() {
        return this.chatListener;
    }

    public native int getContextId(int i3);

    public String getDeviceID() {
        return Auth.c().b();
    }

    public Handler getHandler() {
        return handler;
    }

    public String getLibraryPath(String str) {
        return JniCallback.gp(str);
    }

    public AiResponseListener getListener() {
        return this.listener;
    }

    public Object getUsrContext(int i3) {
        return this.usrContextMap.get(i3);
    }

    public native void header(long j);

    @Deprecated
    public void initPlayer(Context context) {
        PcmPlayerHelper.getInst().initPlayer(context);
    }

    public native void inputClear(long j);

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int loadData(String str, AiRequest aiRequest) {
        return aikitLoadData(str, aiRequest.getHandle());
    }

    public native void newBoolean(long j, String str, boolean z10);

    public native void newBuffer(long j, String str, byte[] bArr, int i3, int i10, int i11);

    public native void newBuilder(long j, String str, long j2);

    public native void newCustom(long j, String str, byte[] bArr, int i3, int i10, int i11);

    public native void newDesc(long j, String str, long j2);

    public native void newDirectBuffer(long j, String str, ByteBuffer byteBuffer, int i3, int i10, int i11, int i12);

    public native void newDouble(long j, String str, double d10);

    public native void newInteger(long j, String str, int i3);

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int oneShot(String str, AiRequest aiRequest, AiRequest aiRequest2, Object obj) {
        return aikitOneShot(str, aiRequest.getHandle(), aiRequest2.getHandle(), genUsrContextId(obj));
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int oneShotAsync(String str, AiRequest aiRequest) {
        return aikitOneShotAsync(str, aiRequest.getHandle());
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public AiOutput oneShotSync(String str, AiRequest aiRequest, Object obj) {
        JniCallback.JniOutput jniOutputAikitOneShotSync = aikitOneShotSync(str, aiRequest.getHandle(), genUsrContextId(obj));
        if (jniOutputAikitOneShotSync == null) {
            return null;
        }
        AiOutput aiOutput = new AiOutput();
        int i3 = jniOutputAikitOneShotSync.code;
        aiOutput.code = i3;
        if (i3 == 0) {
            aiOutput.data = jniOutputAikitOneShotSync.formatData();
        }
        return aiOutput;
    }

    public native void paramClear(long j);

    @Deprecated
    public void pausePlay() {
        PcmPlayerHelper.getInst().pause();
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int preProcess(String str, AiRequest aiRequest) {
        return aikitPreProcess(str, aiRequest.getHandle());
    }

    @Deprecated
    public void rePercent(int i3) {
        PcmPlayerHelper.getInst().resetPercent(i3);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int read(String str, AiHandle aiHandle) {
        return aiHandle == null ? HANDLE_EMPTY : aikitRead(str, aiHandle.getId());
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public AiOutput readSync(String str, AiHandle aiHandle) {
        AiOutput aiOutput = new AiOutput();
        if (aiHandle == null) {
            aiOutput.code = HANDLE_EMPTY;
            return aiOutput;
        }
        JniCallback.JniOutput jniOutputAikitReadSync = aikitReadSync(str, aiHandle.getId());
        if (jniOutputAikitReadSync.code == 0) {
            aiOutput.data = jniOutputAikitReadSync.formatData();
        }
        return aiOutput;
    }

    public AiHandle record(final String str, final AiHandle aiHandle, final RecorderHelper.Params params, final String str2, Object obj) {
        this.isRecord.set(true);
        RecorderHelper.getInst().init(params, new com.iflytek.sparkchain.media.record.b() { // from class: com.iflytek.sparkchain.core.AiHelper.2
            @Override // com.iflytek.sparkchain.media.record.b
            public void onBuffer(byte[] bArr, int i3, int i10) {
                AiRequest.Builder builder = AiRequest.builder();
                builder.dataStatus(DataStatus.BEGIN);
                builder.audio(str2, bArr);
                int iWrite = AiHelper.this.write(builder.build(), aiHandle);
                if (iWrite != 0) {
                    B.i(iWrite, "write failure ", "AIKIT");
                    if (params.getListener() != null) {
                        params.getListener().onError(AiHelper.HANDLE_EMPTY, "write failure " + iWrite);
                        return;
                    }
                    return;
                }
                int i11 = AiHelper.this.read(str, aiHandle);
                if (i11 != 0) {
                    B.i(i11, "read failure ", "AIKIT");
                    if (params.getListener() != null) {
                        params.getListener().onError(i11, "read failure " + i11);
                    }
                }
            }

            @Override // com.iflytek.sparkchain.media.record.b
            public void onDecibel(int i3) {
                if (params.getListener() != null) {
                    params.getListener().onDecibel(i3);
                }
            }

            @Override // com.iflytek.sparkchain.media.record.b
            public void onError(SpeechError speechError) {
                AiHelper.this.isRecord.set(false);
                Log.d("AIKIT", "record failure " + speechError.toString());
                if (params.getListener() != null) {
                    params.getListener().onError(speechError.getErrorCode(), "record failure " + speechError.toString());
                }
            }

            @Override // com.iflytek.sparkchain.media.record.b
            public void onRelease() {
                if (aiHandle == null) {
                    Log.d("AIKIT", "end failure 8305");
                    if (params.getListener() != null) {
                        params.getListener().onError(AiHelper.HANDLE_EMPTY, "end failure 8305");
                        return;
                    }
                    return;
                }
                AiHelper.this.usrContextMap.remove(aiHandle.getI());
                int iEnd = AiHelper.this.end(aiHandle);
                if (iEnd != 0) {
                    B.i(iEnd, "end failure ", "AIKIT");
                    if (params.getListener() != null) {
                        params.getListener().onError(iEnd, "end failure " + iEnd);
                    }
                }
            }

            @Override // com.iflytek.sparkchain.media.record.b
            public void onStart(boolean z10) {
            }
        });
        return aiHandle;
    }

    public void registerChatListener(ChatListener chatListener) {
        this.usrChatListener = chatListener;
    }

    @Override // com.iflytek.sparkchain.core.BaseLibrary
    public void registerListener(AiResponseListener aiResponseListener) {
        Log.i("aikitLog", "AiHelper.registerListener：" + aiResponseListener);
        this.userListener = aiResponseListener;
    }

    @Deprecated
    public void resetBuffer(int i3) {
        PcmPlayerHelper.getInst().resetBuffer(i3);
    }

    @Deprecated
    public void resumePlay() {
        PcmPlayerHelper.getInst().resume();
    }

    public native void service(long j, String str);

    public native void serviceParam(long j, String str, long j2);

    public int setAbilityUrl(String str, String str2) {
        try {
            return setConfig("AseUrl", new AiUrl.Builder().url(str2).build().toJson(str));
        } catch (Exception e10) {
            Log.e(TAG, e10.toString());
            return 0;
        }
    }

    public int setConfig(String str, double d10) {
        return aikitSetDoubleConfig(str, d10);
    }

    public int setLogInfo(LogLvl logLvl, int i3, String str) {
        return aikitSetLogInfo(logLvl.getValue(), i3, str);
    }

    public int setLogLevel(LogLvl logLvl) {
        return aikitSetLogLevel(logLvl.getValue());
    }

    public int setLogMode(int i3) {
        return aikitSetLogMode(i3);
    }

    public int setLogPath(String str) {
        return aikitSetLogPath(str);
    }

    public int setMemoryMode(String str, int i3) {
        return aikitSetMemoryMode(str, i3);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int specifyDataSet(String str, String str2, int[] iArr) {
        return aikitSpecifyDataSet(str, str2, iArr);
    }

    public AIChatHandle start(ChatParam chatParam, Object obj) {
        if (chatParam == null) {
            return null;
        }
        long paramListHandle = chatParam.getParamListHandle();
        int iGenUsrContextId = genUsrContextId(obj);
        int[] iArrAikitStartChat = aikitStartChat(chatParam, iGenUsrContextId, paramListHandle);
        if (iArrAikitStartChat[0] != 0) {
            return null;
        }
        AIChatHandle aIChatHandle = new AIChatHandle(obj, "AIKit-Spark", iArrAikitStartChat[1]);
        aIChatHandle.setUsrContextIndex(iGenUsrContextId);
        return aIChatHandle;
    }

    @Deprecated
    public int startPlay(PcmPlayer.PcmPlayerListener pcmPlayerListener) {
        return PcmPlayerHelper.getInst().startPlay(pcmPlayerListener);
    }

    @Deprecated
    public void stopPlay() {
        PcmPlayerHelper.getInst().stop();
    }

    public void stopRecord() {
        if (this.isRecord.get()) {
            this.isRecord.set(false);
            RecorderHelper.getInst().stop();
        }
    }

    public native void ttsDestroy(int i3);

    public void ttsObjDestroy(final int i3) {
        handler.postDelayed(new Runnable() { // from class: com.iflytek.sparkchain.core.AiHelper.5
            @Override // java.lang.Runnable
            public void run() {
                Log.v("AEE", "ttsDestroy:sid:" + i3);
                AiHelper.this.ttsDestroy(i3);
            }
        }, 1000L);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int unLoadData(String str, String str2, int i3) {
        return aikitUnLoadData(str, str2, i3);
    }

    public int write(AIChatHandle aIChatHandle, String str) {
        return aIChatHandle == null ? HANDLE_EMPTY : aikitWriteChat(str, aIChatHandle.getHandleId());
    }

    @Deprecated
    public void writeDateToPlayer(ArrayList<byte[]> arrayList, int i3, int i10) {
        PcmPlayerHelper.getInst().write(arrayList, i3, i10);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int end(AiHandle aiHandle) {
        if (this.isRecord.get()) {
            this.isRecord.set(false);
            RecorderHelper.getInst().stop();
            return 0;
        }
        if (aiHandle == null) {
            return HANDLE_EMPTY;
        }
        this.usrContextMap.remove(aiHandle.getI());
        return aikitEnd(aiHandle.getId(), aiHandle.getI());
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int engineInit(String str, AiRequest aiRequest) {
        return aikitEngineInit(str, aiRequest.getHandle());
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int oneShot(String str, AiRequest aiRequest, Object obj) {
        return aikitOneShot(str, aiRequest.getHandle(), aiRequest.getHandle(), genUsrContextId(obj));
    }

    public AiHandle record(String str, final AiHandle aiHandle, final PcmRecorder.Builder builder, final AiRequest.Builder builder2, final String str2, Object obj) {
        this.isRecord.set(true);
        IFlyAudioManager.getInst().initPcmRecorder(builder, new com.iflytek.sparkchain.core.media.record.PcmRecorder.PcmRecordListener() { // from class: com.iflytek.sparkchain.core.AiHelper.1
            private int index = 0;
            private byte[] endBuffer = new byte[0];

            @Override // com.iflytek.sparkchain.core.media.record.PcmRecorder.PcmRecordListener
            public void onDecibel(int i3) {
                if (builder.getDecibelListener() != null) {
                    builder.getDecibelListener().onDecibel(i3);
                }
            }

            @Override // com.iflytek.sparkchain.core.media.record.PcmRecorder.PcmRecordListener
            public void onError(com.iflytek.sparkchain.core.media.speech.SpeechError speechError) {
                AiHelper.this.isRecord.set(false);
                Log.d("AEE", "record failure " + speechError.toString());
                if (builder.getDecibelListener() != null) {
                    builder.getDecibelListener().onError(speechError.getErrorCode(), "record failure " + speechError.toString());
                }
            }

            @Override // com.iflytek.sparkchain.core.media.record.PcmRecorder.PcmRecordListener
            public void onRecordBuffer(byte[] bArr, int i3, int i10) {
                int i11;
                if (this.index > 0) {
                    builder2.dataStatus(DataStatus.CONTINUE);
                    i11 = 1;
                } else {
                    builder2.dataStatus(DataStatus.BEGIN);
                    i11 = 0;
                }
                builder2.audio(str2, bArr);
                builder2.param("status", i11);
                AiRequest.Builder builder3 = builder2;
                builder3.desc("audio", builder3);
                int iWrite = AiHelper.this.write(builder2.build(), aiHandle);
                if (iWrite == 0) {
                    this.endBuffer = bArr;
                    this.index++;
                    return;
                }
                StringBuilder sbP = D0.c.p(iWrite, "write failure ", ",");
                sbP.append(this.index);
                Log.d("AEE", sbP.toString());
                if (builder.getDecibelListener() != null) {
                    builder.getDecibelListener().onError(iWrite, "write failure " + iWrite);
                }
            }

            @Override // com.iflytek.sparkchain.core.media.record.PcmRecorder.PcmRecordListener
            public void onRecordReleased() {
                if (aiHandle == null) {
                    Log.d("AEE", "end failure 8305");
                    if (builder.getDecibelListener() != null) {
                        builder.getDecibelListener().onError(AiHelper.HANDLE_EMPTY, "end failure 8305");
                        return;
                    }
                    return;
                }
                Log.d("AEE", "record onRecordReleased:" + this);
                builder2.dataStatus(DataStatus.END);
                builder2.audio(str2, this.endBuffer);
                builder2.param("status", 2);
                AiRequest.Builder builder3 = builder2;
                builder3.desc("audio", builder3);
                int iWrite = AiHelper.this.write(builder2.build(), aiHandle);
                if (iWrite == 0) {
                    Log.v("AEE", "record " + this.index + " write成功:" + this);
                    return;
                }
                B.i(iWrite, "最后一帧 failure ", "AEE");
                if (builder.getDecibelListener() != null) {
                    builder.getDecibelListener().onError(iWrite, "最后一帧 failure " + iWrite);
                }
            }

            @Override // com.iflytek.sparkchain.core.media.record.PcmRecorder.PcmRecordListener
            public void onRecordStarted(boolean z10) {
                Log.d("AEE", "record onRecordStarted:" + this);
            }
        });
        return aiHandle;
    }

    public void registerListener(AuthListener authListener) {
        Auth.c().a(authListener);
    }

    public int setConfig(String str, int i3) {
        return aikitSetIntConfig(str, i3);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public AiHandle start(String str, AiRequest aiRequest, Object obj) {
        int iGenUsrContextId = genUsrContextId(obj);
        int[] iArrAikitStart = aikitStart(str, aiRequest == null ? -1L : aiRequest.getHandle(), iGenUsrContextId);
        return new AiHandle(iArrAikitStart[0], iArrAikitStart[1], iGenUsrContextId);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int write(AiRequest aiRequest, AiHandle aiHandle) {
        return aiHandle == null ? HANDLE_EMPTY : aikitWrite(aiRequest.getHandle(), aiHandle.getId());
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    @Deprecated
    public AiHandle record(String str, AiHandle aiHandle, PcmRecorder.Builder builder, String str2, Object obj) {
        return record(str, aiHandle, RecorderHelper.genFrom(builder), str2, obj);
    }

    public void registerListener(AuthListener authListener, AiResponseListener aiResponseListener) {
        registerListener(authListener);
        registerListener(aiResponseListener);
    }

    public int setConfig(String str, String str2) {
        return aikitSetConfig(str, str2);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public AiHandle start(String str, Object obj) {
        int iGenUsrContextId = genUsrContextId(obj);
        int[] iArrAikitStartNoParam = aikitStartNoParam(str, iGenUsrContextId);
        return new AiHandle(iArrAikitStartNoParam[0], iArrAikitStartNoParam[1], iGenUsrContextId);
    }

    public void registerListener(String str, AiListener aiListener) {
        this.listeners.put(str, aiListener);
    }

    public int setConfig(String str, boolean z10) {
        return aikitSetBoolConfig(str, z10);
    }
}
