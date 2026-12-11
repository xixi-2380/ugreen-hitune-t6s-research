package j$.time.format;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends m {
    @Override // j$.time.format.m
    public final m d(String str, String str2, m mVar) {
        return new l(str, str2, mVar);
    }

    @Override // j$.time.format.m
    public final boolean b(char c, char c10) {
        return u.b(c, c10);
    }

    @Override // j$.time.format.m
    public final boolean e(CharSequence charSequence, int i3, int i10) {
        int length = this.f33300a.length();
        if (length > i10 - i3) {
            return false;
        }
        int i11 = 0;
        while (true) {
            int i12 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i13 = i11 + 1;
            int i14 = i3 + 1;
            if (!u.b(this.f33300a.charAt(i11), charSequence.charAt(i3))) {
                return false;
            }
            i3 = i14;
            length = i12;
            i11 = i13;
        }
    }
}
