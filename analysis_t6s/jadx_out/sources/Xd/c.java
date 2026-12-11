package Xd;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f5771a;

    public c(int[] iArr) {
        this.f5771a = (int[]) iArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return Arrays.equals(this.f5771a, ((c) obj).f5771a);
        }
        return false;
    }

    public final int hashCode() {
        return org.bouncycastle.util.d.i(this.f5771a);
    }
}
