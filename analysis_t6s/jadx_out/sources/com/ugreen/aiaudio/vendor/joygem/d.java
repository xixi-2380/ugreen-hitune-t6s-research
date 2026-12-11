package com.ugreen.aiaudio.vendor.joygem;

import B4.C0165e;
import android.content.Context;
import com.joygem.ai.JoyGemCallRecordOperate;
import com.joygem.ai.JoyGemChatOperate;
import com.joygem.ai.JoyGemContentOperate;
import com.joygem.ai.JoyGemDeviceOperate;
import com.joygem.ai.JoyGemOperate;
import com.joygem.ai.cmd.JoyGemDeviceControlOperate;
import com.joygem.ai.cmd.down.DownstreamCommand;
import com.joygem.ai.utils.LogType;
import com.startburst.sdk.req.LanguageType;
import com.startburst.sdk.req.TTsFormat;
import com.startburst.sdk.req.TTsType;
import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Regex f27288e = new Regex("[A-Za-z0-9_.$/]+");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27290b;
    public final Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f27291d;

    public d(Context context, String logFilePath, boolean z10) {
        kotlin.jvm.internal.h.g(logFilePath, "logFilePath");
        this.f27289a = logFilePath;
        this.f27290b = z10;
        this.c = context.getApplicationContext();
        this.f27291d = new s(0);
    }

    public static final int a(d dVar, float[][] fArr) {
        Float fValueOf;
        if (fArr == null) {
            fArr = new float[0][];
        }
        kotlin.sequences.f fVar = new kotlin.sequences.f(kotlin.sequences.m.W(kotlin.collections.p.b0(fArr), new F7.c(14)));
        if (fVar.hasNext()) {
            float fFloatValue = ((Number) fVar.next()).floatValue();
            while (fVar.hasNext()) {
                fFloatValue = Math.max(fFloatValue, ((Number) fVar.next()).floatValue());
            }
            fValueOf = Float.valueOf(fFloatValue);
        } else {
            fValueOf = null;
        }
        return p000a.a.p((int) (fValueOf != null ? fValueOf.floatValue() : CropImageView.DEFAULT_ASPECT_RATIO), 0, 100);
    }

    public static String f(Throwable th) {
        String simpleName = th.getClass().getSimpleName();
        if (th instanceof LinkageError) {
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            String strU0 = kotlin.text.q.U0(kotlin.text.q.T0(kotlin.text.q.l1(kotlin.text.q.f1(message, ": ", message)).toString(), "L"), ";");
            if (!f27288e.matches(strU0)) {
                strU0 = null;
            }
            if (strU0 != null) {
                return androidx.compose.foundation.text.o.o(simpleName, ":", strU0);
            }
        }
        return simpleName;
    }

    public final G b() {
        try {
            JoyGemContentOperate.INSTANCE.cancelSummaryWithSplit();
            return new F(kotlin.m.f33901a);
        } catch (Throwable th) {
            return new E(new C1471u(f(th), "JoyGem SDK call failed"));
        }
    }

    public final G c() {
        try {
            JoyGemContentOperate.INSTANCE.cancelTranslateWithSplit();
            return new F(kotlin.m.f33901a);
        } catch (Throwable th) {
            return new E(new C1471u(f(th), "JoyGem SDK call failed"));
        }
    }

    public final boolean d() {
        Object objM708constructorimpl;
        try {
            objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(JoyGemOperate.INSTANCE.hasAuthentication()));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = bool;
        }
        return ((Boolean) objM708constructorimpl).booleanValue();
    }

    public final G e(Function2 function2) {
        try {
            JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
            joyGemOperate.setCustomPrompt(null);
            Context appContext = this.c;
            kotlin.jvm.internal.h.f(appContext, "appContext");
            joyGemOperate.init(appContext, this.f27290b ? LogType.ALL : LogType.CLOSE, this.f27289a, new C0165e(function2, 27));
            this.f27291d.f27339a.set(false);
            return new F(kotlin.m.f33901a);
        } catch (Throwable th) {
            return new E(new C1471u(f(th), "JoyGem SDK call failed"));
        }
    }

    public final G g() {
        boolean zCompareAndSet = this.f27291d.f27339a.compareAndSet(false, true);
        kotlin.m mVar = kotlin.m.f33901a;
        try {
            if (!zCompareAndSet) {
                return new F(mVar);
            }
            try {
                JoyGemOperate.INSTANCE.stopRecordAsr();
                Result.m708constructorimpl(mVar);
            } catch (Throwable th) {
                Result.m708constructorimpl(kotlin.f.a(th));
            }
            try {
                JoyGemDeviceOperate.INSTANCE.release();
                Result.m708constructorimpl(mVar);
            } catch (Throwable th2) {
                Result.m708constructorimpl(kotlin.f.a(th2));
            }
            try {
                JoyGemCallRecordOperate.INSTANCE.release();
                Result.m708constructorimpl(mVar);
            } catch (Throwable th3) {
                Result.m708constructorimpl(kotlin.f.a(th3));
            }
            try {
                JoyGemChatOperate.INSTANCE.stopVoiceChat();
                Result.m708constructorimpl(mVar);
            } catch (Throwable th4) {
                Result.m708constructorimpl(kotlin.f.a(th4));
            }
            JoyGemOperate.INSTANCE.release();
            return new F(mVar);
        } catch (Throwable th5) {
            return new E(new C1471u(f(th5), "JoyGem SDK call failed"));
        }
    }

    public final G h(boolean z10, j callback) {
        kotlin.jvm.internal.h.g(callback, "callback");
        try {
            JoyGemChatOperate.INSTANCE.setupVoiceChatCallback(new c(callback));
            JoyGemDeviceControlOperate.INSTANCE.controlAIChat(z10 ? DownstreamCommand.AIChat.OPEN_ONCE : DownstreamCommand.AIChat.OPEN_REPEAT);
            return new F(kotlin.m.f33901a);
        } catch (Throwable th) {
            return new E(new C1471u(f(th), "JoyGem SDK call failed"));
        }
    }

    public final G i(q spec, p callback) {
        kotlin.jvm.internal.h.g(spec, "spec");
        kotlin.jvm.internal.h.g(callback, "callback");
        Object obj = m.f27313a;
        G gA = m.a(spec.f27335b);
        if (!(gA instanceof F)) {
            if (gA instanceof E) {
                return gA;
            }
            throw new NoWhenBranchMatchedException();
        }
        LanguageType languageType = (LanguageType) ((F) gA).f26982a;
        G gA2 = m.a(spec.c);
        if (!(gA2 instanceof F)) {
            if (gA2 instanceof E) {
                return gA2;
            }
            throw new NoWhenBranchMatchedException();
        }
        LanguageType languageType2 = (LanguageType) ((F) gA2).f26982a;
        try {
            b bVar = new b(callback, this, 1);
            int i3 = a.f27284a[spec.f27334a.ordinal()];
            if (i3 == 1) {
                JoyGemOperate.INSTANCE.startRecordAsrAndTranslatePlay(spec.f27336d, languageType, languageType2, spec.f27337e, TTsFormat.PCM, TTsType.STREAM, "", 1.0f, bVar);
            } else if (i3 == 2) {
                JoyGemDeviceOperate.INSTANCE.startDeviceRecord(languageType, bVar);
            } else if (i3 == 3) {
                JoyGemDeviceOperate.INSTANCE.startDeviceRecordAsrAndTranslatePlay(true, languageType, languageType2, spec.f27337e, TTsFormat.PCM, TTsType.STREAM, 1.0f, bVar);
            } else {
                if (i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                JoyGemCallRecordOperate.INSTANCE.startDeviceRecord(languageType, new b(callback, this, 0));
            }
            return new F(kotlin.m.f33901a);
        } catch (Throwable th) {
            return new E(new C1471u(f(th), "JoyGem SDK call failed"));
        }
    }

    public final G j(boolean z10) {
        try {
            JoyGemDeviceControlOperate.INSTANCE.controlAIChat(z10 ? DownstreamCommand.AIChat.CLOSE_ONCE : DownstreamCommand.AIChat.CLOSE_REPEAT);
            return new F(kotlin.m.f33901a);
        } catch (Throwable th) {
            return new E(new C1471u(f(th), "JoyGem SDK call failed"));
        }
    }

    public final G k(JoyGemRecordingMode mode) {
        kotlin.jvm.internal.h.g(mode, "mode");
        try {
            int i3 = a.f27284a[mode.ordinal()];
            if (i3 == 1) {
                JoyGemOperate.INSTANCE.stopRecordAsr();
            } else if (i3 == 2) {
                JoyGemDeviceOperate.INSTANCE.stopDeviceRecord();
            } else if (i3 == 3) {
                JoyGemDeviceOperate.INSTANCE.stopDeviceRecordAsrAndTranslatePlay();
            } else {
                if (i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                JoyGemCallRecordOperate.INSTANCE.stopDeviceRecord();
            }
            return new F(kotlin.m.f33901a);
        } catch (Throwable th) {
            return new E(new C1471u(f(th), "JoyGem SDK call failed"));
        }
    }
}
