package p103hb;

import Qa.b;
import io.mimi.sdk.core.model.tests.MimiTestType;
import java.util.Locale;
import kotlin.jvm.internal.h;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g {
    /* JADX WARN: Code duplicated, block: B:35:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        r3 = r3.getConnectionType();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final io.mimi.sdk.core.model.tests.MimiTestConfiguration a(java.util.List r7, io.mimi.sdk.core.model.tests.MimiTestType r8, kotlin.jvm.functions.Function1 r9) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p103hb.g.a(java.util.List, io.mimi.sdk.core.model.tests.MimiTestType, kotlin.jvm.functions.Function1):io.mimi.sdk.core.model.tests.MimiTestConfiguration");
    }

    public static final MimiTestType b(String str) {
        try {
            String upperCase = str.toUpperCase(Locale.ROOT);
            h.f(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            return MimiTestType.valueOf(upperCase);
        } catch (Exception e10) {
            new b("MimiTestConfigurationMapper");
            e.t("MimiTestConfigurationMapper", 3, "Unrecognized test type when mapping from: " + str, e10);
            return null;
        }
    }
}
