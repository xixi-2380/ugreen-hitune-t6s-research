package com.ugreen.care.repo.local;

import com.ugreen.iot.base.MyApplication;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Result;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static Object a(String str) {
        try {
            MyApplication myApplication = F0.a.f1568a;
            if (myApplication == null) {
                h.n("app");
                throw null;
            }
            InputStream inputStreamOpen = myApplication.getAssets().open(str);
            h.f(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, kotlin.text.c.f35000a), 8192);
            try {
                String strP = p000a.b.P(bufferedReader);
                bufferedReader.close();
                return Result.m708constructorimpl(strP);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            return Result.m708constructorimpl(kotlin.f.a(th3));
        }
    }
}
