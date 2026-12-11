package androidx.compose.ui.platform;

/* JADX INFO: renamed from: androidx.compose.ui.platform.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0802e extends S1.c {
    public static C0802e c;

    @Override // S1.c
    public final int[] f(int i3) {
        int length = m().length();
        if (length <= 0 || i3 >= length) {
            return null;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        while (i3 < length && m().charAt(i3) == '\n' && (m().charAt(i3) == '\n' || (i3 != 0 && m().charAt(i3 - 1) != '\n'))) {
            i3++;
        }
        if (i3 >= length) {
            return null;
        }
        int i10 = i3 + 1;
        while (i10 < length && !x(i10)) {
            i10++;
        }
        return i(i3, i10);
    }

    @Override // S1.c
    public final int[] r(int i3) {
        int length = m().length();
        if (length <= 0 || i3 <= 0) {
            return null;
        }
        if (i3 > length) {
            i3 = length;
        }
        while (i3 > 0 && m().charAt(i3 - 1) == '\n' && !x(i3)) {
            i3--;
        }
        if (i3 <= 0) {
            return null;
        }
        int i10 = i3 - 1;
        while (i10 > 0 && (m().charAt(i10) == '\n' || (i10 != 0 && m().charAt(i10 - 1) != '\n'))) {
            i10--;
        }
        return i(i10, i3);
    }

    public final boolean x(int i3) {
        if (i3 <= 0 || m().charAt(i3 - 1) == '\n') {
            return false;
        }
        return i3 == m().length() || m().charAt(i3) == '\n';
    }
}
