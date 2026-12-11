package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.db.DataManagerDB_Impl;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC1517o implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f27955b;
    public final /* synthetic */ r c;

    public /* synthetic */ CallableC1517o(r rVar, List list, int i3) {
        this.f27954a = i3;
        this.c = rVar;
        this.f27955b = list;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f27954a) {
            case 0:
                r rVar = this.c;
                DataManagerDB_Impl dataManagerDB_Impl = rVar.f27961a;
                dataManagerDB_Impl.beginTransaction();
                try {
                    List<Long> listInsertAndReturnIdsList = rVar.f27962b.insertAndReturnIdsList(this.f27955b);
                    dataManagerDB_Impl.setTransactionSuccessful();
                    return listInsertAndReturnIdsList;
                } finally {
                    dataManagerDB_Impl.endTransaction();
                }
            default:
                StringBuilder sbW = androidx.compose.foundation.text.o.w("DELETE FROM files WHERE id IN (");
                List list = this.f27955b;
                com.bumptech.glide.d.e(sbW, list.size());
                sbW.append(")");
                String string = sbW.toString();
                DataManagerDB_Impl dataManagerDB_Impl2 = this.c.f27961a;
                T0.e eVarCompileStatement = dataManagerDB_Impl2.compileStatement(string);
                Iterator it = list.iterator();
                int i3 = 1;
                while (it.hasNext()) {
                    eVarCompileStatement.H(i3, (String) it.next());
                    i3++;
                }
                dataManagerDB_Impl2.beginTransaction();
                try {
                    Integer numValueOf = Integer.valueOf(eVarCompileStatement.k());
                    dataManagerDB_Impl2.setTransactionSuccessful();
                    return numValueOf;
                } finally {
                    dataManagerDB_Impl2.endTransaction();
                }
        }
    }
}
