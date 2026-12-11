package org.joda.time;

import com.aliyun.alink.linksdk.alcs.api.utils.AlcsConstUtils;
import java.io.Serializable;
import org.joda.convert.FromString;
import org.joda.time.base.BaseDuration;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Duration extends BaseDuration implements Serializable {
    public static final Duration ZERO = new Duration(0);
    private static final long serialVersionUID = 2471658376918L;

    public Duration(long j) {
        super(j);
    }

    public static Duration millis(long j) {
        return j == 0 ? ZERO : new Duration(j);
    }

    @FromString
    public static Duration parse(String str) {
        return new Duration(str);
    }

    public static Duration standardDays(long j) {
        return j == 0 ? ZERO : new Duration(com.bumptech.glide.e.J(86400000, j));
    }

    public static Duration standardHours(long j) {
        return j == 0 ? ZERO : new Duration(com.bumptech.glide.e.J(3600000, j));
    }

    public static Duration standardMinutes(long j) {
        return j == 0 ? ZERO : new Duration(com.bumptech.glide.e.J(AlcsConstUtils.HEARTBEAT_DEFAULT_TIME, j));
    }

    public static Duration standardSeconds(long j) {
        return j == 0 ? ZERO : new Duration(com.bumptech.glide.e.J(1000, j));
    }

    public long getStandardDays() {
        return getMillis() / 86400000;
    }

    public long getStandardHours() {
        return getMillis() / 3600000;
    }

    public long getStandardMinutes() {
        return getMillis() / 60000;
    }

    public long getStandardSeconds() {
        return getMillis() / 1000;
    }

    public Duration minus(long j) {
        return withDurationAdded(j, -1);
    }

    public Duration plus(long j) {
        return withDurationAdded(j, 1);
    }

    public Days toStandardDays() {
        return Days.days(com.bumptech.glide.e.N(getStandardDays()));
    }

    public Hours toStandardHours() {
        return Hours.hours(com.bumptech.glide.e.N(getStandardHours()));
    }

    public Minutes toStandardMinutes() {
        return Minutes.minutes(com.bumptech.glide.e.N(getStandardMinutes()));
    }

    public Seconds toStandardSeconds() {
        return Seconds.seconds(com.bumptech.glide.e.N(getStandardSeconds()));
    }

    public Duration withDurationAdded(long j, int i3) {
        if (j == 0 || i3 == 0) {
            return this;
        }
        return new Duration(com.bumptech.glide.e.H(getMillis(), com.bumptech.glide.e.J(i3, j)));
    }

    public Duration withMillis(long j) {
        return j == getMillis() ? this : new Duration(j);
    }

    public Duration(long j, long j2) {
        super(j, j2);
    }

    public Duration minus(f fVar) {
        return fVar == null ? this : withDurationAdded(fVar.getMillis(), -1);
    }

    public Duration plus(f fVar) {
        return fVar == null ? this : withDurationAdded(fVar.getMillis(), 1);
    }

    public Duration(g gVar, g gVar2) {
        super(gVar, gVar2);
    }

    public Duration(Object obj) {
        super(obj);
    }

    public Duration withDurationAdded(f fVar, int i3) {
        return (fVar == null || i3 == 0) ? this : withDurationAdded(fVar.getMillis(), i3);
    }

    @Override // ye.b
    public Duration toDuration() {
        return this;
    }
}
