package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ar implements Comparable<ar> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f26491a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f26492b = -1;
    public String c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f26493d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f26494e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26495f = 0;

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(ar arVar) {
        ar arVar2 = arVar;
        if (arVar2 == null) {
            return 1;
        }
        long j = this.f26492b - arVar2.f26492b;
        if (j <= 0) {
            return j < 0 ? -1 : 0;
        }
        return 1;
    }
}
