package com.ugreen.common.webbridge;

import Wb.c;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.android.exoplayer2.AbstractC1141j;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.sequences.j;
import kotlin.text.x;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class WebPromiseBridge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebView f27716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f27717b;

    /* JADX INFO: renamed from: com.ugreen.common.webbridge.WebPromiseBridge$executeNativeMethod$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @c(c = "com.ugreen.common.webbridge.WebPromiseBridge$executeNativeMethod$1", f = "WebPromiseBridge.kt", l = {UMErrorCode.E_UM_BE_FILE_OVERSIZE, 115}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $callbackId;
        final /* synthetic */ Function2 $handler;
        final /* synthetic */ String $paramsJson;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Function2 function2, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$paramsJson = str;
            this.$handler = function2;
            this.$callbackId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return WebPromiseBridge.this.new AnonymousClass1(this.$paramsJson, this.$handler, this.$callbackId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            try {
                if (i3 == 0) {
                    f.b(obj);
                    Map mapA = WebPromiseBridge.a(WebPromiseBridge.this, this.$paramsJson);
                    Function2 function2 = this.$handler;
                    this.label = 1;
                    obj = function2.invoke(mapA, this);
                    if (obj == coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i3 == 1) {
                    f.b(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = this.L$0;
                    f.b(obj);
                }
                WebPromiseBridge.this.b(obj2, this.$callbackId, false);
                return m.f33901a;
                this.L$0 = obj;
                this.label = 2;
                if (D.m(2000L, this) != coroutineSingletons) {
                    obj2 = obj;
                    WebPromiseBridge.this.b(obj2, this.$callbackId, false);
                    return m.f33901a;
                }
                return coroutineSingletons;
            } catch (Exception e10) {
                e10.printStackTrace();
                WebPromiseBridge webPromiseBridge = WebPromiseBridge.this;
                String str = this.$callbackId;
                String message = e10.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                webPromiseBridge.b(message, str, true);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    public WebPromiseBridge(WebView webView) {
        h.g(webView, "webView");
        this.f27716a = webView;
        webView.addJavascriptInterface(this, "AndroidPromise");
        this.f27717b = new LinkedHashMap();
    }

    public static final Map a(WebPromiseBridge webPromiseBridge, String str) {
        webPromiseBridge.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            h.f(itKeys, "keys(...)");
            j jVarQ = kotlin.sequences.m.Q(itKeys);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : (kotlin.sequences.a) jVarQ) {
                linkedHashMap.put(obj, jSONObject.opt((String) obj));
            }
            return linkedHashMap;
        } catch (Exception unused) {
            return E.J();
        }
    }

    public final void b(Object obj, String callbackId, boolean z10) {
        String string;
        h.g(callbackId, "callbackId");
        if (obj instanceof String) {
            string = o.C("\"", x.s0((String) obj, "\"", "\\\""), "\"");
        } else if (obj instanceof Number) {
            string = ((Number) obj).toString();
        } else if (obj instanceof Boolean) {
            string = String.valueOf(((Boolean) obj).booleanValue());
        } else if (obj == null) {
            string = TmpConstant.GROUP_ROLE_UNKNOWN;
        } else {
            try {
                string = obj.toString();
            } catch (Exception unused) {
                string = "\"" + obj + "\"";
            }
        }
        this.f27716a.evaluateJavascript(AbstractC1141j.q(d.o("window._resolvePromise('", callbackId, "', ", string, ", "), z10, ");"), new a(0));
    }

    @JavascriptInterface
    public final void executeNativeMethod(String methodName, String paramsJson, String callbackId) {
        h.g(methodName, "methodName");
        h.g(paramsJson, "paramsJson");
        h.g(callbackId, "callbackId");
        Function2 function2 = (Function2) this.f27717b.get(methodName);
        if (function2 == null) {
            b(o.C("Method '", methodName, "' not found"), callbackId, true);
            return;
        }
        Object context = this.f27716a.getContext();
        C c = context instanceof C ? (C) context : null;
        if (c != null) {
            D.A(A.h(c), null, null, new AnonymousClass1(paramsJson, function2, callbackId, null), 3);
        } else {
            b("webView context not available", callbackId, true);
        }
    }
}
