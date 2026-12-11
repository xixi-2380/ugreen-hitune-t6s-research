package p120id;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f31179b;

    @Override // p120id.b
    public final int a(CharSequence charSequence, int i3, StringWriter stringWriter) throws IOException {
        int i10;
        char cCharAt;
        char cCharAt2;
        char cCharAt3;
        char cCharAt4;
        int i11;
        int i12;
        switch (this.f31179b) {
            case 0:
                int length = (charSequence.length() - i3) - 1;
                StringBuilder sb2 = new StringBuilder();
                if (charSequence.charAt(i3) != '\\' || length <= 0 || (cCharAt = charSequence.charAt((i10 = i3 + 1))) < '0' || cCharAt > '7') {
                    return 0;
                }
                int i13 = i3 + 2;
                int i14 = i3 + 3;
                sb2.append(charSequence.charAt(i10));
                if (length > 1 && (cCharAt2 = charSequence.charAt(i13)) >= '0' && cCharAt2 <= '7') {
                    sb2.append(charSequence.charAt(i13));
                    if (length > 2 && (cCharAt3 = charSequence.charAt(i10)) >= '0' && cCharAt3 <= '3' && (cCharAt4 = charSequence.charAt(i14)) >= '0' && cCharAt4 <= '7') {
                        sb2.append(charSequence.charAt(i14));
                    }
                }
                stringWriter.write(Integer.parseInt(sb2.toString(), 8));
                return sb2.length() + 1;
            default:
                if (charSequence.charAt(i3) != '\\' || (i11 = i3 + 1) >= charSequence.length() || charSequence.charAt(i11) != 'u') {
                    return 0;
                }
                int i15 = 2;
                while (true) {
                    i12 = i3 + i15;
                    if (i12 < charSequence.length() && charSequence.charAt(i12) == 'u') {
                        i15++;
                    }
                }
                if (i12 < charSequence.length() && charSequence.charAt(i12) == '+') {
                    i15++;
                }
                int i16 = i3 + i15;
                int i17 = i16 + 4;
                if (i17 > charSequence.length()) {
                    throw new IllegalArgumentException("Less than 4 hex digits in unicode value: '" + ((Object) charSequence.subSequence(i3, charSequence.length())) + "' due to end of CharSequence");
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(i16, i17);
                try {
                    stringWriter.write((char) Integer.parseInt(charSequenceSubSequence.toString(), 16));
                    return i15 + 4;
                } catch (NumberFormatException e10) {
                    throw new IllegalArgumentException("Unable to parse unicode value: " + ((Object) charSequenceSubSequence), e10);
                }
        }
    }
}
