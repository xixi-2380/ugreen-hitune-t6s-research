package com.google.common.util.concurrent;

/* JADX INFO: renamed from: com.google.common.util.concurrent.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1318f extends H {
    @Override // com.google.common.util.concurrent.H
    public final boolean a(AbstractC1327o abstractC1327o, C1315c c1315c, C1315c c1315c2) {
        synchronized (abstractC1327o) {
            try {
                if (abstractC1327o.f22108b != c1315c) {
                    return false;
                }
                abstractC1327o.f22108b = c1315c2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.common.util.concurrent.H
    public final boolean b(AbstractC1327o abstractC1327o, Object obj, Object obj2) {
        synchronized (abstractC1327o) {
            try {
                if (abstractC1327o.f22107a != obj) {
                    return false;
                }
                abstractC1327o.f22107a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.common.util.concurrent.H
    public final boolean c(AbstractC1327o abstractC1327o, C1326n c1326n, C1326n c1326n2) {
        synchronized (abstractC1327o) {
            try {
                if (abstractC1327o.c != c1326n) {
                    return false;
                }
                abstractC1327o.c = c1326n2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.common.util.concurrent.H
    public final C1315c e(AbstractC1327o abstractC1327o) {
        C1315c c1315c;
        C1315c c1315c2 = C1315c.f22087d;
        synchronized (abstractC1327o) {
            try {
                c1315c = abstractC1327o.f22108b;
                if (c1315c != c1315c2) {
                    abstractC1327o.f22108b = c1315c2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1315c;
    }

    @Override // com.google.common.util.concurrent.H
    public final C1326n f(AbstractC1327o abstractC1327o) {
        C1326n c1326n;
        C1326n c1326n2 = C1326n.c;
        synchronized (abstractC1327o) {
            try {
                c1326n = abstractC1327o.c;
                if (c1326n != c1326n2) {
                    abstractC1327o.c = c1326n2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1326n;
    }

    @Override // com.google.common.util.concurrent.H
    public final void i(C1326n c1326n, C1326n c1326n2) {
        c1326n.f22102b = c1326n2;
    }

    @Override // com.google.common.util.concurrent.H
    public final void j(C1326n c1326n, Thread thread) {
        c1326n.f22101a = thread;
    }
}
