package com.ugreen.common.aiutils;

import com.facebook.react.runtime.q;
import com.ugreen.rnmodule.ear.ai.isolate.l;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.m;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/ugreen/common/aiutils/PunctuationProcessor;", "", "<init>", "()V", "", "content", "Lkotlin/Function3;", "", "", "Lkotlin/m;", "onResult", "processType2", "(Ljava/lang/String;Ldc/o;)V", "reset", "getCurrentIndex", "()I", "getLastResultStr", "()Ljava/lang/String;", "lastResultStr", "Ljava/lang/String;", "currentIndex", "I", "lastCharComma", "Z", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PunctuationProcessor {
    private int currentIndex;
    private boolean lastCharComma;
    private String lastResultStr = "";

    /* JADX INFO: Access modifiers changed from: private */
    public static final m processType2$lambda$1(PunctuationProcessor punctuationProcessor, o oVar, String result, String str, boolean z10) {
        h.g(result, "result");
        h.g(str, "char");
        if (z10) {
            int i3 = punctuationProcessor.currentIndex;
            if (i3 == 0) {
                oVar.invoke(Integer.valueOf(i3), result, Boolean.FALSE);
                punctuationProcessor.lastResultStr = result;
                punctuationProcessor.currentIndex++;
            } else {
                oVar.invoke(Integer.valueOf(i3), "", Boolean.TRUE);
                String strO = androidx.compose.foundation.text.o.o(punctuationProcessor.lastResultStr, str, result);
                oVar.invoke(Integer.valueOf(punctuationProcessor.currentIndex - 1), strO, Boolean.FALSE);
                punctuationProcessor.lastResultStr = strO;
            }
            punctuationProcessor.lastCharComma = true;
        } else {
            if (str.equals("")) {
                CharUtils charUtils = CharUtils.INSTANCE;
                if (charUtils.isLastCharPunctuation(punctuationProcessor.lastResultStr)) {
                    charUtils.lastCharPunctuation(punctuationProcessor.lastResultStr, new q(oVar, punctuationProcessor, result));
                } else {
                    int i10 = punctuationProcessor.currentIndex;
                    if (i10 == 0) {
                        oVar.invoke(Integer.valueOf(i10), result, Boolean.FALSE);
                        punctuationProcessor.currentIndex++;
                    } else {
                        oVar.invoke(Integer.valueOf(i10), "", Boolean.TRUE);
                        oVar.invoke(Integer.valueOf(punctuationProcessor.currentIndex - 1), androidx.compose.foundation.text.o.m(punctuationProcessor.lastResultStr, result), Boolean.FALSE);
                    }
                    punctuationProcessor.lastResultStr = androidx.compose.foundation.text.o.m(punctuationProcessor.lastResultStr, result);
                }
            } else {
                int i11 = punctuationProcessor.currentIndex;
                if (i11 == 0) {
                    oVar.invoke(Integer.valueOf(i11), result, Boolean.FALSE);
                } else {
                    Object objValueOf = Integer.valueOf(i11 - 1);
                    Object objM = androidx.compose.foundation.text.o.m(punctuationProcessor.lastResultStr, str);
                    Object obj = Boolean.FALSE;
                    oVar.invoke(objValueOf, objM, obj);
                    oVar.invoke(Integer.valueOf(punctuationProcessor.currentIndex), result, obj);
                }
                punctuationProcessor.lastResultStr = result;
                punctuationProcessor.currentIndex++;
            }
            punctuationProcessor.lastCharComma = false;
        }
        return m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m processType2$lambda$1$lambda$0(o oVar, PunctuationProcessor punctuationProcessor, String str, boolean z10) {
        if (z10) {
            oVar.invoke(Integer.valueOf(punctuationProcessor.currentIndex), "", Boolean.TRUE);
            String strM = androidx.compose.foundation.text.o.m(punctuationProcessor.lastResultStr, str);
            oVar.invoke(Integer.valueOf(punctuationProcessor.currentIndex - 1), strM, Boolean.FALSE);
            punctuationProcessor.lastResultStr = strM;
        } else {
            oVar.invoke(Integer.valueOf(punctuationProcessor.currentIndex), str, Boolean.FALSE);
            punctuationProcessor.lastResultStr = str;
            punctuationProcessor.currentIndex++;
        }
        return m.f33901a;
    }

    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    public final String getLastResultStr() {
        return this.lastResultStr;
    }

    public final void processType2(String content, o onResult) {
        h.g(content, "content");
        h.g(onResult, "onResult");
        CharUtils.INSTANCE.getCorrectionStr(content, new l(1, this, onResult));
    }

    public final void reset() {
        this.lastResultStr = "";
        this.currentIndex = 0;
        this.lastCharComma = false;
    }
}
