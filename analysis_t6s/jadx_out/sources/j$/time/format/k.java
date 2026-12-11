package j$.time.format;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f33298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33299b;
    public final char c;

    @Override // j$.time.format.e
    public final int z(u uVar, CharSequence charSequence, int i3) {
        boolean z10 = uVar.c;
        if (i3 > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        if (i3 == charSequence.length()) {
            return ~i3;
        }
        int length = this.f33299b + i3;
        if (length > charSequence.length()) {
            if (z10) {
                return ~i3;
            }
            length = charSequence.length();
        }
        int i10 = i3;
        while (i10 < length && uVar.a(charSequence.charAt(i10), this.c)) {
            i10++;
        }
        int iZ = this.f33298a.z(uVar, charSequence.subSequence(0, length), i10);
        return (iZ == length || !z10) ? iZ : ~(i3 + i10);
    }

    public k(e eVar, int i3, char c) {
        this.f33298a = eVar;
        this.f33299b = i3;
        this.c = c;
    }

    @Override // j$.time.format.e
    public final boolean r(w wVar, StringBuilder sb2) {
        int length = sb2.length();
        if (!this.f33298a.r(wVar, sb2)) {
            return false;
        }
        int length2 = sb2.length() - length;
        int i3 = this.f33299b;
        if (length2 <= i3) {
            for (int i10 = 0; i10 < i3 - length2; i10++) {
                sb2.insert(length, this.c);
            }
            return true;
        }
        throw new j$.time.c("Cannot print as output of " + length2 + " characters exceeds pad width of " + i3);
    }

    public final String toString() {
        String str;
        char c = this.c;
        if (c == ' ') {
            str = ")";
        } else {
            str = ",'" + c + "')";
        }
        return "Pad(" + this.f33298a + "," + this.f33299b + str;
    }
}
