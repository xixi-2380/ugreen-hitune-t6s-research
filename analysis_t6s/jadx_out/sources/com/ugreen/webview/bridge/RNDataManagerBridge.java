package com.ugreen.webview.bridge;

import Wb.c;
import com.ugreen.common.exce.AppException;
import kotlin.Metadata;
import kotlin.collections.t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;
import org.json.JSONObject;
import p281x9.r;
import p281x9.s;
import p281x9.u;
import p281x9.v;
import p281x9.w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u000e\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0011\u0010\nJ\u0018\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0012\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/ugreen/webview/bridge/RNDataManagerBridge;", "Lcom/ugreen/webview/bridge/BaseDataManagerBridge;", "", "Lkotlin/Function1;", "Lkotlin/m;", "postToWeb", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "event", "onReceive", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "init", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAudioRecordStats", "params", "Lx9/w;", "getMaxNameIndex", "insertAudioRecord", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RNDataManagerBridge extends BaseDataManagerBridge<String> {

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.RNDataManagerBridge$getMaxNameIndex$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.RNDataManagerBridge", f = "RNDataManagerBridge.kt", l = {32}, m = "getMaxNameIndex")
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RNDataManagerBridge.this.getMaxNameIndex(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RNDataManagerBridge(Function1 postToWeb) {
        super(postToWeb);
        h.g(postToWeb, "postToWeb");
    }

    public final Object getAudioRecordStats(Continuation<Object> continuation) {
        return getRecordOperation().stats(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getMaxNameIndex(String str, Continuation<? super w> continuation) throws AppException {
        AnonymousClass1 anonymousClass1;
        w wVar;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            f.b(obj);
            Integer num = new Integer(new JSONObject(str).optInt("type", -1));
            Object obj2 = null;
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                int iIntValue = num.intValue();
                for (Object obj3 : t.b0(u.f38454b, r.f38451b, v.f38455b, s.f38452b, p281x9.t.f38453b)) {
                    if (((w) obj3).f38456a == iIntValue) {
                        obj2 = obj3;
                        break;
                    }
                }
                wVar = (w) obj2;
                if (wVar != null) {
                    RecordOperation recordOperation = getRecordOperation();
                    anonymousClass1.L$0 = wVar;
                    anonymousClass1.label = 1;
                    if (recordOperation.maxNameIndex(wVar, anonymousClass1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            throw new AppException("query fail: type is null");
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        wVar = (w) anonymousClass1.L$0;
        f.b(obj);
        if (wVar != null) {
            return wVar;
        }
        throw new AppException("query fail: type is null");
    }

    public final Object init(Continuation<Object> continuation) {
        return new Object();
    }

    public final Object insertAudioRecord(String str, Continuation<? super m> continuation) {
        return m.f33901a;
    }

    @Override // com.ugreen.webview.bridge.BaseDataManagerBridge
    public /* bridge */ /* synthetic */ Object onReceive(String str, Continuation continuation) {
        return onReceive2(str, (Continuation<? super m>) continuation);
    }

    /* JADX INFO: renamed from: onReceive, reason: avoid collision after fix types in other method */
    public Object onReceive2(String str, Continuation<? super m> continuation) {
        return m.f33901a;
    }
}
