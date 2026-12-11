package j$.time.format;

/* JADX INFO: renamed from: j$.time.format.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1902c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f33282a;

    public C1902c(char c) {
        this.f33282a = c;
    }

    @Override // j$.time.format.e
    public final boolean r(w wVar, StringBuilder sb2) {
        sb2.append(this.f33282a);
        return true;
    }

    @Override // j$.time.format.e
    public final int z(u uVar, CharSequence charSequence, int i3) {
        if (i3 == charSequence.length()) {
            return ~i3;
        }
        char cCharAt = charSequence.charAt(i3);
        char c = this.f33282a;
        return (cCharAt == c || (!uVar.f33325b && (Character.toUpperCase(cCharAt) == Character.toUpperCase(c) || Character.toLowerCase(cCharAt) == Character.toLowerCase(c)))) ? i3 + 1 : ~i3;
    }

    public final String toString() {
        char c = this.f33282a;
        if (c == '\'') {
            return "''";
        }
        return "'" + c + "'";
    }
}
