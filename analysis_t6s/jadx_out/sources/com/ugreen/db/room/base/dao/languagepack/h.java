package com.ugreen.db.room.base.dao.languagepack;

import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w9.b f28043b;
    public final /* synthetic */ p c;

    public /* synthetic */ h(p pVar, w9.b bVar, int i3) {
        this.f28042a = i3;
        this.c = pVar;
        this.f28043b = bVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f28042a) {
            case 0:
                p pVar = this.c;
                LanguagePackDB_Impl languagePackDB_Impl = pVar.f28076a;
                languagePackDB_Impl.beginTransaction();
                try {
                    Long lValueOf = Long.valueOf(pVar.f28077b.insertAndReturnId(this.f28043b));
                    languagePackDB_Impl.setTransactionSuccessful();
                    return lValueOf;
                } finally {
                    languagePackDB_Impl.endTransaction();
                }
            case 1:
                p pVar2 = this.c;
                LanguagePackDB_Impl languagePackDB_Impl2 = pVar2.f28076a;
                languagePackDB_Impl2.beginTransaction();
                try {
                    int iHandle = pVar2.c.handle(this.f28043b);
                    languagePackDB_Impl2.setTransactionSuccessful();
                    return Integer.valueOf(iHandle);
                } finally {
                    languagePackDB_Impl2.endTransaction();
                }
            default:
                p pVar3 = this.c;
                LanguagePackDB_Impl languagePackDB_Impl3 = pVar3.f28076a;
                languagePackDB_Impl3.beginTransaction();
                try {
                    int iHandle2 = pVar3.f28078d.handle(this.f28043b);
                    languagePackDB_Impl3.setTransactionSuccessful();
                    return Integer.valueOf(iHandle2);
                } finally {
                    languagePackDB_Impl3.endTransaction();
                }
        }
    }
}
