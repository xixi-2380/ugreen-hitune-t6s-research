package com.topstep.fitcloud.sdk.v2.features.builtin.ai;

import io.reactivex.rxjava3.internal.observers.CallbackCompletableObserver;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.h;
import kotlin.m;
import p235s8.q;
import p256u8.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SpeechAigcFeature$f$d extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SpeechAigcFeature f26886a;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class b extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SpeechAigcFeature f26889a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SpeechAigcFeature speechAigcFeature) {
            super(1);
            this.f26889a = speechAigcFeature;
        }

        public final void a(String ttsData) {
            h.g(ttsData, "ttsData");
            Function1 function1 = this.f26889a.chatTTSExecutor;
            if (function1 != null) {
                function1.invoke(ttsData);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return m.f33901a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class c extends Lambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SpeechAigcFeature f26890a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SpeechAigcFeature speechAigcFeature) {
            super(2);
            this.f26890a = speechAigcFeature;
        }

        public final void a(int i3, String msg) {
            h.g(msg, "msg");
            SpeechAigcFeature.access$getAiCallback$p(this.f26890a);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) obj).intValue(), (String) obj2);
            return m.f33901a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeechAigcFeature$f$d(SpeechAigcFeature speechAigcFeature) {
        super(1);
        this.f26886a = speechAigcFeature;
    }

    public final void a(String text) {
        h.g(text, "text");
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        Integer num = (Integer) this.f26886a.connector.k.f37681b.f37670g.c;
        int iIntValue = num != null ? num.intValue() : -1;
        ref$IntRef.element = iIntValue;
        if (iIntValue == -1) {
            iIntValue = 1200;
        }
        ref$IntRef.element = iIntValue;
        if (!this.f26886a.autoSendDevice) {
            SpeechAigcFeature.access$getAiCallback$p(this.f26886a);
            return;
        }
        q qVar = this.f26886a.connector.k;
        int i3 = ref$IntRef.element;
        qVar.getClass();
        new io.reactivex.rxjava3.internal.operators.completable.a(qVar.a(text, (byte) 0, i3), io.reactivex.rxjava3.internal.functions.c.f32735f, 3).g(new CallbackCompletableObserver(f.f37831e, new M8.a(1, text, this.f26886a, ref$IntRef)));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((String) obj);
        return m.f33901a;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class a extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SpeechAigcFeature f26887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Ref$IntRef f26888b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SpeechAigcFeature speechAigcFeature, Ref$IntRef ref$IntRef, String str) {
            super(1);
            this.f26887a = speechAigcFeature;
            this.f26888b = ref$IntRef;
            this.c = str;
        }

        public final void a(String answer) {
            h.g(answer, "answer");
            q qVar = this.f26887a.connector.k;
            int i3 = this.f26888b.element;
            qVar.getClass();
            qVar.a(answer, (byte) 1, i3).g(new CallbackCompletableObserver(f.f37830d, new Q8.b(4, this.f26887a, this.c)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return m.f33901a;
        }

        public static final void a(SpeechAigcFeature this$0, String text) {
            h.g(this$0, "this$0");
            h.g(text, "$text");
            Function1 function1 = this$0.chatResultExecutor;
            if (function1 != null) {
                function1.invoke(text);
            }
        }
    }

    public static final void a(String text, SpeechAigcFeature this$0, Ref$IntRef maxResultSize) {
        h.g(text, "$text");
        h.g(this$0, "this$0");
        h.g(maxResultSize, "$maxResultSize");
        ArrayList arrayList = ChatApiHelper.f26861a;
        ChatApiHelper.c(text, new a(this$0, maxResultSize, text), new b(this$0), new c(this$0));
    }
}
