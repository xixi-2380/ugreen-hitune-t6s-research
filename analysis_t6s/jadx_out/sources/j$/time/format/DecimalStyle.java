package j$.time.format;

import com.facebook.hermes.intl.Constants;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: loaded from: classes2.dex */
public final class DecimalStyle {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final DecimalStyle f33273d = new DecimalStyle('0', Soundex.SILENT_MARKER, '.');

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentMap f33274e = new ConcurrentHashMap(16, 0.75f, 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f33275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f33276b;
    public final char c;

    public static DecimalStyle of(Locale locale) {
        DecimalStyle decimalStyle;
        Objects.requireNonNull(locale, Constants.LOCALE);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f33274e;
        DecimalStyle decimalStyle2 = (DecimalStyle) concurrentHashMap.get(locale);
        if (decimalStyle2 != null) {
            return decimalStyle2;
        }
        DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance(locale);
        char zeroDigit = decimalFormatSymbols.getZeroDigit();
        char minusSign = decimalFormatSymbols.getMinusSign();
        char decimalSeparator = decimalFormatSymbols.getDecimalSeparator();
        if (zeroDigit == '0' && minusSign == '-' && decimalSeparator == '.') {
            decimalStyle = f33273d;
        } else {
            decimalStyle = new DecimalStyle(zeroDigit, minusSign, decimalSeparator);
        }
        concurrentHashMap.putIfAbsent(locale, decimalStyle);
        return (DecimalStyle) concurrentHashMap.get(locale);
    }

    public DecimalStyle(char c, char c10, char c11) {
        this.f33275a = c;
        this.f33276b = c10;
        this.c = c11;
    }

    public final String a(String str) {
        char c = this.f33275a;
        if (c == '0') {
            return str;
        }
        int i3 = c - '0';
        char[] charArray = str.toCharArray();
        for (int i10 = 0; i10 < charArray.length; i10++) {
            charArray[i10] = (char) (charArray[i10] + i3);
        }
        return new String(charArray);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DecimalStyle)) {
            return false;
        }
        DecimalStyle decimalStyle = (DecimalStyle) obj;
        return this.f33275a == decimalStyle.f33275a && this.f33276b == decimalStyle.f33276b && this.c == decimalStyle.c;
    }

    public final int hashCode() {
        return this.f33275a + '+' + this.f33276b + this.c;
    }

    public final String toString() {
        return "DecimalStyle[" + this.f33275a + '+' + this.f33276b + this.c + "]";
    }
}
