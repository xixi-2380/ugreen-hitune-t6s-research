package org.joda.time.format;

import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class i extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36810d;

    public i(DateTimeFieldType dateTimeFieldType, int i3, boolean z10, int i10) {
        super(dateTimeFieldType, i3, z10);
        this.f36810d = i10;
    }

    @Override // org.joda.time.format.t
    public final int estimatePrintedLength() {
        return this.f36809b;
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, long j, org.joda.time.a aVar, int i3, DateTimeZone dateTimeZone, Locale locale) {
        int i10 = this.f36810d;
        try {
            u.a(stringBuffer, this.f36808a.getField(aVar).get(j), i10);
        } catch (RuntimeException unused) {
            kotlin.reflect.jvm.internal.impl.load.java.z.N(stringBuffer, i10);
        }
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, org.joda.time.i iVar, Locale locale) {
        DateTimeFieldType dateTimeFieldType = this.f36808a;
        boolean zIsSupported = iVar.isSupported(dateTimeFieldType);
        int i3 = this.f36810d;
        if (zIsSupported) {
            try {
                u.a(stringBuffer, iVar.get(dateTimeFieldType), i3);
                return;
            } catch (RuntimeException unused) {
                kotlin.reflect.jvm.internal.impl.load.java.z.N(stringBuffer, i3);
                return;
            }
        }
        kotlin.reflect.jvm.internal.impl.load.java.z.N(stringBuffer, i3);
    }
}
