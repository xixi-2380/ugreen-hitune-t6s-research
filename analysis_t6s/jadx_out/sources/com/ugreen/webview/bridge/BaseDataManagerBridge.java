package com.ugreen.webview.bridge;

import Wb.c;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.ugreen.common.model.ToWebBean;
import com.ugreen.common.utils.g;
import com.ugreen.iot.ui.fragment.datamanager.j;
import com.ugreen.webview.DBResponseData;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.d;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00028\u0000H¦@¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/ugreen/webview/bridge/BaseDataManagerBridge;", "", "T", "Lkotlin/Function1;", "", "Lkotlin/m;", "postToWeb", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "requestId", "event", "onMessage", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onReceive", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ugreen/webview/DBResponseData;", "responseData", "toResultWeb", "(Lcom/ugreen/webview/DBResponseData;)V", "Lkotlin/jvm/functions/Function1;", "getPostToWeb", "()Lkotlin/jvm/functions/Function1;", "Lcom/ugreen/webview/bridge/RecordOperation;", "recordOperation$delegate", "Lkotlin/Lazy;", "getRecordOperation", "()Lcom/ugreen/webview/bridge/RecordOperation;", "recordOperation", "Lcom/ugreen/webview/bridge/TranslationOperation;", "translationOperation$delegate", "getTranslationOperation", "()Lcom/ugreen/webview/bridge/TranslationOperation;", "translationOperation", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseDataManagerBridge<T> {
    private final Function1 postToWeb;

    /* JADX INFO: renamed from: recordOperation$delegate, reason: from kotlin metadata */
    private final Lazy recordOperation;

    /* JADX INFO: renamed from: translationOperation$delegate, reason: from kotlin metadata */
    private final Lazy translationOperation;

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.BaseDataManagerBridge$onMessage$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.BaseDataManagerBridge", f = "BaseDataManagerBridge.kt", l = {19}, m = "onMessage")
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ BaseDataManagerBridge<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BaseDataManagerBridge<T> baseDataManagerBridge, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = baseDataManagerBridge;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.onMessage(null, null, this);
        }
    }

    public BaseDataManagerBridge(Function1 postToWeb) {
        h.g(postToWeb, "postToWeb");
        this.postToWeb = postToWeb;
        this.recordOperation = d.b(new j(20));
        this.translationOperation = d.b(new j(21));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecordOperation recordOperation_delegate$lambda$0() {
        return new RecordOperation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TranslationOperation translationOperation_delegate$lambda$1() {
        return new TranslationOperation();
    }

    public final Function1 getPostToWeb() {
        return this.postToWeb;
    }

    public final RecordOperation getRecordOperation() {
        return (RecordOperation) this.recordOperation.getValue();
    }

    public final TranslationOperation getTranslationOperation() {
        return (TranslationOperation) this.translationOperation.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object onMessage(String str, T t3, Continuation<? super m> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objM708constructorimpl;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, continuation);
        }
        Object obj = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        m mVar = m.f33901a;
        try {
            if (i10 == 0) {
                f.b(obj);
                anonymousClass1.L$0 = str;
                anonymousClass1.label = 1;
                if (onReceive(t3, anonymousClass1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) anonymousClass1.L$0;
                f.b(obj);
            }
            objM708constructorimpl = Result.m708constructorimpl(mVar);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(f.a(th));
        }
        String str2 = str;
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            String message = thM711exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            toResultWeb(new DBResponseData(str2, false, message, null, 8, null));
        }
        return mVar;
    }

    public abstract Object onReceive(T t3, Continuation<? super m> continuation);

    public final void toResultWeb(DBResponseData responseData) {
        h.g(responseData, "responseData");
        this.postToWeb.invoke(x.s0(g.m(new ToWebBean("recording-db-operation-response", responseData), true), ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, ""));
    }
}
