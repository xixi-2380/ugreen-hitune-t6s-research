package org.apache.commons.text;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final char[] f36505g;

    public c(char[] cArr) {
        char[] cArr2 = (char[]) cArr.clone();
        this.f36505g = cArr2;
        Arrays.sort(cArr2);
    }

    @Override // org.apache.commons.text.e
    public final int a(char[] cArr, int i3) {
        return Arrays.binarySearch(this.f36505g, cArr[i3]) >= 0 ? 1 : 0;
    }
}
