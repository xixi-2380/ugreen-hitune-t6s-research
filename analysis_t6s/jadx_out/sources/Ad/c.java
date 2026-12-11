package Ad;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f188a;
    public final char c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final StringBuffer f190d = new StringBuffer();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f189b = -1;

    public c(String str, char c) {
        this.f188a = str;
        this.c = c;
    }

    public final boolean a() {
        return this.f189b != this.f188a.length();
    }

    public final String b() {
        int i3 = this.f189b;
        String str = this.f188a;
        if (i3 == str.length()) {
            return null;
        }
        int i10 = this.f189b + 1;
        StringBuffer stringBuffer = this.f190d;
        stringBuffer.setLength(0);
        boolean z10 = false;
        boolean z11 = false;
        while (i10 != str.length()) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != '\"') {
                if (!z10 && !z11) {
                    if (cCharAt == '\\') {
                        stringBuffer.append(cCharAt);
                        z10 = true;
                    } else {
                        if (cCharAt == this.c) {
                            break;
                        }
                        stringBuffer.append(cCharAt);
                    }
                }
                i10++;
            } else if (!z10) {
                z11 = !z11;
            }
            stringBuffer.append(cCharAt);
            z10 = false;
            i10++;
        }
        this.f189b = i10;
        return stringBuffer.toString();
    }
}
