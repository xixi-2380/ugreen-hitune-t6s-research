package org.apache.commons.lang3.time;

/* JADX INFO: renamed from: org.apache.commons.lang3.time.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2161b extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f36463b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2161b(int i3, int i10) {
        super(i3);
        this.f36463b = i10;
    }

    @Override // org.apache.commons.lang3.time.f
    public final int c(FastDateParser fastDateParser, int i3) {
        switch (this.f36463b) {
            case 0:
                return i3 < 100 ? fastDateParser.adjustYear(i3) : i3;
            case 1:
                return i3 - 1;
            case 2:
                if (i3 == 7) {
                    return 1;
                }
                return 1 + i3;
            case 3:
                if (i3 == 24) {
                    return 0;
                }
                return i3;
            default:
                if (i3 == 12) {
                    return 0;
                }
                return i3;
        }
    }
}
