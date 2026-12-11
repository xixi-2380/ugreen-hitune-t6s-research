package com.ugreen.webview;

import Wb.c;
import android.content.Context;
import com.quick.qt.analytics.pro.j;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.data.OtaInfo;
import com.ugreen.data.Resources;
import com.ugreen.net.b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u000bJ\"\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\r\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u000bJ.\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\b0\u00072\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0011H\u0086@¢\u0006\u0002\u0010\u0012J.\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/ugreen/webview/WebRepository;", "", "<init>", "()V", "TAG", "", "getProductResources", "Lcom/ugreen/data/HttpResult;", "Lcom/ugreen/data/BaseResponse;", "Lcom/ugreen/data/Resources;", "resourcesId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getIntor", "resorseId", "getOTA", "Lcom/ugreen/data/OtaInfo;", "otaInfoRequest", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPrivateKeySidInfo", "", j.al, "Landroid/content/Context;", "deviceName", "mac", "userId", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebRepository {
    private final String TAG = "WebRepository";

    /* JADX INFO: renamed from: com.ugreen.webview.WebRepository$getIntor$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.WebRepository", f = "WebRepository.kt", l = {21}, m = "getIntor")
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebRepository.this.getIntor(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.WebRepository$getOTA$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.WebRepository", f = "WebRepository.kt", l = {28}, m = "getOTA")
    public static final class C17271 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C17271(Continuation<? super C17271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebRepository.this.getOTA(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.WebRepository$getProductResources$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.WebRepository", f = "WebRepository.kt", l = {14}, m = "getProductResources")
    public static final class C17281 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C17281(Continuation<? super C17281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebRepository.this.getProductResources(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getIntor(String str, Continuation<? super HttpResult<BaseResponse<Resources>>> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objW = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            f.b(objW);
            anonymousClass1.label = 1;
            objW = b.w(str, anonymousClass1);
            if (objW == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(objW);
        }
        HttpResult httpResult = (HttpResult) objW;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getOTA(Map<String, ? extends Object> map, Continuation<? super HttpResult<BaseResponse<OtaInfo>>> continuation) {
        C17271 c17271;
        if (continuation instanceof C17271) {
            c17271 = (C17271) continuation;
            int i3 = c17271.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c17271.label = i3 - Integer.MIN_VALUE;
            } else {
                c17271 = new C17271(continuation);
            }
        } else {
            c17271 = new C17271(continuation);
        }
        Object objB = c17271.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c17271.label;
        if (i10 == 0) {
            f.b(objB);
            c17271.label = 1;
            objB = b.B(map, c17271);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(objB);
        }
        HttpResult httpResult = (HttpResult) objB;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Object getPrivateKeySidInfo(Context context, String str, String str2, String str3, Continuation<? super Boolean> continuation) {
        boolean z10 = l.f27667a;
        Log.i(this.TAG, "getPrivateKeySidInfo disabled in webView, AI auth routed via rnmodule/aiisolate");
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getProductResources(String str, Continuation<? super HttpResult<BaseResponse<Resources>>> continuation) {
        C17281 c17281;
        if (continuation instanceof C17281) {
            c17281 = (C17281) continuation;
            int i3 = c17281.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c17281.label = i3 - Integer.MIN_VALUE;
            } else {
                c17281 = new C17281(continuation);
            }
        } else {
            c17281 = new C17281(continuation);
        }
        Object objF = c17281.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c17281.label;
        if (i10 == 0) {
            f.b(objF);
            c17281.label = 1;
            objF = b.F(str, c17281);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(objF);
        }
        HttpResult httpResult = (HttpResult) objF;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }
}
