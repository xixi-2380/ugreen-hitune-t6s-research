package com.ugreen.common.aiutils;

import io.netty.util.internal.StringUtil;
import kotlin.Metadata;
import kotlin.collections.p;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ)\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0013\u0010\u0012J5\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u001e\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u0014¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/ugreen/common/aiutils/CharUtils;", "", "<init>", "()V", "", "sentence", "", "isFirstCharPunctuation", "(Ljava/lang/String;)Z", "getFirstChar", "(Ljava/lang/String;)Ljava/lang/String;", "isFirstCharComma", "removeFirstPunctuation", "isLastCharPunctuation", "Lkotlin/Function1;", "Lkotlin/m;", "callback", "lastCharPunctuation", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "isEndTranslation", "Lkotlin/Function3;", "getCorrectionStr", "(Ljava/lang/String;Ldc/o;)V", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CharUtils {
    public static final CharUtils INSTANCE = new CharUtils();

    private CharUtils() {
    }

    private final String getFirstChar(String sentence) {
        return sentence.length() == 0 ? "" : String.valueOf(q.F0(sentence));
    }

    private final boolean isFirstCharComma(String sentence) {
        if (sentence.length() == 0) {
            return false;
        }
        return p.U0(new Character[]{65292, Character.valueOf(StringUtil.COMMA)}).contains(Character.valueOf(q.F0(sentence)));
    }

    private final boolean isFirstCharPunctuation(String sentence) {
        if (sentence.length() == 0) {
            return false;
        }
        return p.U0(new Character[]{12290, 65311, 65281, 65292, 12289, '.', '?', '!', Character.valueOf(StringUtil.COMMA)}).contains(Character.valueOf(q.F0(sentence)));
    }

    private final String removeFirstPunctuation(String sentence) {
        if (sentence.length() == 0 || !p.U0(new Character[]{12290, 65311, 65281, 65292, 12289, '.', '?', '!', Character.valueOf(StringUtil.COMMA)}).contains(Character.valueOf(q.F0(sentence)))) {
            return sentence;
        }
        String strSubstring = sentence.substring(1);
        h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void getCorrectionStr(String sentence, o callback) {
        boolean zIsFirstCharComma;
        h.g(sentence, "sentence");
        h.g(callback, "callback");
        String firstChar = "";
        if (sentence.length() == 0) {
            callback.invoke("", "", Boolean.FALSE);
        }
        if (isFirstCharPunctuation(sentence)) {
            firstChar = getFirstChar(sentence);
            zIsFirstCharComma = isFirstCharComma(firstChar);
            sentence = removeFirstPunctuation(sentence);
        } else {
            zIsFirstCharComma = false;
        }
        callback.invoke(sentence, firstChar, Boolean.valueOf(zIsFirstCharComma));
    }

    public final void isEndTranslation(String sentence, Function1 callback) {
        h.g(sentence, "sentence");
        h.g(callback, "callback");
        if (sentence.length() == 0) {
            callback.invoke(Boolean.FALSE);
        } else {
            callback.invoke(Boolean.valueOf(p.U0(new Character[]{12290, 65311, 65281, '.', '?', '!'}).contains(Character.valueOf(q.O0(sentence)))));
        }
    }

    public final boolean isLastCharPunctuation(String sentence) {
        h.g(sentence, "sentence");
        if (sentence.length() == 0) {
            return false;
        }
        return p.U0(new Character[]{12290, 65311, 65281, 65292, 12289, '.', '?', '!', Character.valueOf(StringUtil.COMMA)}).contains(Character.valueOf(q.O0(sentence)));
    }

    public final void lastCharPunctuation(String sentence, Function1 callback) {
        h.g(sentence, "sentence");
        h.g(callback, "callback");
        if (sentence.length() == 0) {
            callback.invoke(Boolean.FALSE);
        }
        callback.invoke(Boolean.valueOf(p.U0(new Character[]{65292, 12289, Character.valueOf(StringUtil.COMMA)}).contains(Character.valueOf(q.O0(sentence)))));
    }
}
