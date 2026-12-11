package com.ugreen.rnmodule.ear.controller;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.ugreen.aiaudio.contract.M;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ugreen.rnmodule.ear.ai.isolate.n f29565a = new com.ugreen.rnmodule.ear.ai.isolate.n();

    public static void g(r rVar, com.ugreen.rnmodule.ear.ai.r mode, int i3, String str, boolean z10, String str2, long j, long j2, String str3, DeviceEventManagerModule.RCTDeviceEventEmitter eventEmitter, int i10) throws Throwable {
        String str4;
        Map mapBuild;
        String str5;
        int i11 = (i10 & 2) != 0 ? 0 : i3;
        String text = (i10 & 4) != 0 ? "" : str;
        boolean z11 = (i10 & 8) != 0 ? false : z10;
        String filePath = (i10 & 16) != 0 ? "" : str2;
        long j3 = (i10 & 32) != 0 ? 0L : j;
        long j9 = (i10 & 64) == 0 ? j2 : 0L;
        String str6 = (i10 & 256) != 0 ? "" : str3;
        rVar.getClass();
        kotlin.jvm.internal.h.g(mode, "mode");
        kotlin.jvm.internal.h.g(text, "text");
        kotlin.jvm.internal.h.g(filePath, "filePath");
        kotlin.jvm.internal.h.g(eventEmitter, "eventEmitter");
        rVar.f29565a.getClass();
        boolean z12 = mode instanceof com.ugreen.rnmodule.ear.ai.j;
        String str7 = str6;
        boolean z13 = z12 || (mode instanceof com.ugreen.rnmodule.ear.ai.q) || (mode instanceof com.ugreen.rnmodule.ear.ai.n);
        boolean z14 = mode instanceof com.ugreen.rnmodule.ear.ai.n;
        String str8 = z14 ? ((com.ugreen.rnmodule.ear.ai.n) mode).c : str7;
        if (z12) {
            str4 = "onTextUpdate";
        } else if (mode instanceof com.ugreen.rnmodule.ear.ai.q) {
            str4 = "onRecordingTranslateUpdate";
        } else if (mode instanceof com.ugreen.rnmodule.ear.ai.k) {
            str4 = "onFinish";
        } else if (mode instanceof com.ugreen.rnmodule.ear.ai.m) {
            str4 = "onRecordingStatusUpdate";
        } else {
            str4 = mode instanceof com.ugreen.rnmodule.ear.ai.p ? "onTextTranslateUpdate" : "onSummaryUpdate";
        }
        String str9 = str4;
        if ((z12 || (mode instanceof com.ugreen.rnmodule.ear.ai.q) || (mode instanceof com.ugreen.rnmodule.ear.ai.p) || z14) && text.length() > 0) {
            String strConcat = "rn.bridge.".concat(str9);
            String str10 = "index=" + i11 + ",isComplete=" + z11 + ",hasSessionId=" + (str8.length() > 0);
            String strC = M.f27010a.c(text);
            StringBuilder sbO = androidx.media3.common.d.o("textEncoding stage=", strConcat, ",", str10, ",");
            sbO.append(strC);
            com.ugreen.rnmodule.ear.ai.isolate.n.m(sbO.toString());
        }
        boolean z15 = str8.length() > 0;
        boolean z16 = (!z14 || (str5 = ((com.ugreen.rnmodule.ear.ai.n) mode).f29504d) == null || str5.length() == 0) ? false : true;
        StringBuilder sbQ = androidx.media3.common.d.q("sendAiData containsSessionId=", ",hasSessionId=", ",summaryTitlePresent=", z13, z15);
        sbQ.append(z16);
        sbQ.append(",providerFileIdPresent=");
        sbQ.append(false);
        com.ugreen.rnmodule.ear.ai.isolate.n.m(sbQ.toString());
        if (mode instanceof com.ugreen.rnmodule.ear.ai.k) {
            com.ugreen.rnmodule.ear.ai.isolate.n.m("sendAiData filePresent=" + (!kotlin.text.q.N0(filePath)) + ",fileSize=" + j3 + ",fileDuration=" + j9);
            ScheduledExecutorService scheduledExecutorService = com.ugreen.rnmodule.communication.h.f29430a;
            Pair pair = new Pair(TmpConstant.PAYLOAD_CODE, 0);
            Pair pair2 = new Pair("message", "success");
            MapBuilder mapBuilder = new MapBuilder();
            mapBuilder.put("filePath", filePath);
            mapBuilder.put("fileSize", Double.valueOf((double) j3));
            mapBuilder.put("fileDuration", Double.valueOf(j9));
            com.ugreen.rnmodule.ear.ai.isolate.n.d(str9, com.ugreen.rnmodule.communication.h.b(E.O(pair, pair2, new Pair("fileInfo", mapBuilder.build()))), eventEmitter);
            return;
        }
        if (mode instanceof com.ugreen.rnmodule.ear.ai.m) {
            ScheduledExecutorService scheduledExecutorService2 = com.ugreen.rnmodule.communication.h.f29430a;
            int i12 = ((com.ugreen.rnmodule.ear.ai.m) mode).f29501a;
            WritableMap writableMapB = com.ugreen.rnmodule.communication.h.b(E.N(new Pair("status", Integer.valueOf(i12))));
            com.ugreen.rnmodule.ear.ai.isolate.n.m("sendAiData recordingStatus=" + i12);
            com.ugreen.rnmodule.ear.ai.isolate.n.d(str9, writableMapB, eventEmitter);
            return;
        }
        if (z14) {
            com.ugreen.rnmodule.ear.ai.n nVar = (com.ugreen.rnmodule.ear.ai.n) mode;
            Pair pair3 = new Pair(MapBundleKey.MapObjKey.OBJ_SL_INDEX, 0);
            Pair pair4 = new Pair("text", nVar.f29502a);
            Pair pair5 = new Pair("isComplete", Boolean.valueOf(nVar.f29503b));
            Pair pair6 = new Pair("sessionId", nVar.c);
            String str11 = nVar.f29504d;
            if (str11 == null) {
                str11 = "";
            }
            mapBuild = E.O(pair3, pair4, pair5, pair6, new Pair("title", str11));
        } else {
            MapBuilder mapBuilder2 = new MapBuilder();
            mapBuilder2.put(MapBundleKey.MapObjKey.OBJ_SL_INDEX, Integer.valueOf(i11));
            mapBuilder2.put("text", text);
            mapBuilder2.put("isComplete", Boolean.valueOf(z11));
            if (z12 || (mode instanceof com.ugreen.rnmodule.ear.ai.q)) {
                mapBuilder2.put("sessionId", str8);
            }
            mapBuild = mapBuilder2.build();
        }
        com.ugreen.rnmodule.ear.ai.isolate.n.d(str9, com.ugreen.rnmodule.communication.h.b(mapBuild), eventEmitter);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, String str2, ContinuationImpl continuationImpl) {
        UGRNAIAssistantController$cancelSummary$1 uGRNAIAssistantController$cancelSummary$1;
        if (continuationImpl instanceof UGRNAIAssistantController$cancelSummary$1) {
            uGRNAIAssistantController$cancelSummary$1 = (UGRNAIAssistantController$cancelSummary$1) continuationImpl;
            int i3 = uGRNAIAssistantController$cancelSummary$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uGRNAIAssistantController$cancelSummary$1.label = i3 - Integer.MIN_VALUE;
            } else {
                uGRNAIAssistantController$cancelSummary$1 = new UGRNAIAssistantController$cancelSummary$1(this, continuationImpl);
            }
        } else {
            uGRNAIAssistantController$cancelSummary$1 = new UGRNAIAssistantController$cancelSummary$1(this, continuationImpl);
        }
        Object obj = uGRNAIAssistantController$cancelSummary$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = uGRNAIAssistantController$cancelSummary$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        uGRNAIAssistantController$cancelSummary$1.label = 1;
        Object objA = this.f29565a.a(str, str2, uGRNAIAssistantController$cancelSummary$1);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) {
        UGRNAIAssistantController$cancelTranslate$1 uGRNAIAssistantController$cancelTranslate$1;
        if (continuationImpl instanceof UGRNAIAssistantController$cancelTranslate$1) {
            uGRNAIAssistantController$cancelTranslate$1 = (UGRNAIAssistantController$cancelTranslate$1) continuationImpl;
            int i3 = uGRNAIAssistantController$cancelTranslate$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uGRNAIAssistantController$cancelTranslate$1.label = i3 - Integer.MIN_VALUE;
            } else {
                uGRNAIAssistantController$cancelTranslate$1 = new UGRNAIAssistantController$cancelTranslate$1(this, continuationImpl);
            }
        } else {
            uGRNAIAssistantController$cancelTranslate$1 = new UGRNAIAssistantController$cancelTranslate$1(this, continuationImpl);
        }
        Object obj = uGRNAIAssistantController$cancelTranslate$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = uGRNAIAssistantController$cancelTranslate$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        uGRNAIAssistantController$cancelTranslate$1.label = 1;
        Object objC = this.f29565a.c(uGRNAIAssistantController$cancelTranslate$1);
        return objC == coroutineSingletons ? coroutineSingletons : objC;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, Map map, ReactApplicationContext reactApplicationContext, ContinuationImpl continuationImpl) {
        UGRNAIAssistantController$init$1 uGRNAIAssistantController$init$1;
        if (continuationImpl instanceof UGRNAIAssistantController$init$1) {
            uGRNAIAssistantController$init$1 = (UGRNAIAssistantController$init$1) continuationImpl;
            int i3 = uGRNAIAssistantController$init$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uGRNAIAssistantController$init$1.label = i3 - Integer.MIN_VALUE;
            } else {
                uGRNAIAssistantController$init$1 = new UGRNAIAssistantController$init$1(this, continuationImpl);
            }
        } else {
            uGRNAIAssistantController$init$1 = new UGRNAIAssistantController$init$1(this, continuationImpl);
        }
        Object obj = uGRNAIAssistantController$init$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = uGRNAIAssistantController$init$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        uGRNAIAssistantController$init$1.label = 1;
        Object objF = this.f29565a.f(str, map, reactApplicationContext, uGRNAIAssistantController$init$1);
        return objF == coroutineSingletons ? coroutineSingletons : objF;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ContinuationImpl continuationImpl) {
        UGRNAIAssistantController$pauseRecording$1 uGRNAIAssistantController$pauseRecording$1;
        if (continuationImpl instanceof UGRNAIAssistantController$pauseRecording$1) {
            uGRNAIAssistantController$pauseRecording$1 = (UGRNAIAssistantController$pauseRecording$1) continuationImpl;
            int i3 = uGRNAIAssistantController$pauseRecording$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uGRNAIAssistantController$pauseRecording$1.label = i3 - Integer.MIN_VALUE;
            } else {
                uGRNAIAssistantController$pauseRecording$1 = new UGRNAIAssistantController$pauseRecording$1(this, continuationImpl);
            }
        } else {
            uGRNAIAssistantController$pauseRecording$1 = new UGRNAIAssistantController$pauseRecording$1(this, continuationImpl);
        }
        Object obj = uGRNAIAssistantController$pauseRecording$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = uGRNAIAssistantController$pauseRecording$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        uGRNAIAssistantController$pauseRecording$1.label = 1;
        Object objG = this.f29565a.g(uGRNAIAssistantController$pauseRecording$1);
        return objG == coroutineSingletons ? coroutineSingletons : objG;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ContinuationImpl continuationImpl) {
        UGRNAIAssistantController$resumeRecording$1 uGRNAIAssistantController$resumeRecording$1;
        if (continuationImpl instanceof UGRNAIAssistantController$resumeRecording$1) {
            uGRNAIAssistantController$resumeRecording$1 = (UGRNAIAssistantController$resumeRecording$1) continuationImpl;
            int i3 = uGRNAIAssistantController$resumeRecording$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uGRNAIAssistantController$resumeRecording$1.label = i3 - Integer.MIN_VALUE;
            } else {
                uGRNAIAssistantController$resumeRecording$1 = new UGRNAIAssistantController$resumeRecording$1(this, continuationImpl);
            }
        } else {
            uGRNAIAssistantController$resumeRecording$1 = new UGRNAIAssistantController$resumeRecording$1(this, continuationImpl);
        }
        Object obj = uGRNAIAssistantController$resumeRecording$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = uGRNAIAssistantController$resumeRecording$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        uGRNAIAssistantController$resumeRecording$1.label = 1;
        Object objK = this.f29565a.k(uGRNAIAssistantController$resumeRecording$1);
        return objK == coroutineSingletons ? coroutineSingletons : objK;
    }

    public final void f(com.ugreen.rnmodule.ear.ai.r mode, DeviceEventManagerModule.RCTDeviceEventEmitter eventEmitter) {
        kotlin.jvm.internal.h.g(mode, "mode");
        kotlin.jvm.internal.h.g(eventEmitter, "eventEmitter");
        this.f29565a.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "onAIChatStateChange";
        if (mode instanceof com.ugreen.rnmodule.ear.ai.d) {
            linkedHashMap.put("isStart", Boolean.valueOf(((com.ugreen.rnmodule.ear.ai.d) mode).f29445a));
        } else if (mode instanceof com.ugreen.rnmodule.ear.ai.c) {
            com.ugreen.rnmodule.ear.ai.c cVar = (com.ugreen.rnmodule.ear.ai.c) mode;
            linkedHashMap.put("chatId", Integer.valueOf(cVar.f29443a));
            linkedHashMap.put("text", cVar.f29444b);
            str = "onAIChatRecognize";
        } else if (mode instanceof com.ugreen.rnmodule.ear.ai.e) {
            com.ugreen.rnmodule.ear.ai.e eVar = (com.ugreen.rnmodule.ear.ai.e) mode;
            linkedHashMap.put("chatId", Integer.valueOf(eVar.f29446a));
            linkedHashMap.put("isFinish", Boolean.valueOf(eVar.f29447b));
            linkedHashMap.put("text", eVar.c);
            str = "onAIChatTranslation";
        } else if (mode instanceof com.ugreen.rnmodule.ear.ai.b) {
            linkedHashMap.put("isFinish", Boolean.TRUE);
            str = "onAIChatComplete";
        } else if (mode instanceof com.ugreen.rnmodule.ear.ai.o) {
            linkedHashMap.put("isFinish", Boolean.TRUE);
            str = "onFinishPlayWithText";
        } else if (mode instanceof com.ugreen.rnmodule.ear.ai.f) {
            double d10 = ((com.ugreen.rnmodule.ear.ai.f) mode).f29448a;
            double dN = Math.abs(d10) <= Double.MAX_VALUE ? p000a.a.n(d10, 0.0d, 1.0d) : 0.0d;
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushDouble(dN);
            eventEmitter.emit("onVolumeIntensityUpdate", writableArrayCreateArray);
            return;
        }
        com.ugreen.rnmodule.ear.ai.isolate.n.m("sendAiChat eventName=".concat(str));
        eventEmitter.emit(str, com.ugreen.rnmodule.communication.h.b(linkedHashMap));
    }

    public final void h(int i3, String message, int i10, DeviceEventManagerModule.RCTDeviceEventEmitter eventEmitter) {
        kotlin.jvm.internal.h.g(message, "message");
        kotlin.jvm.internal.h.g(eventEmitter, "eventEmitter");
        this.f29565a.getClass();
        com.ugreen.rnmodule.ear.ai.isolate.n.m("sendRecordingErrorEvent code=" + i3 + ", type=" + i10);
        ScheduledExecutorService scheduledExecutorService = com.ugreen.rnmodule.communication.h.f29430a;
        eventEmitter.emit("onAIActionError", com.ugreen.rnmodule.communication.h.b(E.O(new Pair(TmpConstant.PAYLOAD_CODE, Integer.valueOf(i3)), new Pair("message", message), new Pair("type", Integer.valueOf(i10)))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(boolean z10, ContinuationImpl continuationImpl) {
        UGRNAIAssistantController$stopAiChat$1 uGRNAIAssistantController$stopAiChat$1;
        if (continuationImpl instanceof UGRNAIAssistantController$stopAiChat$1) {
            uGRNAIAssistantController$stopAiChat$1 = (UGRNAIAssistantController$stopAiChat$1) continuationImpl;
            int i3 = uGRNAIAssistantController$stopAiChat$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uGRNAIAssistantController$stopAiChat$1.label = i3 - Integer.MIN_VALUE;
            } else {
                uGRNAIAssistantController$stopAiChat$1 = new UGRNAIAssistantController$stopAiChat$1(this, continuationImpl);
            }
        } else {
            uGRNAIAssistantController$stopAiChat$1 = new UGRNAIAssistantController$stopAiChat$1(this, continuationImpl);
        }
        Object obj = uGRNAIAssistantController$stopAiChat$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = uGRNAIAssistantController$stopAiChat$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        uGRNAIAssistantController$stopAiChat$1.label = 1;
        Object objS = this.f29565a.s(z10, uGRNAIAssistantController$stopAiChat$1);
        return objS == coroutineSingletons ? coroutineSingletons : objS;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(int i3, int i10, ContinuationImpl continuationImpl) {
        UGRNAIAssistantController$stopRecording$1 uGRNAIAssistantController$stopRecording$1;
        if (continuationImpl instanceof UGRNAIAssistantController$stopRecording$1) {
            uGRNAIAssistantController$stopRecording$1 = (UGRNAIAssistantController$stopRecording$1) continuationImpl;
            int i11 = uGRNAIAssistantController$stopRecording$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                uGRNAIAssistantController$stopRecording$1.label = i11 - Integer.MIN_VALUE;
            } else {
                uGRNAIAssistantController$stopRecording$1 = new UGRNAIAssistantController$stopRecording$1(this, continuationImpl);
            }
        } else {
            uGRNAIAssistantController$stopRecording$1 = new UGRNAIAssistantController$stopRecording$1(this, continuationImpl);
        }
        Object obj = uGRNAIAssistantController$stopRecording$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = uGRNAIAssistantController$stopRecording$1.label;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        uGRNAIAssistantController$stopRecording$1.label = 1;
        Object objT = this.f29565a.t(i3, i10, uGRNAIAssistantController$stopRecording$1);
        return objT == coroutineSingletons ? coroutineSingletons : objT;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(ContinuationImpl continuationImpl) {
        UGRNAIAssistantController$stopTTS$1 uGRNAIAssistantController$stopTTS$1;
        if (continuationImpl instanceof UGRNAIAssistantController$stopTTS$1) {
            uGRNAIAssistantController$stopTTS$1 = (UGRNAIAssistantController$stopTTS$1) continuationImpl;
            int i3 = uGRNAIAssistantController$stopTTS$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uGRNAIAssistantController$stopTTS$1.label = i3 - Integer.MIN_VALUE;
            } else {
                uGRNAIAssistantController$stopTTS$1 = new UGRNAIAssistantController$stopTTS$1(this, continuationImpl);
            }
        } else {
            uGRNAIAssistantController$stopTTS$1 = new UGRNAIAssistantController$stopTTS$1(this, continuationImpl);
        }
        Object obj = uGRNAIAssistantController$stopTTS$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = uGRNAIAssistantController$stopTTS$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        uGRNAIAssistantController$stopTTS$1.label = 1;
        Object objU = this.f29565a.u(uGRNAIAssistantController$stopTTS$1);
        return objU == coroutineSingletons ? coroutineSingletons : objU;
    }
}
