package com.ugreen.db.room.base;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
    
        if (r11 == r1) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(com.ugreen.db.room.base.b r9, java.lang.Object r10, kotlin.coroutines.Continuation r11) {
        /*
            boolean r0 = r11 instanceof com.ugreen.db.room.base.BaseDao$insertOrUpdate$1
            if (r0 == 0) goto L13
            r0 = r11
            com.ugreen.db.room.base.BaseDao$insertOrUpdate$1 r0 = (com.ugreen.db.room.base.BaseDao$insertOrUpdate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ugreen.db.room.base.BaseDao$insertOrUpdate$1 r0 = new com.ugreen.db.room.base.BaseDao$insertOrUpdate$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L51
            if (r2 == r6) goto L47
            if (r2 == r5) goto L3d
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            kotlin.f.b(r11)
            return r11
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L39:
            kotlin.f.b(r11)
            goto L86
        L3d:
            java.lang.Object r9 = r0.L$1
            java.lang.Object r10 = r0.L$0
            com.ugreen.db.room.base.b r10 = (com.ugreen.db.room.base.b) r10
            kotlin.f.b(r11)
            goto L79
        L47:
            java.lang.Object r10 = r0.L$1
            java.lang.Object r9 = r0.L$0
            com.ugreen.db.room.base.b r9 = (com.ugreen.db.room.base.b) r9
            kotlin.f.b(r11)
            goto L61
        L51:
            kotlin.f.b(r11)
            r0.L$0 = r9
            r0.L$1 = r10
            r0.label = r6
            java.lang.Object r11 = r9.exists(r10, r0)
            if (r11 != r1) goto L61
            goto La3
        L61:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L97
            r0.L$0 = r9
            r0.L$1 = r10
            r0.label = r5
            java.lang.Object r11 = r9.update(r10, r0)
            if (r11 != r1) goto L76
            goto La3
        L76:
            r8 = r10
            r10 = r9
            r9 = r8
        L79:
            r0.L$0 = r7
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r11 = r10.getItemId(r9, r0)
            if (r11 != r1) goto L86
            goto La3
        L86:
            java.lang.Long r11 = (java.lang.Long) r11
            if (r11 == 0) goto L8f
            long r9 = r11.longValue()
            goto L91
        L8f:
            r9 = -1
        L91:
            java.lang.Long r11 = new java.lang.Long
            r11.<init>(r9)
            return r11
        L97:
            r0.L$0 = r7
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r9 = r9.insert(r10, r0)
            if (r9 != r1) goto La4
        La3:
            return r1
        La4:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.db.room.base.a.a(com.ugreen.db.room.base.b, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
