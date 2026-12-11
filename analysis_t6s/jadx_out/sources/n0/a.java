package n0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f36091e = new byte[1792];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f36092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36093b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f36094d;

    static {
        for (int i3 = 0; i3 < 1792; i3++) {
            f36091e[i3] = Character.getDirectionality(i3);
        }
    }

    public a(CharSequence charSequence) {
        this.f36092a = charSequence;
        this.f36093b = charSequence.length();
    }

    public final byte a() {
        int i3 = this.c - 1;
        CharSequence charSequence = this.f36092a;
        char cCharAt = charSequence.charAt(i3);
        this.f36094d = cCharAt;
        if (Character.isLowSurrogate(cCharAt)) {
            int iCodePointBefore = Character.codePointBefore(charSequence, this.c);
            this.c -= Character.charCount(iCodePointBefore);
            return Character.getDirectionality(iCodePointBefore);
        }
        this.c--;
        char c = this.f36094d;
        return c < 1792 ? f36091e[c] : Character.getDirectionality(c);
    }
}
