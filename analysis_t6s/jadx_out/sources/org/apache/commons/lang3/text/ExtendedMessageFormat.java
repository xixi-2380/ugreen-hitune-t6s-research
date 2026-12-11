package org.apache.commons.lang3.text;

import java.text.Format;
import java.text.MessageFormat;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.lang3.ObjectUtils$Null;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class ExtendedMessageFormat extends MessageFormat {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String DUMMY_PATTERN = "";
    private static final char END_FE = '}';
    private static final int HASH_SEED = 31;
    private static final char QUOTE = '\'';
    private static final char START_FE = '{';
    private static final char START_FMT = ',';
    private static final long serialVersionUID = -2362048321261811743L;
    private final Map<String, Object> registry;
    private String toPattern;

    public ExtendedMessageFormat(String str) {
        this(str, Locale.getDefault());
    }

    private StringBuilder appendQuotedString(String str, ParsePosition parsePosition, StringBuilder sb2) {
        if (sb2 != null) {
            sb2.append(QUOTE);
        }
        next(parsePosition);
        int index = parsePosition.getIndex();
        char[] charArray = str.toCharArray();
        for (int index2 = parsePosition.getIndex(); index2 < str.length(); index2++) {
            if (charArray[parsePosition.getIndex()] == '\'') {
                next(parsePosition);
                if (sb2 == null) {
                    return null;
                }
                sb2.append(charArray, index, parsePosition.getIndex() - index);
                return sb2;
            }
            next(parsePosition);
        }
        throw new IllegalArgumentException(B.b(index, "Unterminated quoted string at position "));
    }

    private boolean containsElements(Collection<?> collection) {
        if (collection != null && !collection.isEmpty()) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (it.next() != null) {
                    return true;
                }
            }
        }
        return false;
    }

    private Format getFormat(String str) {
        if (this.registry == null) {
            return null;
        }
        int iIndexOf = str.indexOf(44);
        if (iIndexOf > 0) {
            String strTrim = str.substring(0, iIndexOf).trim();
            str.substring(iIndexOf + 1).getClass();
            str = strTrim;
        }
        if (this.registry.get(str) == null) {
            return null;
        }
        throw new ClassCastException();
    }

    private void getQuotedString(String str, ParsePosition parsePosition) {
        appendQuotedString(str, parsePosition, null);
    }

    private String insertFormats(String str, ArrayList<String> arrayList) {
        String str2;
        if (!containsElements(arrayList)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length() * 2);
        int i3 = 0;
        ParsePosition parsePosition = new ParsePosition(0);
        int i10 = -1;
        while (parsePosition.getIndex() < str.length()) {
            char cCharAt = str.charAt(parsePosition.getIndex());
            if (cCharAt == '\'') {
                appendQuotedString(str, parsePosition, sb2);
            } else if (cCharAt != '{') {
                if (cCharAt == '}') {
                    i3--;
                }
                sb2.append(cCharAt);
                next(parsePosition);
            } else {
                i3++;
                sb2.append(START_FE);
                sb2.append(readArgumentIndex(str, next(parsePosition)));
                if (i3 == 1 && (str2 = arrayList.get((i10 = i10 + 1))) != null) {
                    sb2.append(',');
                    sb2.append(str2);
                }
            }
        }
        return sb2.toString();
    }

    private ParsePosition next(ParsePosition parsePosition) {
        parsePosition.setIndex(parsePosition.getIndex() + 1);
        return parsePosition;
    }

    private String parseFormatDescription(String str, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        seekNonWs(str, parsePosition);
        int index2 = parsePosition.getIndex();
        int i3 = 1;
        while (parsePosition.getIndex() < str.length()) {
            char cCharAt = str.charAt(parsePosition.getIndex());
            if (cCharAt == '\'') {
                getQuotedString(str, parsePosition);
            } else if (cCharAt == '{') {
                i3++;
            } else if (cCharAt == '}' && (i3 = i3 - 1) == 0) {
                return str.substring(index2, parsePosition.getIndex());
            }
            next(parsePosition);
        }
        throw new IllegalArgumentException(B.b(index, "Unterminated format element at position "));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d A[PHI: r2
  0x003d: PHI (r2v6 char) = (r2v5 char), (r2v10 char), (r2v10 char) binds: [B:7:0x002a, B:9:0x0037, B:10:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    private int readArgumentIndex(String str, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        seekNonWs(str, parsePosition);
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = false;
        while (!z10 && parsePosition.getIndex() < str.length()) {
            char cCharAt = str.charAt(parsePosition.getIndex());
            if (Character.isWhitespace(cCharAt)) {
                seekNonWs(str, parsePosition);
                cCharAt = str.charAt(parsePosition.getIndex());
                if (cCharAt == ',' || cCharAt == '}') {
                    if ((cCharAt != ',' || cCharAt == '}') && sb2.length() > 0) {
                    }
                    boolean z11 = !Character.isDigit(cCharAt);
                    sb2.append(cCharAt);
                    z10 = z11;
                } else {
                    z10 = true;
                }
            } else {
                return cCharAt != ',' ? Integer.parseInt(sb2.toString()) : Integer.parseInt(sb2.toString());
                boolean z12 = !Character.isDigit(cCharAt);
                sb2.append(cCharAt);
                z10 = z12;
            }
            next(parsePosition);
        }
        if (!z10) {
            throw new IllegalArgumentException(B.b(index, "Unterminated format element at position "));
        }
        StringBuilder sbP = D0.c.p(index, "Invalid format argument index at position ", ": ");
        sbP.append(str.substring(index, parsePosition.getIndex()));
        throw new IllegalArgumentException(sbP.toString());
    }

    private void seekNonWs(String str, ParsePosition parsePosition) {
        char[] charArray = str.toCharArray();
        do {
            e eVar = g.c;
            int index = parsePosition.getIndex();
            eVar.getClass();
            int length = charArray.length;
            int iA = eVar.a(charArray, index);
            parsePosition.setIndex(parsePosition.getIndex() + iA);
            if (iA <= 0) {
                return;
            }
        } while (parsePosition.getIndex() < str.length());
    }

    @Override // java.text.MessageFormat
    public final void applyPattern(String str) {
        String formatDescription;
        Format format;
        if (this.registry == null) {
            super.applyPattern(str);
            this.toPattern = super.toPattern();
            return;
        }
        ArrayList<Format> arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList<>();
        StringBuilder sb2 = new StringBuilder(str.length());
        int i3 = 0;
        ParsePosition parsePosition = new ParsePosition(0);
        char[] charArray = str.toCharArray();
        int i10 = 0;
        while (parsePosition.getIndex() < str.length()) {
            char c = charArray[parsePosition.getIndex()];
            if (c != '\'') {
                if (c == '{') {
                    i10++;
                    seekNonWs(str, parsePosition);
                    int index = parsePosition.getIndex();
                    int argumentIndex = readArgumentIndex(str, next(parsePosition));
                    sb2.append(START_FE);
                    sb2.append(argumentIndex);
                    seekNonWs(str, parsePosition);
                    if (charArray[parsePosition.getIndex()] == ',') {
                        formatDescription = parseFormatDescription(str, next(parsePosition));
                        format = getFormat(formatDescription);
                        if (format == null) {
                            sb2.append(',');
                            sb2.append(formatDescription);
                        }
                    } else {
                        formatDescription = null;
                        format = null;
                    }
                    arrayList.add(format);
                    arrayList2.add(format != null ? formatDescription : null);
                    if (arrayList.size() != i10) {
                        throw new IllegalArgumentException("The validated expression is false");
                    }
                    if (arrayList2.size() != i10) {
                        throw new IllegalArgumentException("The validated expression is false");
                    }
                    if (charArray[parsePosition.getIndex()] != '}') {
                        throw new IllegalArgumentException(B.b(index, "Unreadable format element at position "));
                    }
                }
                sb2.append(charArray[parsePosition.getIndex()]);
                next(parsePosition);
            } else {
                appendQuotedString(str, parsePosition, sb2);
            }
        }
        super.applyPattern(sb2.toString());
        this.toPattern = insertFormats(super.toPattern(), arrayList2);
        if (containsElements(arrayList)) {
            Format[] formats = getFormats();
            for (Format format2 : arrayList) {
                if (format2 != null) {
                    formats[i3] = format2;
                }
                i3++;
            }
            super.setFormats(formats);
        }
    }

    @Override // java.text.MessageFormat
    public boolean equals(Object obj) {
        boolean zEquals;
        if (obj == this) {
            return true;
        }
        if (obj != null && super.equals(obj)) {
            Class<?> cls = getClass();
            Class<?> cls2 = obj.getClass();
            ObjectUtils$Null objectUtils$Null = org.apache.commons.lang3.f.f36433a;
            if (cls == cls2 ? true : cls.equals(cls2)) {
                ExtendedMessageFormat extendedMessageFormat = (ExtendedMessageFormat) obj;
                String str = this.toPattern;
                String str2 = extendedMessageFormat.toPattern;
                if (str == str2) {
                    zEquals = true;
                } else {
                    zEquals = (str == null || str2 == null) ? false : str.equals(str2);
                }
                if (zEquals) {
                    Map<String, Object> map = this.registry;
                    Map<String, Object> map2 = extendedMessageFormat.registry;
                    if (map == map2) {
                        return true;
                    }
                    if (map == null || map2 == null) {
                        return false;
                    }
                    return map.equals(map2);
                }
            }
        }
        return false;
    }

    @Override // java.text.MessageFormat
    public int hashCode() {
        return Objects.hashCode(this.toPattern) + ((Objects.hashCode(this.registry) + (super.hashCode() * 31)) * 31);
    }

    @Override // java.text.MessageFormat
    public void setFormat(int i3, Format format) {
        throw new UnsupportedOperationException();
    }

    @Override // java.text.MessageFormat
    public void setFormatByArgumentIndex(int i3, Format format) {
        throw new UnsupportedOperationException();
    }

    @Override // java.text.MessageFormat
    public void setFormats(Format[] formatArr) {
        throw new UnsupportedOperationException();
    }

    @Override // java.text.MessageFormat
    public void setFormatsByArgumentIndex(Format[] formatArr) {
        throw new UnsupportedOperationException();
    }

    @Override // java.text.MessageFormat
    public String toPattern() {
        return this.toPattern;
    }

    public ExtendedMessageFormat(String str, Locale locale) {
        this(str, locale, null);
    }

    public ExtendedMessageFormat(String str, Map<String, Object> map) {
        this(str, Locale.getDefault(), map);
    }

    public ExtendedMessageFormat(String str, Locale locale, Map<String, Object> map) {
        super("");
        int i3 = org.apache.commons.lang3.e.f36432a;
        setLocale(locale == null ? Locale.getDefault() : locale);
        this.registry = map;
        applyPattern(str);
    }
}
