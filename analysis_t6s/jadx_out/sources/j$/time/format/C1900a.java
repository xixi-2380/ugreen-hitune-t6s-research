package j$.time.format;

import j$.time.chrono.Chronology;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: j$.time.format.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1900a extends z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f33280d;

    public C1900a(y yVar) {
        this.f33280d = yVar;
    }

    @Override // j$.time.format.z
    public final String c(Chronology chronology, j$.time.temporal.q qVar, long j, TextStyle textStyle, Locale locale) {
        return this.f33280d.a(j, textStyle);
    }

    @Override // j$.time.format.z
    public final String d(j$.time.temporal.q qVar, long j, TextStyle textStyle, Locale locale) {
        return this.f33280d.a(j, textStyle);
    }

    @Override // j$.time.format.z
    public final Iterator e(Chronology chronology, j$.time.temporal.q qVar, TextStyle textStyle, Locale locale) {
        List list = (List) ((HashMap) this.f33280d.f33334b).get(textStyle);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }

    @Override // j$.time.format.z
    public final Iterator f(j$.time.temporal.q qVar, TextStyle textStyle, Locale locale) {
        List list = (List) ((HashMap) this.f33280d.f33334b).get(textStyle);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }
}
