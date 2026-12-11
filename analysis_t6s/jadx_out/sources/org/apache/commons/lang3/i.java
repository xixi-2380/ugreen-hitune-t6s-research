package org.apache.commons.lang3;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p079fd.a f36436a;

    static {
        p079fd.f fVar = new p079fd.f(new String[]{"\"", "\\\""}, new String[]{"\\", "\\\\"});
        String[][] strArr = p079fd.d.f30411i;
        p079fd.b[] bVarArr = {new p079fd.f((String[][]) strArr.clone())};
        p079fd.b[] bVarArr2 = new p079fd.b[2];
        bVarArr2[0] = fVar;
        System.arraycopy(bVarArr, 0, bVarArr2, 1, 1);
        p079fd.a aVar = new p079fd.a(bVarArr2);
        p079fd.b[] bVarArr3 = {new p079fd.e(0)};
        p079fd.b[] bVarArr4 = new p079fd.b[2];
        bVarArr4[0] = aVar;
        System.arraycopy(bVarArr3, 0, bVarArr4, 1, 1);
        f36436a = new p079fd.a(new p079fd.b[]{new p079fd.f(new String[]{"\"", "\\\""}, new String[]{"\\", "\\\\"}, new String[]{"/", "\\/"}), new p079fd.f((String[][]) strArr.clone()), new p079fd.e(0)});
        String[][] strArr2 = p079fd.d.f30407e;
        p079fd.f fVar2 = new p079fd.f((String[][]) strArr2.clone());
        String[][] strArr3 = p079fd.d.f30409g;
        p079fd.f fVar3 = new p079fd.f((String[][]) strArr2.clone());
        String[][] strArr4 = p079fd.d.f30404a;
        new p079fd.a(new p079fd.b[]{new p079fd.h(0), new p079fd.h(1), new p079fd.f((String[][]) p079fd.d.j.clone()), new p079fd.f(new String[]{"\\\\", "\\"}, new String[]{"\\\"", "\""}, new String[]{"\\'", "'"}, new String[]{"\\", ""})});
        String[][] strArr5 = p079fd.d.f30408f;
        p079fd.f fVar4 = new p079fd.f((String[][]) strArr5.clone());
        String[][] strArr6 = p079fd.d.f30405b;
    }

    public static final String a(String str) {
        p079fd.a aVar = f36436a;
        aVar.getClass();
        if (str == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter(str.length() * 2);
            int length = str.length();
            int iCharCount = 0;
            while (iCharCount < length) {
                int iA = aVar.a(str, iCharCount, stringWriter);
                if (iA == 0) {
                    char cCharAt = str.charAt(iCharCount);
                    stringWriter.write(cCharAt);
                    int i3 = iCharCount + 1;
                    if (Character.isHighSurrogate(cCharAt) && i3 < length) {
                        char cCharAt2 = str.charAt(i3);
                        if (Character.isLowSurrogate(cCharAt2)) {
                            stringWriter.write(cCharAt2);
                            iCharCount += 2;
                        }
                    }
                    iCharCount = i3;
                } else {
                    for (int i10 = 0; i10 < iA; i10++) {
                        iCharCount += Character.charCount(Character.codePointAt(str, iCharCount));
                    }
                }
            }
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }
}
