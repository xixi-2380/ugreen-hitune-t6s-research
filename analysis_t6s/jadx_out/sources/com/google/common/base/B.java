package com.google.common.base;

import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21504b;
    public long c;

    public String toString() {
        String str;
        switch (this.f21503a) {
            case 0:
                long jNanoTime = this.f21504b ? (System.nanoTime() - this.c) + 0 : 0L;
                TimeUnit timeUnit = TimeUnit.DAYS;
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                    timeUnit = TimeUnit.HOURS;
                    if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                        timeUnit = TimeUnit.MINUTES;
                        if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                            timeUnit = TimeUnit.SECONDS;
                            if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                                timeUnit = TimeUnit.MILLISECONDS;
                                if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                                    timeUnit = TimeUnit.MICROSECONDS;
                                    if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                                        timeUnit = timeUnit2;
                                    }
                                }
                            }
                        }
                    }
                }
                double dConvert = jNanoTime / timeUnit2.convert(1L, timeUnit);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(String.format(Locale.ROOT, "%.4g", Double.valueOf(dConvert)));
                sb2.append(" ");
                switch (A.f21502a[timeUnit.ordinal()]) {
                    case 1:
                        str = "ns";
                        break;
                    case 2:
                        str = "μs";
                        break;
                    case 3:
                        str = "ms";
                        break;
                    case 4:
                        str = "s";
                        break;
                    case 5:
                        str = "min";
                        break;
                    case 6:
                        str = LinkFormat.HOST;
                        break;
                    case 7:
                        str = LinkFormat.DOMAIN;
                        break;
                    default:
                        throw new AssertionError();
                }
                sb2.append(str);
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
