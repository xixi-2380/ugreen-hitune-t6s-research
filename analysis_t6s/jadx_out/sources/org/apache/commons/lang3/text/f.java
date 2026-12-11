package org.apache.commons.lang3.text;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f36448g;

    @Override // org.apache.commons.lang3.text.g
    public final int a(char[] cArr, int i3) {
        switch (this.f36448g) {
            case 0:
                return 0;
            default:
                return cArr[i3] <= ' ' ? 1 : 0;
        }
    }
}
