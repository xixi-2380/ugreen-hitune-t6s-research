package com.topstep.fitcloud.sdk.v2.features.builtin.ai;

import Ne.d;
import android.content.Context;
import androidx.compose.foundation.text.o;
import com.artillery.ctc.CtHelper;
import com.artillery.ctc.base.AsrSilkyModel;
import com.artillery.ctc.base.Audio2TextBodyRaw;
import com.artillery.ctc.base.ChatPictureRequestBody;
import com.artillery.ctc.base.ChatRequestBody;
import com.artillery.ctc.base.FunctionType;
import com.artillery.ctc.base.GPTInternalBody;
import com.artillery.ctc.base.Text2AudioSilkyBody;
import com.artillery.ctc.base.Text2AudioSilkyConfig;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.m;
import kotlin.text.q;
import kotlin.text.x;
import org.json.JSONObject;
import p256u8.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001J-\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/topstep/fitcloud/sdk/v2/features/builtin/ai/ChatApiHelper;", "", "Lkotlin/Function1;", "", "Lkotlin/m;", "doIt", az.f24034N, "startSpeechRecognition", "(Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public final class ChatApiHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f26861a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f26862b = new ArrayList();
    public static final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f26863d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class b extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f26864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function1 f26865b;
        public final /* synthetic */ Function2 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Function1 function1, Function2 function2) {
            super(1);
            this.f26864a = str;
            this.f26865b = function1;
            this.c = function2;
        }

        public final void a(String answerText) {
            kotlin.jvm.internal.h.g(answerText, "answerText");
            try {
                ChatApiHelper.f26861a.add(new ChatRequestBody.Messages(ak.f23986n, this.f26864a));
                ChatApiHelper.b("startWithGPTInternal onAiResult: ".concat(answerText));
                JSONObject jSONObject = new JSONObject(answerText);
                if (kotlin.jvm.internal.h.b(ChatApiHelper.f26863d, jSONObject.optString(MapBundleKey.MapObjKey.OBJ_QID))) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    ChatApiHelper.b("data == " + jSONObjectOptJSONObject);
                    if (jSONObjectOptJSONObject != null) {
                        ChatApiHelper.b("data.optString(answer) == " + jSONObjectOptJSONObject.optString("answer"));
                        Function1 function1 = this.f26865b;
                        String strOptString = jSONObjectOptJSONObject.optString("answer");
                        kotlin.jvm.internal.h.f(strOptString, "data.optString(\"answer\")");
                        function1.invoke(strOptString);
                    }
                }
            } catch (Exception e10) {
                ArrayList arrayList = ChatApiHelper.f26861a;
                ChatApiHelper.b("startWithGPTInternal onAiResult Exception == " + e10);
                Function2 function2 = this.c;
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                function2.invoke(9999, message);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return m.f33901a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class c extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f26866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function2 f26867b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function1 function1, Function2 function2) {
            super(1);
            this.f26866a = function1;
            this.f26867b = function2;
        }

        public final void a(String playInfo) {
            kotlin.jvm.internal.h.g(playInfo, "playInfo");
            ArrayList arrayList = ChatApiHelper.f26861a;
            ChatApiHelper.b("startWithGPTInternal onTtsResult: ".concat(playInfo));
            try {
                Function1 function1 = this.f26866a;
                String strOptString = new JSONObject(playInfo).optString("voiceUrl");
                kotlin.jvm.internal.h.f(strOptString, "JSONObject(playInfo).optString(\"voiceUrl\")");
                function1.invoke(strOptString);
            } catch (Exception e10) {
                ArrayList arrayList2 = ChatApiHelper.f26861a;
                ChatApiHelper.b("startWithGPTInternal onTtsResult Exception == " + e10);
                Function2 function2 = this.f26867b;
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                function2.invoke(9999, message);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return m.f33901a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class f extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f26868a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function1 function1) {
            super(1);
            this.f26868a = function1;
        }

        public final void a(String it) {
            kotlin.jvm.internal.h.g(it, "it");
            try {
                ArrayList arrayList = ChatApiHelper.f26861a;
                ChatApiHelper.b("text2AudioInternalByHttpOverseas == ".concat(it));
                String voiceUrl = new JSONObject(it).optString("voiceUrl");
                Function1 function1 = this.f26868a;
                kotlin.jvm.internal.h.f(voiceUrl, "voiceUrl");
                function1.invoke(voiceUrl);
            } catch (Exception unused) {
                ChatApiHelper.b("tts Exception");
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return m.f33901a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class h extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f26869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function1 f26870b;
        public final /* synthetic */ Function1 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Function1 function1, Function1 function2, Function1 function3) {
            super(1);
            this.f26869a = function1;
            this.f26870b = function2;
            this.c = function3;
        }

        public final void a(String it) {
            kotlin.jvm.internal.h.g(it, "it");
            ArrayList arrayList = ChatApiHelper.f26861a;
            ChatApiHelper.b("初始化失败 ->".concat(it));
            this.f26869a.invoke(0);
            Function1 function1 = this.f26870b;
            Boolean bool = Boolean.FALSE;
            function1.invoke(bool);
            this.c.invoke(bool);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return m.f33901a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class i extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f26871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function1 f26872b;
        public final /* synthetic */ Function1 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Function1 function1, Function1 function2, Function1 function3) {
            super(1);
            this.f26871a = function1;
            this.f26872b = function2;
            this.c = function3;
        }

        public final void a(int i3) {
            ArrayList arrayList = ChatApiHelper.f26861a;
            ChatApiHelper.b("version code == " + i3);
            String str = i3 == 0 ? "国内版本" : "国外版本";
            ArrayList arrayList2 = ChatApiHelper.f26862b;
            arrayList2.clear();
            this.f26871a.invoke(200);
            ChatApiHelper.b(arrayList2);
            ChatApiHelper.b("初始化成功 -> mltcloud AI version == ".concat(str));
            this.f26872b.invoke(Boolean.TRUE);
            this.c.invoke(Boolean.valueOf(i3 == 0));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).intValue());
            return m.f33901a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class n extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f26875a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Function1 function1) {
            super(1);
            this.f26875a = function1;
        }

        public final void a(String json) {
            kotlin.jvm.internal.h.g(json, "json");
            ArrayList arrayList = ChatApiHelper.f26861a;
            ChatApiHelper.b("startInternalAsrOverseas: json => ".concat(json));
            if (json.length() <= 0) {
                this.f26875a.invoke("");
                return;
            }
            try {
                String text = new JSONObject(json).optString("text");
                Function1 function1 = this.f26875a;
                kotlin.jvm.internal.h.f(text, "text");
                function1.invoke(text);
            } catch (Exception unused) {
                this.f26875a.invoke("");
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return m.f33901a;
        }
    }

    static {
        com.topstep.fitcloud.sdk.v2.features.builtin.ai.b bVar = com.topstep.fitcloud.sdk.v2.features.builtin.ai.b.STOP;
        new Pair("zh", "zh");
        new Pair("en", "en");
        c = " Please respond to me within 100 words";
        f26863d = "";
    }

    public static void a(Context context, String str, Function1 function1, Function1 function2, SpeechAigcFeature.e domesticVersion) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(domesticVersion, "domesticVersion");
        b(str);
        String language = context.getResources().getConfiguration().locale.getLanguage();
        kotlin.jvm.internal.h.f(language, "context.resources.configuration.locale.language");
        String lowerCase = language.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.h.f(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        b("当前系统语言：".concat(lowerCase));
        String strS0 = x.s0(str, ":", "");
        CtHelper.Companion companion = CtHelper.Companion;
        companion.get().setLogcatEnable(true);
        companion.get().initMagicWithParams(context, strS0, "bq2s4ec2j4qawuvef", FunctionType.AI, new h(function2, function1, domesticVersion), new i(function2, function1, domesticVersion));
    }

    public static void b(Serializable serializable) {
        kotlin.jvm.internal.h.g(serializable, "<this>");
        Ne.b bVar = d.f3853a;
        bVar.o("ChatApiHelper");
        bVar.e(serializable.toString(), new Object[0]);
    }

    public static void c(String str, Function1 function1, Function1 function2, Function2 onFail) {
        kotlin.jvm.internal.h.g(onFail, "onFail");
        b("getAnswer text == ".concat(str));
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.h.f(string, "randomUUID().toString()");
        f26863d = string;
        if (q.l1(str).toString().length() == 0) {
            onFail.invoke(-1, "text is empty");
            return;
        }
        CtHelper ctHelper = CtHelper.Companion.get();
        String str2 = f26863d;
        StringBuilder sbW = o.w(str);
        sbW.append(c);
        String string2 = sbW.toString();
        Boolean bool = Boolean.FALSE;
        ctHelper.startWithGPTInternalOverseas(new GPTInternalBody(new ChatRequestBody(new ChatRequestBody.Oversea(str2, string2, "", bool, 4096, (List) null, (String) null, bool, bool), (ChatRequestBody.Data) null, (String) null, (Integer) null, (ChatRequestBody.DcsData) null, (String) null, (String) null, (String) null, 254, (DefaultConstructorMarker) null), new AsrSilkyModel("en", (String) null, (String) null, 0, (String) null, (String) null, (String) null, 0, 254, (DefaultConstructorMarker) null), new Text2AudioSilkyBody((String) null, new Text2AudioSilkyConfig("en", (String) null, 0, (String) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, 4094, (DefaultConstructorMarker) null), (String) null, 5, (DefaultConstructorMarker) null)), new b(str, function1, onFail), new c(function2, onFail));
    }

    public static void d(String path, Function1 doIt, Function2 fail) {
        kotlin.jvm.internal.h.g(path, "path");
        kotlin.jvm.internal.h.g(doIt, "doIt");
        kotlin.jvm.internal.h.g(fail, "fail");
        b("pcmFileRecognition");
        CtHelper.Companion.get().audio2TextRawOverseas(new Audio2TextBodyRaw(new File(path), (String) null, (Integer) null, (String) null, (String) null, "en-IN", 30, (DefaultConstructorMarker) null), new p256u8.b(doIt, fail));
    }

    public static void e(String str, Function1 function1, Function2 function2) {
        b("generateImages text == ".concat(str));
        String strS0 = x.s0(str, "。", "");
        b("generateImages prompt == ".concat(strS0));
        CtHelper.Companion.get().aiImageWithBodyV3(new ChatPictureRequestBody(new ChatPictureRequestBody.ChatOverseasPictureParams(strS0, (Integer) null, (Integer) null, 466, 466, 1, (String) null, "308", (String) null, (String) null, (String) null, (Integer) null, "en", (Integer) null, 12102, (DefaultConstructorMarker) null), (ChatPictureRequestBody.ChatPictureParams) null, (String) null, (String) null, (String) null, 30, (DefaultConstructorMarker) null), new a(function1, function2));
    }

    @p080g.a
    public final void startSpeechRecognition(Function1 doIt, String language) {
        kotlin.jvm.internal.h.g(doIt, "doIt");
        kotlin.jvm.internal.h.g(language, "language");
        CtHelper.Companion.get().startSoftAsrByMicrophone(new AsrSilkyModel(language, (String) null, (String) null, 0, (String) null, (String) null, (String) null, 0, 254, (DefaultConstructorMarker) null), new n(doIt));
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class k extends Lambda implements p051dc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f26873a = new k();

        public k() {
            super(0);
        }

        @Override // p051dc.a
        public Object invoke() {
            return m.f33901a;
        }

        public final void a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class l extends Lambda implements p051dc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f26874a = new l();

        public l() {
            super(0);
        }

        @Override // p051dc.a
        public Object invoke() {
            return m.f33901a;
        }

        public final void a() {
        }
    }
}
