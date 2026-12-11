package p064ea;

import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import java.util.Set;
import kotlin.collections.p;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f30277a = p.U0(new Character.UnicodeBlock[]{Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION, Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS, Character.UnicodeBlock.GENERAL_PUNCTUATION});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f30278b = ve.a.S(24);

    public static final CharSequence a(CharSequence charSequence, TextPaint textPaint) {
        if ((charSequence instanceof Spanned) && charSequence.length() != 0) {
            SpannableString spannableString = new SpannableString(charSequence);
            int i3 = 0;
            boolean z10 = false;
            while (i3 < spannableString.length()) {
                int iCodePointAt = Character.codePointAt(spannableString, i3);
                int iCharCount = Character.charCount(iCodePointAt) + i3;
                Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(iCodePointAt);
                int type = Character.getType(iCodePointAt);
                if (f30277a.contains(unicodeBlockOf) && f30278b.contains(Integer.valueOf(type))) {
                    Object[] spans = spannableString.getSpans(0, spannableString.length(), CharacterStyle.class);
                    h.f(spans, "getSpans(...)");
                    int length = spans.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 < length) {
                            CharacterStyle characterStyle = (CharacterStyle) spans[i10];
                            int spanStart = spannableString.getSpanStart(characterStyle);
                            int spanEnd = spannableString.getSpanEnd(characterStyle);
                            if ((spanStart < iCharCount && spanEnd > i3) || spanEnd == i3 || spanStart == iCharCount) {
                                Object[] spans2 = spannableString.getSpans(i3, iCharCount, ReplacementSpan.class);
                                h.f(spans2, "getSpans(...)");
                                if (spans2.length == 0) {
                                    int iCeil = (int) Math.ceil(textPaint.measureText(spannableString, i3, iCharCount));
                                    if (iCeil < 1) {
                                        iCeil = 1;
                                    }
                                    spannableString.setSpan(new ga.a(iCeil), i3, iCharCount, 33);
                                    z10 = true;
                                }
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                i3 = iCharCount;
            }
            if (z10) {
                return spannableString;
            }
        }
        return charSequence;
    }
}
