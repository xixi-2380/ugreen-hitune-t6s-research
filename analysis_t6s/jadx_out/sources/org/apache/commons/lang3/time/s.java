package org.apache.commons.lang3.time;

import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class s implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f36486b;

    public s(int i3, String[] strArr) {
        this.f36485a = i3;
        this.f36486b = strArr;
    }

    @Override // org.apache.commons.lang3.time.q
    public final int a() {
        String[] strArr = this.f36486b;
        int length = strArr.length;
        int i3 = 0;
        while (true) {
            length--;
            if (length < 0) {
                return i3;
            }
            int length2 = strArr[length].length();
            if (length2 > i3) {
                i3 = length2;
            }
        }
    }

    @Override // org.apache.commons.lang3.time.q
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        appendable.append(this.f36486b[calendar.get(this.f36485a)]);
    }
}
