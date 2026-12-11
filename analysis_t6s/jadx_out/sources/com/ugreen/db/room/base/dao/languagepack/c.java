package com.ugreen.db.room.base.dao.languagepack;

import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w9.a f28027b;
    public final /* synthetic */ f c;

    public /* synthetic */ c(f fVar, w9.a aVar, int i3) {
        this.f28026a = i3;
        this.c = fVar;
        this.f28027b = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f28026a) {
            case 0:
                f fVar = this.c;
                LanguagePackDB_Impl languagePackDB_Impl = fVar.f28032a;
                languagePackDB_Impl.beginTransaction();
                try {
                    int iHandle = fVar.c.handle(this.f28027b);
                    languagePackDB_Impl.setTransactionSuccessful();
                    return Integer.valueOf(iHandle);
                } finally {
                    languagePackDB_Impl.endTransaction();
                }
            case 1:
                f fVar2 = this.c;
                LanguagePackDB_Impl languagePackDB_Impl2 = fVar2.f28032a;
                languagePackDB_Impl2.beginTransaction();
                try {
                    int iHandle2 = fVar2.f28034d.handle(this.f28027b);
                    languagePackDB_Impl2.setTransactionSuccessful();
                    return Integer.valueOf(iHandle2);
                } finally {
                    languagePackDB_Impl2.endTransaction();
                }
            default:
                f fVar3 = this.c;
                LanguagePackDB_Impl languagePackDB_Impl3 = fVar3.f28032a;
                languagePackDB_Impl3.beginTransaction();
                try {
                    Long lValueOf = Long.valueOf(fVar3.f28033b.insertAndReturnId(this.f28027b));
                    languagePackDB_Impl3.setTransactionSuccessful();
                    return lValueOf;
                } finally {
                    languagePackDB_Impl3.endTransaction();
                }
        }
    }
}
