package org.apache.commons.codec.language;

import java.util.regex.Pattern;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class Nysiis implements StringEncoder {
    private static final char SPACE = ' ';
    private static final int TRUE_LENGTH = 6;
    private final boolean strict;
    private static final char[] CHARS_A = {'A'};
    private static final char[] CHARS_AF = {'A', 'F'};
    private static final char[] CHARS_C = {'C'};
    private static final char[] CHARS_FF = {'F', 'F'};
    private static final char[] CHARS_G = {'G'};
    private static final char[] CHARS_N = {'N'};
    private static final char[] CHARS_NN = {'N', 'N'};
    private static final char[] CHARS_S = {'S'};
    private static final char[] CHARS_SSS = {'S', 'S', 'S'};
    private static final Pattern PAT_MAC = Pattern.compile("^MAC");
    private static final Pattern PAT_KN = Pattern.compile("^KN");
    private static final Pattern PAT_K = Pattern.compile("^K");
    private static final Pattern PAT_PH_PF = Pattern.compile("^(PH|PF)");
    private static final Pattern PAT_SCH = Pattern.compile("^SCH");
    private static final Pattern PAT_EE_IE = Pattern.compile("(EE|IE)$");
    private static final Pattern PAT_DT_ETC = Pattern.compile("(DT|RT|RD|NT|ND)$");

    public Nysiis() {
        this(true);
    }

    private static boolean isVowel(char c) {
        return c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }

    private static char[] transcodeRemaining(char c, char c10, char c11, char c12) {
        if (c10 == 'E' && c11 == 'V') {
            return CHARS_AF;
        }
        if (isVowel(c10)) {
            return CHARS_A;
        }
        if (c10 == 'Q') {
            return CHARS_G;
        }
        if (c10 == 'Z') {
            return CHARS_S;
        }
        if (c10 == 'M') {
            return CHARS_N;
        }
        if (c10 == 'K') {
            return c11 == 'N' ? CHARS_NN : CHARS_C;
        }
        if (c10 == 'S' && c11 == 'C' && c12 == 'H') {
            return CHARS_SSS;
        }
        if (c10 == 'P' && c11 == 'H') {
            return CHARS_FF;
        }
        if (c10 != 'H' || (isVowel(c) && isVowel(c11))) {
            return (c10 == 'W' && isVowel(c)) ? new char[]{c} : new char[]{c10};
        }
        return new char[]{c};
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return nysiis((String) obj);
        }
        throw new EncoderException("Parameter supplied to Nysiis encode is not of type java.lang.String");
    }

    public boolean isStrict() {
        return this.strict;
    }

    public String nysiis(String str) {
        if (str == null) {
            return null;
        }
        String strClean = SoundexUtils.clean(str);
        if (strClean.length() == 0) {
            return strClean;
        }
        String strReplaceFirst = PAT_DT_ETC.matcher(PAT_EE_IE.matcher(PAT_SCH.matcher(PAT_PH_PF.matcher(PAT_K.matcher(PAT_KN.matcher(PAT_MAC.matcher(strClean).replaceFirst("MCC")).replaceFirst("NN")).replaceFirst("C")).replaceFirst("FF")).replaceFirst("SSS")).replaceFirst("Y")).replaceFirst("D");
        StringBuilder sb2 = new StringBuilder(strReplaceFirst.length());
        sb2.append(strReplaceFirst.charAt(0));
        char[] charArray = strReplaceFirst.toCharArray();
        int length = charArray.length;
        int i3 = 1;
        while (i3 < length) {
            int i10 = i3 - 1;
            char[] cArrTranscodeRemaining = transcodeRemaining(charArray[i10], charArray[i3], i3 < length + (-1) ? charArray[i3 + 1] : ' ', i3 < length + (-2) ? charArray[i3 + 2] : ' ');
            System.arraycopy(cArrTranscodeRemaining, 0, charArray, i3, cArrTranscodeRemaining.length);
            char c = charArray[i3];
            if (c != charArray[i10]) {
                sb2.append(c);
            }
            i3++;
        }
        if (sb2.length() > 1) {
            char cCharAt = sb2.charAt(sb2.length() - 1);
            if (cCharAt == 'S') {
                sb2.deleteCharAt(sb2.length() - 1);
                cCharAt = sb2.charAt(sb2.length() - 1);
            }
            if (sb2.length() > 2 && sb2.charAt(sb2.length() - 2) == 'A' && cCharAt == 'Y') {
                sb2.deleteCharAt(sb2.length() - 2);
            }
            if (cCharAt == 'A') {
                sb2.deleteCharAt(sb2.length() - 1);
            }
        }
        String string = sb2.toString();
        return isStrict() ? string.substring(0, Math.min(6, string.length())) : string;
    }

    public Nysiis(boolean z10) {
        this.strict = z10;
    }

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        return nysiis(str);
    }
}
