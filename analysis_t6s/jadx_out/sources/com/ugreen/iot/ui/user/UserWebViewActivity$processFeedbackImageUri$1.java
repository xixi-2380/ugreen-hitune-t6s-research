package com.ugreen.iot.ui.user;

import android.net.Uri;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.android.exoplayer2.AbstractC1141j;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.user.UserWebViewActivity$processFeedbackImageUri$1", f = "UserWebViewActivity.kt", l = {765, 779, 782}, m = "invokeSuspend")
final class UserWebViewActivity$processFeedbackImageUri$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Uri $uri;
    int label;
    final /* synthetic */ UserWebViewActivity this$0;

    /* JADX INFO: renamed from: com.ugreen.iot.ui.user.UserWebViewActivity$processFeedbackImageUri$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.iot.ui.user.UserWebViewActivity$processFeedbackImageUri$1$1", f = "UserWebViewActivity.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Uri $uri;
        int label;
        final /* synthetic */ UserWebViewActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UserWebViewActivity userWebViewActivity, Uri uri, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = userWebViewActivity;
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$uri, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            this.this$0.C(kotlin.collections.E.O(new Pair("action", "selectFeedbackImages"), new Pair(TmpConstant.PAYLOAD_CODE, new Integer(41003)), new Pair("message", D0.c.k("unsupported image format: ", this.this$0.getContentResolver().getType(this.$uri)))));
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.iot.ui.user.UserWebViewActivity$processFeedbackImageUri$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.iot.ui.user.UserWebViewActivity$processFeedbackImageUri$1$3", f = "UserWebViewActivity.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Exception $e;
        int label;
        final /* synthetic */ UserWebViewActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(UserWebViewActivity userWebViewActivity, Exception exc, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = userWebViewActivity;
            this.$e = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            UserWebViewActivity userWebViewActivity = this.this$0;
            Map mapO = kotlin.collections.E.O(new Pair("action", "selectFeedbackImages"), new Pair(TmpConstant.PAYLOAD_CODE, new Integer(41002)), new Pair("message", D0.c.k("image processing failed: ", this.$e.getMessage())));
            int i3 = UserWebViewActivity.w;
            userWebViewActivity.C(mapO);
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass3) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserWebViewActivity$processFeedbackImageUri$1(UserWebViewActivity userWebViewActivity, Uri uri, Continuation<? super UserWebViewActivity$processFeedbackImageUri$1> continuation) {
        super(2, continuation);
        this.this$0 = userWebViewActivity;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UserWebViewActivity$processFeedbackImageUri$1(this.this$0, this.$uri, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e6 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                String strW = UserWebViewActivity.w(this.this$0, this.$uri);
                if (strW == null) {
                    Zc.e eVar = kotlinx.coroutines.L.f35054a;
                    kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f35302a;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$uri, null);
                    this.label = 1;
                    if (kotlinx.coroutines.D.N(dVar, anonymousClass1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    String str = strW.equals("image/png") ? "png" : "jpg";
                    String str2 = "feedback-img-" + System.currentTimeMillis();
                    File file = new File(this.this$0.getCacheDir(), str2 + "-original." + str);
                    InputStream inputStreamOpenInputStream = this.this$0.getContentResolver().openInputStream(this.$uri);
                    if (inputStreamOpenInputStream == null) {
                        throw new IOException("Failed to open image stream");
                    }
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            Q3.l.o(inputStreamOpenInputStream, fileOutputStream);
                            fileOutputStream.close();
                            inputStreamOpenInputStream.close();
                            UserWebViewActivity userWebViewActivity = this.this$0;
                            this.label = 2;
                            if (UserWebViewActivity.x(userWebViewActivity, str2, file, strW, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                R5.a.k(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            R5.a.k(inputStreamOpenInputStream, th3);
                            throw th4;
                        }
                    }
                }
            } else {
                if (i3 == 1 || i3 == 2) {
                    kotlin.f.b(obj);
                    return mVar;
                }
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
        } catch (Exception e10) {
            boolean z10 = com.ugreen.common.l.f27667a;
            AbstractC1141j.z("processFeedbackImage error: ", e10.getMessage(), "UserWebViewActivity");
            Zc.e eVar2 = kotlinx.coroutines.L.f35054a;
            kotlinx.coroutines.android.d dVar2 = kotlinx.coroutines.internal.m.f35302a;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, e10, null);
            this.label = 3;
            if (kotlinx.coroutines.D.N(dVar2, anonymousClass3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UserWebViewActivity$processFeedbackImageUri$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
