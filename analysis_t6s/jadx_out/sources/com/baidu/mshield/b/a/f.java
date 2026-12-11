package com.baidu.mshield.b.a;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f18368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f18369b;
        public String c;

        public a(int i3, String str, String str2) {
            this.f18368a = i3;
            this.f18369b = str;
            this.c = str2;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("CommandResult{result=");
            sb2.append(this.f18368a);
            sb2.append(", successMsg='");
            sb2.append(this.f18369b);
            sb2.append("', errorMsg='");
            return d1.p(this.c, "'}", sb2);
        }
    }

    public static a a(String str, boolean z10) {
        return a(new String[]{str}, z10, true);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0150 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0152 A[Catch: IOException -> 0x014e, TryCatch #5 {IOException -> 0x014e, blocks: (B:102:0x014a, B:106:0x0152, B:108:0x0157), top: B:133:0x014a }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0157 A[Catch: IOException -> 0x014e, TRY_LEAVE, TryCatch #5 {IOException -> 0x014e, blocks: (B:102:0x014a, B:106:0x0152, B:108:0x0157), top: B:133:0x014a }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0177 A[Catch: IOException -> 0x0173, TryCatch #2 {IOException -> 0x0173, blocks: (B:117:0x016f, B:121:0x0177, B:123:0x017c), top: B:131:0x016f }] */
    /* JADX WARN: Code duplicated, block: B:123:0x017c A[Catch: IOException -> 0x0173, TRY_LEAVE, TryCatch #2 {IOException -> 0x0173, blocks: (B:117:0x016f, B:121:0x0177, B:123:0x017c), top: B:131:0x016f }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0185  */
    /* JADX WARN: Code duplicated, block: B:133:0x014a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x012d A[Catch: IOException -> 0x0129, TryCatch #6 {IOException -> 0x0129, blocks: (B:86:0x0125, B:90:0x012d, B:92:0x0132), top: B:135:0x0125 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0132 A[Catch: IOException -> 0x0129, TRY_LEAVE, TryCatch #6 {IOException -> 0x0129, blocks: (B:86:0x0125, B:90:0x012d, B:92:0x0132), top: B:135:0x0125 }] */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x015e, code lost:
    
        if (r10 != 0) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0139, code lost:
    
        if (r10 != 0) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x013b, code lost:
    
        r9 = r11;
        r11 = r1;
        r1 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.baidu.mshield.b.a.f.a a(java.lang.String[] r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.b.a.f.a(java.lang.String[], boolean, boolean):com.baidu.mshield.b.a.f$a");
    }
}
