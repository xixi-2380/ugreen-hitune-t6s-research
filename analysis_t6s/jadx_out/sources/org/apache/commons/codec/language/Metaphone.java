package org.apache.commons.codec.language;

import com.alibaba.fastjson.asm.Opcodes;
import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;
import org.apache.commons.codec.binary.BaseNCodec;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class Metaphone implements StringEncoder {
    private static final String FRONTV = "EIY";
    private static final String VARSON = "CSPTG";
    private static final String VOWELS = "AEIOU";
    private int maxCodeLen = 4;

    private boolean isLastChar(int i3, int i10) {
        return i10 + 1 == i3;
    }

    private boolean isNextChar(StringBuilder sb2, int i3, char c) {
        return i3 >= 0 && i3 < sb2.length() - 1 && sb2.charAt(i3 + 1) == c;
    }

    private boolean isPreviousChar(StringBuilder sb2, int i3, char c) {
        return i3 > 0 && i3 < sb2.length() && sb2.charAt(i3 - 1) == c;
    }

    private boolean isVowel(StringBuilder sb2, int i3) {
        return VOWELS.indexOf(sb2.charAt(i3)) >= 0;
    }

    private boolean regionMatch(StringBuilder sb2, int i3, String str) {
        if (i3 < 0 || (str.length() + i3) - 1 >= sb2.length()) {
            return false;
        }
        return sb2.substring(i3, str.length() + i3).equals(str);
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return metaphone((String) obj);
        }
        throw new EncoderException("Parameter supplied to Metaphone encode is not of type java.lang.String");
    }

    public int getMaxCodeLen() {
        return this.maxCodeLen;
    }

    public boolean isMetaphoneEqual(String str, String str2) {
        return metaphone(str).equals(metaphone(str2));
    }

    /* JADX WARN: Code duplicated, block: B:131:0x020f  */
    public String metaphone(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return "";
        }
        boolean z10 = true;
        if (length == 1) {
            return str.toUpperCase(Locale.ENGLISH);
        }
        char[] charArray = str.toUpperCase(Locale.ENGLISH).toCharArray();
        StringBuilder sb2 = new StringBuilder(40);
        StringBuilder sb3 = new StringBuilder(10);
        int i3 = 0;
        char c = charArray[0];
        if (c != 'A') {
            if (c == 'G' || c == 'K' || c == 'P') {
                if (charArray[1] == 'N') {
                    sb2.append(charArray, 1, charArray.length - 1);
                } else {
                    sb2.append(charArray);
                }
            } else if (c == 'W') {
                char c10 = charArray[1];
                if (c10 == 'R') {
                    sb2.append(charArray, 1, charArray.length - 1);
                } else if (c10 == 'H') {
                    sb2.append(charArray, 1, charArray.length - 1);
                    sb2.setCharAt(0, 'W');
                } else {
                    sb2.append(charArray);
                }
            } else if (c != 'X') {
                sb2.append(charArray);
            } else {
                charArray[0] = 'S';
                sb2.append(charArray);
            }
        } else if (charArray[1] == 'E') {
            sb2.append(charArray, 1, charArray.length - 1);
        } else {
            sb2.append(charArray);
        }
        int length2 = sb2.length();
        while (sb3.length() < getMaxCodeLen() && i3 < length2) {
            char cCharAt = sb2.charAt(i3);
            if (cCharAt == 'C' || !isPreviousChar(sb2, i3, cCharAt)) {
                switch (cCharAt) {
                    case 'A':
                    case 'E':
                    case 'I':
                    case Opcodes.IASTORE /* 79 */:
                    case 'U':
                        if (i3 == 0) {
                            sb3.append(cCharAt);
                        }
                        break;
                    case 'B':
                        if (!isPreviousChar(sb2, i3, 'M') || !isLastChar(length2, i3)) {
                            sb3.append(cCharAt);
                        }
                        break;
                    case 'C':
                        if (!isPreviousChar(sb2, i3, 'S') || isLastChar(length2, i3) || FRONTV.indexOf(sb2.charAt(i3 + 1)) < 0) {
                            if (regionMatch(sb2, i3, "CIA")) {
                                sb3.append('X');
                            } else if (!isLastChar(length2, i3) && FRONTV.indexOf(sb2.charAt(i3 + 1)) >= 0) {
                                sb3.append('S');
                            } else if ((isPreviousChar(sb2, i3, 'S') && isNextChar(sb2, i3, 'H')) || !isNextChar(sb2, i3, 'H')) {
                                sb3.append('K');
                            } else if (i3 == 0 && length2 >= 3 && isVowel(sb2, 2)) {
                                sb3.append('K');
                            } else {
                                sb3.append('X');
                            }
                        }
                        break;
                    case 'D':
                        if (!isLastChar(length2, i3 + 1) && isNextChar(sb2, i3, 'G')) {
                            int i10 = i3 + 2;
                            if (FRONTV.indexOf(sb2.charAt(i10)) < 0) {
                                sb3.append('T');
                            } else {
                                sb3.append('J');
                                i3 = i10;
                            }
                        } else {
                            sb3.append('T');
                        }
                        break;
                    case 'F':
                    case 'J':
                    case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                    case 'M':
                    case 'N':
                    case 'R':
                        sb3.append(cCharAt);
                        break;
                    case 'G':
                        int i11 = i3 + 1;
                        if ((!isLastChar(length2, i11) || !isNextChar(sb2, i3, 'H')) && ((isLastChar(length2, i11) || !isNextChar(sb2, i3, 'H') || isVowel(sb2, i3 + 2)) && (i3 <= 0 || (!regionMatch(sb2, i3, "GN") && !regionMatch(sb2, i3, "GNED"))))) {
                            boolean zIsPreviousChar = isPreviousChar(sb2, i3, 'G');
                            if (isLastChar(length2, i3) || FRONTV.indexOf(sb2.charAt(i11)) < 0 || zIsPreviousChar) {
                                sb3.append('K');
                            } else {
                                sb3.append('J');
                            }
                        }
                        break;
                    case 'H':
                        if (!isLastChar(length2, i3) && ((i3 <= 0 || VARSON.indexOf(sb2.charAt(i3 - 1)) < 0) && isVowel(sb2, i3 + 1))) {
                            sb3.append('H');
                        }
                        break;
                    case 'K':
                        if (i3 <= 0 || !isPreviousChar(sb2, i3, 'C')) {
                            sb3.append(cCharAt);
                        }
                        break;
                    case 'P':
                        if (!isNextChar(sb2, i3, 'H')) {
                            sb3.append(cCharAt);
                        } else {
                            sb3.append('F');
                        }
                        break;
                    case 'Q':
                        sb3.append('K');
                        break;
                    case 'S':
                        if (regionMatch(sb2, i3, "SH") || regionMatch(sb2, i3, "SIO") || regionMatch(sb2, i3, "SIA")) {
                            sb3.append('X');
                        } else {
                            sb3.append('S');
                        }
                        break;
                    case 'T':
                        if (regionMatch(sb2, i3, "TIA") || regionMatch(sb2, i3, "TIO")) {
                            sb3.append('X');
                        } else if (!regionMatch(sb2, i3, "TCH")) {
                            if (!regionMatch(sb2, i3, "TH")) {
                                sb3.append('T');
                            } else {
                                sb3.append('0');
                            }
                        }
                        break;
                    case 'V':
                        sb3.append('F');
                        break;
                    case 'W':
                    case Opcodes.DUP /* 89 */:
                        if (!isLastChar(length2, i3) && isVowel(sb2, i3 + 1)) {
                            sb3.append(cCharAt);
                        }
                        break;
                    case 'X':
                        sb3.append('K');
                        sb3.append('S');
                        break;
                    case 'Z':
                        sb3.append('S');
                        break;
                }
                i3++;
            } else {
                i3++;
            }
            if (sb3.length() > getMaxCodeLen()) {
                sb3.setLength(getMaxCodeLen());
            }
            z10 = z10;
        }
        return sb3.toString();
    }

    public void setMaxCodeLen(int i3) {
        this.maxCodeLen = i3;
    }

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        return metaphone(str);
    }
}
