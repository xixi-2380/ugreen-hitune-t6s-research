package com.ugreen.db.room.base.dao.languagepack;

import com.ugreen.db.room.base.db.LanguagePackDB_Impl;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w9.c f28094b;
    public final /* synthetic */ z c;

    public /* synthetic */ s(z zVar, w9.c cVar, int i3) {
        this.f28093a = i3;
        this.c = zVar;
        this.f28094b = cVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f28093a) {
            case 0:
                z zVar = this.c;
                LanguagePackDB_Impl languagePackDB_Impl = zVar.f28115a;
                languagePackDB_Impl.beginTransaction();
                try {
                    Long lValueOf = Long.valueOf(zVar.f28116b.insertAndReturnId(this.f28094b));
                    languagePackDB_Impl.setTransactionSuccessful();
                    return lValueOf;
                } finally {
                    languagePackDB_Impl.endTransaction();
                }
            case 1:
                z zVar2 = this.c;
                LanguagePackDB_Impl languagePackDB_Impl2 = zVar2.f28115a;
                languagePackDB_Impl2.beginTransaction();
                try {
                    int iHandle = zVar2.c.handle(this.f28094b);
                    languagePackDB_Impl2.setTransactionSuccessful();
                    return Integer.valueOf(iHandle);
                } finally {
                    languagePackDB_Impl2.endTransaction();
                }
            default:
                z zVar3 = this.c;
                LanguagePackDB_Impl languagePackDB_Impl3 = zVar3.f28115a;
                languagePackDB_Impl3.beginTransaction();
                try {
                    int iHandle2 = zVar3.f28117d.handle(this.f28094b);
                    languagePackDB_Impl3.setTransactionSuccessful();
                    return Integer.valueOf(iHandle2);
                } finally {
                    languagePackDB_Impl3.endTransaction();
                }
        }
    }
}
