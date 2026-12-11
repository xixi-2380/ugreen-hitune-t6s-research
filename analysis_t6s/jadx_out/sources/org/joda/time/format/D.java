package org.joda.time.format;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class D implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36793a;

    public D(String str) {
        this.f36793a = str;
    }

    @Override // org.joda.time.format.B
    public final int f(int i3) {
        return this.f36793a.length();
    }

    @Override // org.joda.time.format.B
    public final int k(int i3, String str) {
        String str2 = this.f36793a;
        int length = str2.length();
        return str.regionMatches(true, i3, str2, 0, length) ? i3 + length : ~i3;
    }

    @Override // org.joda.time.format.B
    public final void n(StringBuffer stringBuffer, int i3) {
        stringBuffer.append(this.f36793a);
    }

    @Override // org.joda.time.format.B
    public final int o(int i3, String str) {
        String str2 = this.f36793a;
        int length = str2.length();
        int length2 = str.length();
        int i10 = i3;
        while (i10 < length2) {
            String str3 = str;
            if (str3.regionMatches(true, i10, str2, 0, length)) {
                return i10;
            }
            switch (str3.charAt(i10)) {
                case '+':
                case ',':
                case '-':
                case '.':
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9':
                    i10++;
                    str = str3;
                    break;
            }
            return ~i3;
        }
        return ~i3;
    }
}
