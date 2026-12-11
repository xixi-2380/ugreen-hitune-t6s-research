package com.ugreen.db.room.base.dao.whitenoise;

import androidx.compose.foundation.text.o;
import com.ugreen.db.room.base.db.WhiteNoiseDB_Impl;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f28136b;
    public final /* synthetic */ h c;

    public /* synthetic */ g(h hVar, List list, int i3) {
        this.f28135a = i3;
        this.c = hVar;
        this.f28136b = list;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f28135a) {
            case 0:
                StringBuilder sbW = o.w("DELETE FROM ug_white_noise WHERE serialNo IN (");
                List list = this.f28136b;
                com.bumptech.glide.d.e(sbW, list.size());
                sbW.append(")");
                String string = sbW.toString();
                WhiteNoiseDB_Impl whiteNoiseDB_Impl = this.c.f28137a;
                T0.e eVarCompileStatement = whiteNoiseDB_Impl.compileStatement(string);
                Iterator it = list.iterator();
                int i3 = 1;
                while (it.hasNext()) {
                    eVarCompileStatement.H(i3, (String) it.next());
                    i3++;
                }
                whiteNoiseDB_Impl.beginTransaction();
                try {
                    Integer numValueOf = Integer.valueOf(eVarCompileStatement.k());
                    whiteNoiseDB_Impl.setTransactionSuccessful();
                    return numValueOf;
                } finally {
                    whiteNoiseDB_Impl.endTransaction();
                }
            default:
                h hVar = this.c;
                WhiteNoiseDB_Impl whiteNoiseDB_Impl2 = hVar.f28137a;
                whiteNoiseDB_Impl2.beginTransaction();
                try {
                    List<Long> listInsertAndReturnIdsList = hVar.f28138b.insertAndReturnIdsList(this.f28136b);
                    whiteNoiseDB_Impl2.setTransactionSuccessful();
                    return listInsertAndReturnIdsList;
                } finally {
                    whiteNoiseDB_Impl2.endTransaction();
                }
        }
    }
}
