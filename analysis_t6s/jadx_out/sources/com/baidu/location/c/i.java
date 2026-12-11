package com.baidu.location.c;

import android.content.pm.ProviderInfo;
import android.database.Cursor;
import com.baidu.location.BDLocation;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
class i implements Callable<BDLocation> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String[] f16538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f16539b;

    public i(h hVar, String[] strArr) {
        this.f16539b = hVar;
        this.f16538a = strArr;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0050 A[EXC_TOP_SPLITTER, PHI: r1 r2
  0x0050: PHI (r1v6 android.database.Cursor) = 
  (r1v4 android.database.Cursor)
  (r1v5 android.database.Cursor)
  (r1v10 android.database.Cursor)
  (r1v13 android.database.Cursor)
 binds: [B:27:0x0061, B:16:0x004e, B:42:0x0089, B:32:0x0079] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r2v6 com.baidu.location.BDLocation) = 
  (r2v15 com.baidu.location.BDLocation)
  (r2v5 com.baidu.location.BDLocation)
  (r2v17 com.baidu.location.BDLocation)
  (r2v12 com.baidu.location.BDLocation)
 binds: [B:27:0x0061, B:16:0x004e, B:42:0x0089, B:32:0x0079] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BDLocation call() throws Throwable {
        Cursor cursorQuery;
        BDLocation bDLocation = new BDLocation();
        if (this.f16538a.length <= 0) {
            return bDLocation;
        }
        Cursor cursor = null;
        bDLocationA = null;
        bDLocationA = null;
        bDLocationA = null;
        BDLocation bDLocationA = null;
        Cursor cursor2 = null;
        ProviderInfo providerInfoResolveContentProvider = null;
        for (String str : this.f16539b.f16528i.o()) {
            try {
                providerInfoResolveContentProvider = h.f16522b.getPackageManager().resolveContentProvider(str, 0);
            } catch (Exception unused) {
                providerInfoResolveContentProvider = null;
            }
            if (providerInfoResolveContentProvider != null) {
                break;
            }
        }
        if (providerInfoResolveContentProvider != null) {
            try {
                cursorQuery = h.f16522b.getContentResolver().query(h.c(providerInfoResolveContentProvider.authority), this.f16538a, null, null, null);
                try {
                    bDLocationA = j.a(cursorQuery);
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Exception unused2) {
                        }
                    }
                } catch (Exception unused3) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused5) {
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            try {
                cursorQuery = this.f16539b.f16526g.a(new j.a(this.f16538a));
                try {
                    bDLocationA = j.a(cursorQuery);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Exception unused6) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cursor2 = cursorQuery;
                    if (cursor2 != null) {
                        try {
                            cursor2.close();
                        } catch (Exception unused7) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused8) {
                cursorQuery = null;
            } catch (Throwable th4) {
                th = th4;
            }
        }
        if (bDLocationA != null && bDLocationA.getLocType() != 67) {
            bDLocationA.setLocType(66);
        }
        return bDLocationA;
    }
}
