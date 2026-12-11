package com.baidu.mshield.x0.i;

import android.content.Context;
import android.content.Intent;
import com.baidu.mshield.x0.a.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static void a(Context context, Intent intent) {
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    public static void a(Context context, String str) {
        byte b10;
        if (str == null) {
            return;
        }
        try {
            com.baidu.mshield.b.c.a.b("secac=".concat(str));
            int iHashCode = str.hashCode();
            if (iHashCode != 1083937949) {
                if (iHashCode == 1278732294 && str.equals("com.baidu.mshield.x0.detect.app.fr")) {
                    b10 = 1;
                } else {
                    b10 = -1;
                }
            } else if (str.equals("com.baidu.mshield.x0.timer.pp.action")) {
                b10 = 0;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                a(context);
            } else {
                if (b10 != 1) {
                    return;
                }
                d.a(context);
                com.baidu.mshield.x0.b.b.c(context);
            }
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }

    public static void a(Context context) {
        try {
            com.baidu.mshield.x0.h.a.a(context).a((com.baidu.mshield.x0.h.a.InterfaceC0105a) new b(context), true);
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }
}
