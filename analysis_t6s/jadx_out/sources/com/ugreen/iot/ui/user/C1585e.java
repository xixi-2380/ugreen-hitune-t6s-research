package com.ugreen.iot.ui.user;

import F9.C0206i;
import com.ugreen.iot.data.SingleSelectItem;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: renamed from: com.ugreen.iot.ui.user.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1585e implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28994b;

    public /* synthetic */ C1585e(Object obj, int i3) {
        this.f28993a = i3;
        this.f28994b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0090  */
    @Override // p051dc.a
    public final Object invoke() {
        String str;
        switch (this.f28993a) {
            case 0:
                return AboutActivity$showTipLogDialog$1.invokeSuspend$lambda$1$lambda$0((AboutActivity) this.f28994b);
            case 1:
                ForgotPasswordActivity forgotPasswordActivity = (ForgotPasswordActivity) this.f28994b;
                int i3 = ForgotPasswordActivity.f28881r;
                return new C1603x(((C0206i) forgotPasswordActivity.B()).f1930e, ((C0206i) forgotPasswordActivity.B()).c, ((C0206i) forgotPasswordActivity.B()).f1928b, new B(forgotPasswordActivity, 0));
            case 2:
                LanguageSetActivity languageSetActivity = (LanguageSetActivity) this.f28994b;
                int i10 = LanguageSetActivity.f28900r;
                if (((com.ugreen.iot.viewModel.W) languageSetActivity.f28903p.getValue()).i() == -1) {
                    languageSetActivity.finish();
                } else {
                    List list = languageSetActivity.f28902o;
                    if (list == null) {
                        kotlin.jvm.internal.h.n("languageList");
                        throw null;
                    }
                    String code = ((SingleSelectItem) list.get(((com.ugreen.iot.viewModel.W) languageSetActivity.f28903p.getValue()).i())).getCode();
                    languageSetActivity.f28352b.m(com.ugreen.common.g.f27622B, code);
                    ConcurrentHashMap concurrentHashMap = com.ugreen.net.a.f29380d;
                    if (concurrentHashMap != null) {
                    }
                    languageSetActivity.t(true);
                    we.d.b().e(new com.ugreen.common.c("Language settings", null, 6));
                    languageSetActivity.setResult(-1, null);
                    Set set = G9.a.f2321a;
                    String string = code != null ? kotlin.text.q.l1(code).toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    String strR0 = kotlin.text.x.r0('_', string, Soundex.SILENT_MARKER);
                    if (kotlin.text.q.N0(strR0)) {
                        str = "en";
                    } else if (strR0.equalsIgnoreCase("zh") || strR0.equalsIgnoreCase("zh-Hans")) {
                        str = "zh-CN";
                    } else if (strR0.equalsIgnoreCase("zh-Hant")) {
                        str = "zh-TW";
                    } else if (strR0.equalsIgnoreCase("in")) {
                        str = "id";
                    } else {
                        String languageTag = Locale.forLanguageTag(strR0).toLanguageTag();
                        String str2 = kotlin.jvm.internal.h.b(languageTag, "und") ? null : languageTag;
                        if (str2 == null) {
                            str = "en";
                        } else {
                            str = str2;
                        }
                    }
                    String strI0 = kotlin.collections.s.I0(G9.a.f2321a.contains(Locale.forLanguageTag(str).getLanguage()) ? kotlin.reflect.full.a.H(str) : kotlin.collections.t.b0(str, "en"), ",", null, null, null, 62);
                    if (!kotlin.jvm.internal.h.b(p107i.o.b().f12677a.f12678a.toLanguageTags(), strI0)) {
                        p107i.o.l(androidx.core.os.c.a(strI0));
                    }
                    languageSetActivity.finish();
                }
                return kotlin.m.f33901a;
            default:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.f28994b;
                int i11 = LoginActivity.f28905u;
                ref$BooleanRef.element = true;
                return kotlin.m.f33901a;
        }
    }
}
