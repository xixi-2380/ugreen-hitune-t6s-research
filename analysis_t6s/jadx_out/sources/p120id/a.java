package p120id;

import java.io.IOException;
import java.io.StringWriter;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import org.apache.commons.text.translate.NumericEntityUnescaper$OPTION;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f31164b;
    public final AbstractCollection c;

    public a(b[] bVarArr) {
        this.f31164b = 0;
        this.c = new ArrayList();
        for (b bVar : bVarArr) {
            if (bVar != null) {
                ((ArrayList) this.c).add(bVar);
            }
        }
    }

    @Override // p120id.b
    public final int a(CharSequence charSequence, int i3, StringWriter stringWriter) throws IOException {
        int i10;
        switch (this.f31164b) {
            case 0:
                Iterator it = ((ArrayList) this.c).iterator();
                while (it.hasNext()) {
                    int iA = ((b) it.next()).a(charSequence, i3, stringWriter);
                    if (iA != 0) {
                        return iA;
                    }
                }
                return 0;
            default:
                EnumSet enumSet = (EnumSet) this.c;
                int length = charSequence.length();
                if (charSequence.charAt(i3) != '&' || i3 >= length - 2 || charSequence.charAt(i3 + 1) != '#') {
                    return 0;
                }
                int i11 = i3 + 2;
                char cCharAt = charSequence.charAt(i11);
                if (cCharAt == 'x' || cCharAt == 'X') {
                    i11 = i3 + 3;
                    if (i11 == length) {
                        return 0;
                    }
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                int i12 = i11;
                while (i12 < length && ((charSequence.charAt(i12) >= '0' && charSequence.charAt(i12) <= '9') || ((charSequence.charAt(i12) >= 'a' && charSequence.charAt(i12) <= 'f') || (charSequence.charAt(i12) >= 'A' && charSequence.charAt(i12) <= 'F')))) {
                    i12++;
                }
                int i13 = (i12 == length || charSequence.charAt(i12) != ';') ? 0 : 1;
                if (i13 == 0) {
                    NumericEntityUnescaper$OPTION numericEntityUnescaper$OPTION = NumericEntityUnescaper$OPTION.semiColonRequired;
                    if (enumSet != null && enumSet.contains(numericEntityUnescaper$OPTION)) {
                        return 0;
                    }
                    NumericEntityUnescaper$OPTION numericEntityUnescaper$OPTION2 = NumericEntityUnescaper$OPTION.errorIfNoSemiColon;
                    if (enumSet != null && enumSet.contains(numericEntityUnescaper$OPTION2)) {
                        throw new IllegalArgumentException("Semi-colon required at end of numeric entity");
                    }
                }
                try {
                    int i14 = i10 != 0 ? Integer.parseInt(charSequence.subSequence(i11, i12).toString(), 16) : Integer.parseInt(charSequence.subSequence(i11, i12).toString(), 10);
                    if (i14 > 65535) {
                        char[] chars = Character.toChars(i14);
                        stringWriter.write(chars[0]);
                        stringWriter.write(chars[1]);
                    } else {
                        stringWriter.write(i14);
                    }
                    return ((i12 + 2) - i11) + i10 + i13;
                } catch (NumberFormatException unused) {
                    return 0;
                }
        }
    }

    public a(NumericEntityUnescaper$OPTION[] numericEntityUnescaper$OPTIONArr) {
        this.f31164b = 1;
        if (numericEntityUnescaper$OPTIONArr.length > 0) {
            this.c = EnumSet.copyOf((Collection) Arrays.asList(numericEntityUnescaper$OPTIONArr));
        } else {
            this.c = EnumSet.copyOf((Collection) Arrays.asList(NumericEntityUnescaper$OPTION.semiColonRequired));
        }
    }
}
