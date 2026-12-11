package com.ugreen.rnmodule.ear.ai.isolate;

import android.content.Context;
import androidx.appcompat.widget.d1;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.google.protobuf.DescriptorProtos;
import com.tencent.mars.xlog.Log;
import com.ugreen.aiaudio.contract.AiLanguageFunction;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.N;
import com.ugreen.aiaudio.contract.r;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C2128q;
import kotlinx.coroutines.D;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.L0;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L0 f29489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L0 f29490b;
    public x0 c;

    public n() {
        L0 l0A = AbstractC2086k.a(0, 64, BufferOverflow.DROP_OLDEST);
        this.f29489a = l0A;
        this.f29490b = l0A;
    }

    public static void d(String str, WritableMap writableMap, DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter) throws Throwable {
        Object objM708constructorimpl;
        m("rn_event_emit_start,eventName=".concat(str));
        try {
            rCTDeviceEventEmitter.emit(str, writableMap);
            objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        if (Result.m715isSuccessimpl(objM708constructorimpl)) {
            m("rn_event_emit_returned,eventName=" + str + ",success=true");
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            return;
        }
        m("rn_event_emit_returned,eventName=" + str + ",success=false,errorType=" + thM711exceptionOrNullimpl.getClass().getSimpleName());
        throw thM711exceptionOrNullimpl;
    }

    public static void l(int i3, String message, DeviceEventManagerModule.RCTDeviceEventEmitter eventEmitter) {
        kotlin.jvm.internal.h.g(message, "message");
        kotlin.jvm.internal.h.g(eventEmitter, "eventEmitter");
        m("sendAuthenticationState: state=" + i3 + ", message=" + message);
        LinkedHashMap linkedHashMapP = E.P(new Pair("state", Integer.valueOf(i3)));
        if (message.length() > 0) {
            linkedHashMapP.put("message", message);
        }
        eventEmitter.emit("onAuthentication", com.ugreen.rnmodule.communication.h.b(linkedHashMapP));
    }

    public static void m(String str) {
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("UnifiedAiController", str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, String str2, ContinuationImpl continuationImpl) {
        UnifiedAiAssistantController$cancelSummary$1 unifiedAiAssistantController$cancelSummary$1;
        if (continuationImpl instanceof UnifiedAiAssistantController$cancelSummary$1) {
            unifiedAiAssistantController$cancelSummary$1 = (UnifiedAiAssistantController$cancelSummary$1) continuationImpl;
            int i3 = unifiedAiAssistantController$cancelSummary$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                unifiedAiAssistantController$cancelSummary$1.label = i3 - Integer.MIN_VALUE;
            } else {
                unifiedAiAssistantController$cancelSummary$1 = new UnifiedAiAssistantController$cancelSummary$1(this, continuationImpl);
            }
        } else {
            unifiedAiAssistantController$cancelSummary$1 = new UnifiedAiAssistantController$cancelSummary$1(this, continuationImpl);
        }
        Object obj = unifiedAiAssistantController$cancelSummary$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = unifiedAiAssistantController$cancelSummary$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
        if (cVar == null) {
            return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("IsolateAiProvider not registered")));
        }
        x0 x0Var = this.c;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.c = null;
        unifiedAiAssistantController$cancelSummary$1.label = 1;
        Object objL = cVar.f27486a.l(str, str2, unifiedAiAssistantController$cancelSummary$1);
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objL == coroutineSingletons ? coroutineSingletons : objL;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) {
        UnifiedAiAssistantController$cancelTranscribe$1 unifiedAiAssistantController$cancelTranscribe$1;
        if (continuationImpl instanceof UnifiedAiAssistantController$cancelTranscribe$1) {
            unifiedAiAssistantController$cancelTranscribe$1 = (UnifiedAiAssistantController$cancelTranscribe$1) continuationImpl;
            int i3 = unifiedAiAssistantController$cancelTranscribe$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                unifiedAiAssistantController$cancelTranscribe$1.label = i3 - Integer.MIN_VALUE;
            } else {
                unifiedAiAssistantController$cancelTranscribe$1 = new UnifiedAiAssistantController$cancelTranscribe$1(this, continuationImpl);
            }
        } else {
            unifiedAiAssistantController$cancelTranscribe$1 = new UnifiedAiAssistantController$cancelTranscribe$1(this, continuationImpl);
        }
        Object obj = unifiedAiAssistantController$cancelTranscribe$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = unifiedAiAssistantController$cancelTranscribe$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
        if (cVar == null) {
            return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("IsolateAiProvider not registered")));
        }
        unifiedAiAssistantController$cancelTranscribe$1.label = 1;
        Object objM = cVar.f27486a.m(unifiedAiAssistantController$cancelTranscribe$1);
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objM == coroutineSingletons ? coroutineSingletons : objM;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ContinuationImpl continuationImpl) {
        UnifiedAiAssistantController$cancelTranslate$1 unifiedAiAssistantController$cancelTranslate$1;
        if (continuationImpl instanceof UnifiedAiAssistantController$cancelTranslate$1) {
            unifiedAiAssistantController$cancelTranslate$1 = (UnifiedAiAssistantController$cancelTranslate$1) continuationImpl;
            int i3 = unifiedAiAssistantController$cancelTranslate$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                unifiedAiAssistantController$cancelTranslate$1.label = i3 - Integer.MIN_VALUE;
            } else {
                unifiedAiAssistantController$cancelTranslate$1 = new UnifiedAiAssistantController$cancelTranslate$1(this, continuationImpl);
            }
        } else {
            unifiedAiAssistantController$cancelTranslate$1 = new UnifiedAiAssistantController$cancelTranslate$1(this, continuationImpl);
        }
        Object obj = unifiedAiAssistantController$cancelTranslate$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = unifiedAiAssistantController$cancelTranslate$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
        if (cVar == null) {
            return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("IsolateAiProvider not registered")));
        }
        unifiedAiAssistantController$cancelTranslate$1.label = 1;
        Object objN = cVar.f27486a.n(unifiedAiAssistantController$cancelTranslate$1);
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objN == coroutineSingletons ? coroutineSingletons : objN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(int i3, String str, ContinuationImpl continuationImpl) {
        UnifiedAiAssistantController$getDeviceAiUsageMonthly$1 unifiedAiAssistantController$getDeviceAiUsageMonthly$1;
        if (continuationImpl instanceof UnifiedAiAssistantController$getDeviceAiUsageMonthly$1) {
            unifiedAiAssistantController$getDeviceAiUsageMonthly$1 = (UnifiedAiAssistantController$getDeviceAiUsageMonthly$1) continuationImpl;
            int i10 = unifiedAiAssistantController$getDeviceAiUsageMonthly$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                unifiedAiAssistantController$getDeviceAiUsageMonthly$1.label = i10 - Integer.MIN_VALUE;
            } else {
                unifiedAiAssistantController$getDeviceAiUsageMonthly$1 = new UnifiedAiAssistantController$getDeviceAiUsageMonthly$1(this, continuationImpl);
            }
        } else {
            unifiedAiAssistantController$getDeviceAiUsageMonthly$1 = new UnifiedAiAssistantController$getDeviceAiUsageMonthly$1(this, continuationImpl);
        }
        Object objF = unifiedAiAssistantController$getDeviceAiUsageMonthly$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = unifiedAiAssistantController$getDeviceAiUsageMonthly$1.label;
        if (i11 == 0) {
            kotlin.f.b(objF);
            com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
            if (cVar != null) {
                unifiedAiAssistantController$getDeviceAiUsageMonthly$1.label = 1;
                c cVar2 = cVar.f27486a;
                cVar2.getClass();
                objF = cVar2.F(i3, "getDeviceAiUsageMonthly", new FacadeBackedIsolateAiProvider$getDeviceAiUsageMonthly$2(str, null), unifiedAiAssistantController$getDeviceAiUsageMonthly$1);
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return new com.ugreen.aiaudio.contract.E(new r("IsolateAiProvider not registered"));
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(objF);
        G g3 = (G) objF;
        if (g3 != null) {
            return g3;
        }
        return new com.ugreen.aiaudio.contract.E(new r("IsolateAiProvider not registered"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, Map map, Context context, ContinuationImpl continuationImpl) {
        UnifiedAiAssistantController$init$1 unifiedAiAssistantController$init$1;
        if (continuationImpl instanceof UnifiedAiAssistantController$init$1) {
            unifiedAiAssistantController$init$1 = (UnifiedAiAssistantController$init$1) continuationImpl;
            int i3 = unifiedAiAssistantController$init$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                unifiedAiAssistantController$init$1.label = i3 - Integer.MIN_VALUE;
            } else {
                unifiedAiAssistantController$init$1 = new UnifiedAiAssistantController$init$1(this, continuationImpl);
            }
        } else {
            unifiedAiAssistantController$init$1 = new UnifiedAiAssistantController$init$1(this, continuationImpl);
        }
        Object obj = unifiedAiAssistantController$init$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = unifiedAiAssistantController$init$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
        if (cVar == null) {
            return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("IsolateAiProvider not registered")));
        }
        com.ugreen.rnmodule.ear.ai.a aVar = new com.ugreen.rnmodule.ear.ai.a(str, E.Q(map, E.N(new Pair(com.quick.qt.analytics.pro.j.al, context))));
        unifiedAiAssistantController$init$1.label = 1;
        Object objQ = cVar.f27486a.q(aVar, unifiedAiAssistantController$init$1);
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objQ == coroutineSingletons ? coroutineSingletons : objQ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(ContinuationImpl continuationImpl) {
        UnifiedAiAssistantController$pauseRecording$1 unifiedAiAssistantController$pauseRecording$1;
        if (continuationImpl instanceof UnifiedAiAssistantController$pauseRecording$1) {
            unifiedAiAssistantController$pauseRecording$1 = (UnifiedAiAssistantController$pauseRecording$1) continuationImpl;
            int i3 = unifiedAiAssistantController$pauseRecording$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                unifiedAiAssistantController$pauseRecording$1.label = i3 - Integer.MIN_VALUE;
            } else {
                unifiedAiAssistantController$pauseRecording$1 = new UnifiedAiAssistantController$pauseRecording$1(this, continuationImpl);
            }
        } else {
            unifiedAiAssistantController$pauseRecording$1 = new UnifiedAiAssistantController$pauseRecording$1(this, continuationImpl);
        }
        Object obj = unifiedAiAssistantController$pauseRecording$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = unifiedAiAssistantController$pauseRecording$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
        if (cVar == null) {
            return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("IsolateAiProvider not registered")));
        }
        unifiedAiAssistantController$pauseRecording$1.label = 1;
        Object objW = cVar.f27486a.w(unifiedAiAssistantController$pauseRecording$1);
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objW == coroutineSingletons ? coroutineSingletons : objW;
    }

    public final void h(B b10, int i3, String str, String str2) {
        com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
        if (cVar == null) {
            return;
        }
        x0 x0Var = this.c;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.c = D.A(b10, null, null, new UnifiedAiAssistantController$playTTS$1(cVar, i3, str, str2, this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(int i3, AiLanguageFunction aiLanguageFunction, ContinuationImpl continuationImpl) {
        UnifiedAiAssistantController$queryLanguageList$1 unifiedAiAssistantController$queryLanguageList$1;
        if (continuationImpl instanceof UnifiedAiAssistantController$queryLanguageList$1) {
            unifiedAiAssistantController$queryLanguageList$1 = (UnifiedAiAssistantController$queryLanguageList$1) continuationImpl;
            int i10 = unifiedAiAssistantController$queryLanguageList$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                unifiedAiAssistantController$queryLanguageList$1.label = i10 - Integer.MIN_VALUE;
            } else {
                unifiedAiAssistantController$queryLanguageList$1 = new UnifiedAiAssistantController$queryLanguageList$1(this, continuationImpl);
            }
        } else {
            unifiedAiAssistantController$queryLanguageList$1 = new UnifiedAiAssistantController$queryLanguageList$1(this, continuationImpl);
        }
        Object objF = unifiedAiAssistantController$queryLanguageList$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = unifiedAiAssistantController$queryLanguageList$1.label;
        if (i11 == 0) {
            kotlin.f.b(objF);
            com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
            if (cVar != null) {
                unifiedAiAssistantController$queryLanguageList$1.label = 1;
                c cVar2 = cVar.f27486a;
                cVar2.getClass();
                objF = cVar2.F(i3, "queryLanguageList", new FacadeBackedIsolateAiProvider$queryLanguageList$2(aiLanguageFunction, null), unifiedAiAssistantController$queryLanguageList$1);
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return new com.ugreen.aiaudio.contract.E(new r("IsolateAiProvider not registered"));
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(objF);
        G g3 = (G) objF;
        if (g3 != null) {
            return g3;
        }
        return new com.ugreen.aiaudio.contract.E(new r("IsolateAiProvider not registered"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(int i3, String str, ContinuationImpl continuationImpl) {
        UnifiedAiAssistantController$querySummaryTemplatesList$1 unifiedAiAssistantController$querySummaryTemplatesList$1;
        if (continuationImpl instanceof UnifiedAiAssistantController$querySummaryTemplatesList$1) {
            unifiedAiAssistantController$querySummaryTemplatesList$1 = (UnifiedAiAssistantController$querySummaryTemplatesList$1) continuationImpl;
            int i10 = unifiedAiAssistantController$querySummaryTemplatesList$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                unifiedAiAssistantController$querySummaryTemplatesList$1.label = i10 - Integer.MIN_VALUE;
            } else {
                unifiedAiAssistantController$querySummaryTemplatesList$1 = new UnifiedAiAssistantController$querySummaryTemplatesList$1(this, continuationImpl);
            }
        } else {
            unifiedAiAssistantController$querySummaryTemplatesList$1 = new UnifiedAiAssistantController$querySummaryTemplatesList$1(this, continuationImpl);
        }
        Object objF = unifiedAiAssistantController$querySummaryTemplatesList$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = unifiedAiAssistantController$querySummaryTemplatesList$1.label;
        if (i11 == 0) {
            kotlin.f.b(objF);
            com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
            if (cVar != null) {
                unifiedAiAssistantController$querySummaryTemplatesList$1.label = 1;
                c cVar2 = cVar.f27486a;
                cVar2.getClass();
                objF = cVar2.F(i3, "querySummaryTemplatesList", new FacadeBackedIsolateAiProvider$querySummaryTemplatesList$2(str, null), unifiedAiAssistantController$querySummaryTemplatesList$1);
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return new com.ugreen.aiaudio.contract.E(new r("IsolateAiProvider not registered"));
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(objF);
        G g3 = (G) objF;
        if (g3 != null) {
            return g3;
        }
        return new com.ugreen.aiaudio.contract.E(new r("IsolateAiProvider not registered"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(ContinuationImpl continuationImpl) {
        UnifiedAiAssistantController$resumeRecording$1 unifiedAiAssistantController$resumeRecording$1;
        if (continuationImpl instanceof UnifiedAiAssistantController$resumeRecording$1) {
            unifiedAiAssistantController$resumeRecording$1 = (UnifiedAiAssistantController$resumeRecording$1) continuationImpl;
            int i3 = unifiedAiAssistantController$resumeRecording$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                unifiedAiAssistantController$resumeRecording$1.label = i3 - Integer.MIN_VALUE;
            } else {
                unifiedAiAssistantController$resumeRecording$1 = new UnifiedAiAssistantController$resumeRecording$1(this, continuationImpl);
            }
        } else {
            unifiedAiAssistantController$resumeRecording$1 = new UnifiedAiAssistantController$resumeRecording$1(this, continuationImpl);
        }
        Object obj = unifiedAiAssistantController$resumeRecording$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = unifiedAiAssistantController$resumeRecording$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
        if (cVar == null) {
            return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("IsolateAiProvider not registered")));
        }
        unifiedAiAssistantController$resumeRecording$1.label = 1;
        Object objY = cVar.f27486a.y(unifiedAiAssistantController$resumeRecording$1);
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objY == coroutineSingletons ? coroutineSingletons : objY;
    }

    public final boolean n(B b10, boolean z10) {
        com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
        if (cVar == null) {
            return false;
        }
        x0 x0Var = this.c;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.c = D.A(b10, null, null, new UnifiedAiAssistantController$startAiChat$1(cVar, z10, this, null), 3);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object o(DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter, ContinuationImpl continuationImpl) {
        UnifiedAiAssistantController$startAuthentication$1 unifiedAiAssistantController$startAuthentication$1;
        boolean zContains;
        DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter2;
        d dVar;
        Object value;
        if (continuationImpl instanceof UnifiedAiAssistantController$startAuthentication$1) {
            unifiedAiAssistantController$startAuthentication$1 = (UnifiedAiAssistantController$startAuthentication$1) continuationImpl;
            int i3 = unifiedAiAssistantController$startAuthentication$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                unifiedAiAssistantController$startAuthentication$1.label = i3 - Integer.MIN_VALUE;
            } else {
                unifiedAiAssistantController$startAuthentication$1 = new UnifiedAiAssistantController$startAuthentication$1(this, continuationImpl);
            }
        } else {
            unifiedAiAssistantController$startAuthentication$1 = new UnifiedAiAssistantController$startAuthentication$1(this, continuationImpl);
        }
        Object obj = unifiedAiAssistantController$startAuthentication$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = unifiedAiAssistantController$startAuthentication$1.label;
        Object[] objArr = 0;
        if (i10 == 0) {
            kotlin.f.b(obj);
            com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
            int iP = cVar != null ? cVar.f27486a.p() : -1;
            if (cVar != null) {
                c cVar2 = cVar.f27486a;
                cVar2.getClass();
                G gD0 = com.ugreen.unisdk.h6magic.custom.ota.a.d0(iP);
                if (gD0 instanceof F) {
                    String str = ((N) ((F) gD0).f26982a).f27012a;
                    zContains = cVar2.f29466h.contains(new N(str));
                    cVar2.s(AiBridgeLogLevel.INFO, "shouldUseAgentAuth: target=" + str + ", useAgentAuth=" + zContains, null);
                } else {
                    if (!(gD0 instanceof com.ugreen.aiaudio.contract.E)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    cVar2.s(AiBridgeLogLevel.WARN, d1.m(iP, "shouldUseAgentAuth: unknown legacyType=", ", useAgentAuth=false"), "AI_CONFIG_REJECTED");
                    zContains = false;
                }
                if (zContains) {
                    unifiedAiAssistantController$startAuthentication$1.L$0 = rCTDeviceEventEmitter;
                    unifiedAiAssistantController$startAuthentication$1.L$1 = cVar;
                    unifiedAiAssistantController$startAuthentication$1.label = 1;
                    Object objH = cVar.f27486a.h(unifiedAiAssistantController$startAuthentication$1);
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objH == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    rCTDeviceEventEmitter2 = rCTDeviceEventEmitter;
                    dVar = cVar;
                    value = objH;
                }
                return kotlin.m.f33901a;
            }
            if (com.th3rdwave.safeareacontext.g.c == null) {
                com.th3rdwave.safeareacontext.g.c = new com.ugreen.unisdk.h6magic.jl.operate.c(5, (boolean) (objArr == true ? 1 : 0));
            }
            return kotlin.m.f33901a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dVar = (d) unifiedAiAssistantController$startAuthentication$1.L$1;
        rCTDeviceEventEmitter2 = (DeviceEventManagerModule.RCTDeviceEventEmitter) unifiedAiAssistantController$startAuthentication$1.L$0;
        kotlin.f.b(obj);
        value = ((Result) obj).getValue();
        if (Result.m715isSuccessimpl(value)) {
            l(0, "", rCTDeviceEventEmitter2);
        } else {
            p116i9.a aVarD = dVar.d();
            int i11 = aVarD != null ? aVarD.f31135b : 0;
            if (i11 != 517 && i11 != 518 && i11 != 519) {
                i11 = 501;
            }
            String str2 = aVarD != null ? aVarD.c : null;
            l(i11, str2 != null ? str2 : "", rCTDeviceEventEmitter2);
        }
        return kotlin.m.f33901a;
    }

    public final Object p(B b10, ReactApplicationContext reactApplicationContext, int i3, int i10, String str, String str2, SuspendLambda suspendLambda) {
        com.ugreen.rnmodule.rn.h hVar;
        com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
        boolean z10 = true;
        if (cVar == null) {
            return new Integer(1);
        }
        int iP = cVar.f27486a.p();
        c cVar2 = cVar.f27486a;
        cVar2.getClass();
        G gD0 = com.ugreen.unisdk.h6magic.custom.ota.a.d0(iP);
        if (gD0 instanceof F) {
            String str3 = ((N) ((F) gD0).f26982a).f27012a;
            boolean zBooleanValue = ((Boolean) cVar2.f29467i.invoke(new N(str3), Integer.valueOf(i10))).booleanValue();
            AiBridgeLogLevel aiBridgeLogLevel = AiBridgeLogLevel.INFO;
            StringBuilder sbQ = D0.c.q("requiresMicPermission: target=", i10, str3, ", sourceType=", ", requiresPermission=");
            sbQ.append(zBooleanValue);
            cVar2.s(aiBridgeLogLevel, sbQ.toString(), null);
            z10 = zBooleanValue;
        } else {
            if (!(gD0 instanceof com.ugreen.aiaudio.contract.E)) {
                throw new NoWhenBranchMatchedException();
            }
            cVar2.s(AiBridgeLogLevel.WARN, d1.l(iP, i10, "requiresMicPermission: unknown legacyType=", ", sourceType=", ", requiresPermission=true"), "AI_CONFIG_REJECTED");
        }
        if (!z10 || com.ugreen.common.utils.n.c(reactApplicationContext)) {
            C2128q c2128qB = D.b();
            x0 x0Var = this.c;
            if (x0Var != null) {
                x0Var.a(null);
            }
            this.c = D.A(b10, null, null, new UnifiedAiAssistantController$startRecording$2(this, str, str2, i3, i10, cVar, reactApplicationContext, c2128qB, null), 3);
            Object objA = c2128qB.A(suspendLambda);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return objA;
        }
        m("startRecording: mic permission missing, requesting...");
        if (com.th3rdwave.safeareacontext.g.c == null) {
            com.th3rdwave.safeareacontext.g.c = new com.ugreen.unisdk.h6magic.jl.operate.c(5, false);
        }
        com.ugreen.unisdk.h6magic.jl.operate.c cVar3 = com.th3rdwave.safeareacontext.g.c;
        if (cVar3 != null && (hVar = (com.ugreen.rnmodule.rn.h) cVar3.c) != null) {
            hVar.invoke();
        }
        return new Integer(DescriptorProtos.Edition.EDITION_LEGACY_VALUE);
    }

    public final void q(B b10, String str, String str2, String str3, String str4, String str5, int i3) {
        com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
        if (cVar == null) {
            return;
        }
        x0 x0Var = this.c;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.c = D.A(b10, null, null, new UnifiedAiAssistantController$startSummary$1(cVar, str, str2, str3, str4, str5, i3, this, null), 3);
    }

    public final void r(B b10, String str, String str2, String str3) {
        com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
        if (cVar == null) {
            return;
        }
        x0 x0Var = this.c;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.c = D.A(b10, null, null, new UnifiedAiAssistantController$startTranslate$1(cVar, str, str2, str3, this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(boolean z10, ContinuationImpl continuationImpl) {
        UnifiedAiAssistantController$stopAiChat$1 unifiedAiAssistantController$stopAiChat$1;
        if (continuationImpl instanceof UnifiedAiAssistantController$stopAiChat$1) {
            unifiedAiAssistantController$stopAiChat$1 = (UnifiedAiAssistantController$stopAiChat$1) continuationImpl;
            int i3 = unifiedAiAssistantController$stopAiChat$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                unifiedAiAssistantController$stopAiChat$1.label = i3 - Integer.MIN_VALUE;
            } else {
                unifiedAiAssistantController$stopAiChat$1 = new UnifiedAiAssistantController$stopAiChat$1(this, continuationImpl);
            }
        } else {
            unifiedAiAssistantController$stopAiChat$1 = new UnifiedAiAssistantController$stopAiChat$1(this, continuationImpl);
        }
        Object obj = unifiedAiAssistantController$stopAiChat$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = unifiedAiAssistantController$stopAiChat$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
        if (cVar == null) {
            return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("IsolateAiProvider not registered")));
        }
        unifiedAiAssistantController$stopAiChat$1.label = 1;
        Object objA = cVar.f27486a.A(z10, unifiedAiAssistantController$stopAiChat$1);
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(int i3, int i10, ContinuationImpl continuationImpl) {
        UnifiedAiAssistantController$stopRecording$1 unifiedAiAssistantController$stopRecording$1;
        if (continuationImpl instanceof UnifiedAiAssistantController$stopRecording$1) {
            unifiedAiAssistantController$stopRecording$1 = (UnifiedAiAssistantController$stopRecording$1) continuationImpl;
            int i11 = unifiedAiAssistantController$stopRecording$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                unifiedAiAssistantController$stopRecording$1.label = i11 - Integer.MIN_VALUE;
            } else {
                unifiedAiAssistantController$stopRecording$1 = new UnifiedAiAssistantController$stopRecording$1(this, continuationImpl);
            }
        } else {
            unifiedAiAssistantController$stopRecording$1 = new UnifiedAiAssistantController$stopRecording$1(this, continuationImpl);
        }
        Object obj = unifiedAiAssistantController$stopRecording$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = unifiedAiAssistantController$stopRecording$1.label;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
        if (cVar == null) {
            return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("IsolateAiProvider not registered")));
        }
        unifiedAiAssistantController$stopRecording$1.label = 1;
        Object objB = cVar.f27486a.B(i3, i10, unifiedAiAssistantController$stopRecording$1);
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(ContinuationImpl continuationImpl) {
        UnifiedAiAssistantController$stopTTS$1 unifiedAiAssistantController$stopTTS$1;
        if (continuationImpl instanceof UnifiedAiAssistantController$stopTTS$1) {
            unifiedAiAssistantController$stopTTS$1 = (UnifiedAiAssistantController$stopTTS$1) continuationImpl;
            int i3 = unifiedAiAssistantController$stopTTS$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                unifiedAiAssistantController$stopTTS$1.label = i3 - Integer.MIN_VALUE;
            } else {
                unifiedAiAssistantController$stopTTS$1 = new UnifiedAiAssistantController$stopTTS$1(this, continuationImpl);
            }
        } else {
            unifiedAiAssistantController$stopTTS$1 = new UnifiedAiAssistantController$stopTTS$1(this, continuationImpl);
        }
        Object obj = unifiedAiAssistantController$stopTTS$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = unifiedAiAssistantController$stopTTS$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
        if (cVar == null) {
            return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("IsolateAiProvider not registered")));
        }
        unifiedAiAssistantController$stopTTS$1.label = 1;
        Object objC = cVar.f27486a.C(unifiedAiAssistantController$stopTTS$1);
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objC == coroutineSingletons ? coroutineSingletons : objC;
    }
}
