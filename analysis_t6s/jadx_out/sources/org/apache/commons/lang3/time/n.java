package org.apache.commons.lang3.time;

import com.aliyun.alink.linksdk.alcs.api.utils.AlcsConstUtils;
import java.io.IOException;
import java.util.Calendar;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f36479b = new n(3);
    public static final n c = new n(5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f36480d = new n(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36481a;

    public n(int i3) {
        this.f36481a = i3;
    }

    @Override // org.apache.commons.lang3.time.q
    public final int a() {
        return this.f36481a;
    }

    @Override // org.apache.commons.lang3.time.q
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        int i3 = calendar.get(16) + calendar.get(15);
        if (i3 == 0) {
            appendable.append("Z");
            return;
        }
        if (i3 < 0) {
            appendable.append(Soundex.SILENT_MARKER);
            i3 = -i3;
        } else {
            appendable.append('+');
        }
        int i10 = i3 / 3600000;
        FastDatePrinter.appendDigits(appendable, i10);
        int i11 = this.f36481a;
        if (i11 < 5) {
            return;
        }
        if (i11 == 6) {
            appendable.append(':');
        }
        FastDatePrinter.appendDigits(appendable, (i3 / AlcsConstUtils.HEARTBEAT_DEFAULT_TIME) - (i10 * 60));
    }
}
