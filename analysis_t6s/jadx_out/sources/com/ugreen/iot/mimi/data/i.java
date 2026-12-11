package com.ugreen.iot.mimi.data;

import com.ugreen.data.MimiBindInfo;
import com.ugreen.data.UserInfo;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.m;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements com.ugreen.common.session.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28428a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f28429b;
    public e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f28430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f28431e;

    public static f d(String str, String str2, String str3, String str4) {
        e eVar = new e(str, str2);
        if (q.N0(str) || q.N0(str2)) {
            throw new IllegalArgumentException("Mimi account context is incomplete");
        }
        String string = q.l1(str3).toString();
        String upperCase = q.l1(str4).toString().toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.h.f(upperCase, "toUpperCase(...)");
        if (string.length() <= 0) {
            throw new IllegalArgumentException("Mimi productSerialNo must not be blank");
        }
        if (upperCase.length() > 0) {
            return new f(eVar, string, upperCase);
        }
        throw new IllegalArgumentException("Mimi deviceMac must not be blank");
    }

    public static String h(String str) {
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String upperCase = sb2.toString().toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.h.f(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @Override // com.ugreen.common.session.a
    public final void a() {
        synchronized (this.f28428a) {
            j(null);
        }
    }

    @Override // com.ugreen.common.session.a
    public final void c(String appUrl, com.ugreen.common.session.b bVar) {
        kotlin.jvm.internal.h.g(appUrl, "appUrl");
        UserInfo userInfo = bVar.c;
        String userId = userInfo != null ? userInfo.getUserId() : null;
        if (userId == null) {
            userId = "";
        }
        e eVar = new e(appUrl, userId);
        if (q.N0(appUrl) || q.N0(userId)) {
            eVar = null;
        }
        if (eVar == null) {
            synchronized (this.f28428a) {
                j(null);
            }
        } else {
            synchronized (this.f28428a) {
                if (!kotlin.jvm.internal.h.b(this.c, eVar)) {
                    j(eVar);
                }
            }
        }
    }

    public final void e(e eVar, long j) {
        boolean z10;
        synchronized (this.f28428a) {
            z10 = kotlin.jvm.internal.h.b(this.c, eVar) && this.f28429b == j;
        }
        if (!z10) {
            throw new CancellationException("Mimi account changed during binding operation");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(f fVar, ContinuationImpl continuationImpl) {
        RemoteMimiIdentityDataSource$fetchAnonymousId$1 remoteMimiIdentityDataSource$fetchAnonymousId$1;
        Object objY;
        if (continuationImpl instanceof RemoteMimiIdentityDataSource$fetchAnonymousId$1) {
            remoteMimiIdentityDataSource$fetchAnonymousId$1 = (RemoteMimiIdentityDataSource$fetchAnonymousId$1) continuationImpl;
            int i3 = remoteMimiIdentityDataSource$fetchAnonymousId$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                remoteMimiIdentityDataSource$fetchAnonymousId$1.label = i3 - Integer.MIN_VALUE;
            } else {
                remoteMimiIdentityDataSource$fetchAnonymousId$1 = new RemoteMimiIdentityDataSource$fetchAnonymousId$1(this, continuationImpl);
            }
        } else {
            remoteMimiIdentityDataSource$fetchAnonymousId$1 = new RemoteMimiIdentityDataSource$fetchAnonymousId$1(this, continuationImpl);
        }
        Object obj = remoteMimiIdentityDataSource$fetchAnonymousId$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = remoteMimiIdentityDataSource$fetchAnonymousId$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            String str = fVar.f28423b;
            String str2 = fVar.c;
            remoteMimiIdentityDataSource$fetchAnonymousId$1.L$0 = fVar;
            remoteMimiIdentityDataSource$fetchAnonymousId$1.label = 1;
            objY = com.ugreen.net.b.f29384a.y(str, str2, remoteMimiIdentityDataSource$fetchAnonymousId$1);
            if (objY == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fVar = (f) remoteMimiIdentityDataSource$fetchAnonymousId$1.L$0;
            kotlin.f.b(obj);
            objY = ((Result) obj).getValue();
        }
        kotlin.f.b(objY);
        MimiBindInfo mimiBindInfo = (MimiBindInfo) objY;
        if (mimiBindInfo != null) {
            String anonymousId = mimiBindInfo.getAnonymousId();
            String string = anonymousId != null ? q.l1(anonymousId).toString() : null;
            if (string == null) {
                string = "";
            }
            if (string.length() != 0) {
                String userId = mimiBindInfo.getUserId();
                String string2 = userId != null ? q.l1(userId).toString() : null;
                if (string2 == null) {
                    string2 = "";
                }
                if (string2.length() != 0 && !string2.equals(fVar.f28422a.f28421b)) {
                    throw new IllegalStateException("Mimi binding information belongs to another UGREEN account");
                }
                String productSerialNo = mimiBindInfo.getProductSerialNo();
                String string3 = productSerialNo != null ? q.l1(productSerialNo).toString() : null;
                if (string3 == null) {
                    string3 = "";
                }
                if (string3.length() != 0 && !string3.equals(fVar.f28423b)) {
                    throw new IllegalStateException("Mimi binding information belongs to another product");
                }
                String deviceMac = mimiBindInfo.getDeviceMac();
                String string4 = deviceMac != null ? q.l1(deviceMac).toString() : null;
                String str3 = string4 != null ? string4 : "";
                if (str3.length() != 0) {
                    if (!h(str3).equals(h(fVar.c))) {
                        throw new IllegalStateException("Mimi binding information belongs to another device");
                    }
                }
                return string;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0185  */
    /* JADX WARN: Code duplicated, block: B:124:0x018e A[Catch: all -> 0x0191, TRY_LEAVE, TryCatch #1 {, blocks: (B:122:0x018a, B:124:0x018e), top: B:139:0x018a }] */
    /* JADX WARN: Code duplicated, block: B:133:0x019c  */
    /* JADX WARN: Code duplicated, block: B:139:0x018a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0095 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:24:0x0060, B:26:0x006a, B:29:0x0073, B:31:0x0077, B:35:0x0081, B:37:0x0085, B:39:0x0089, B:45:0x00a4, B:44:0x0095), top: B:137:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:86:0x011d  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c2, code lost:
    
        if (r15 == r1) goto L64;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.ugreen.iot.mimi.data.i] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [T] */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.ugreen.iot.mimi.data.h] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.mimi.data.i.g(java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, String str2, String str3, String str4, ContinuationImpl continuationImpl) {
        RemoteMimiIdentityDataSource$removeBinding$1 remoteMimiIdentityDataSource$removeBinding$1;
        f fVarD;
        long j;
        Object value;
        long j2;
        if (continuationImpl instanceof RemoteMimiIdentityDataSource$removeBinding$1) {
            remoteMimiIdentityDataSource$removeBinding$1 = (RemoteMimiIdentityDataSource$removeBinding$1) continuationImpl;
            int i3 = remoteMimiIdentityDataSource$removeBinding$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                remoteMimiIdentityDataSource$removeBinding$1.label = i3 - Integer.MIN_VALUE;
            } else {
                remoteMimiIdentityDataSource$removeBinding$1 = new RemoteMimiIdentityDataSource$removeBinding$1(this, continuationImpl);
            }
        } else {
            remoteMimiIdentityDataSource$removeBinding$1 = new RemoteMimiIdentityDataSource$removeBinding$1(this, continuationImpl);
        }
        Object obj = remoteMimiIdentityDataSource$removeBinding$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = remoteMimiIdentityDataSource$removeBinding$1.label;
        boolean z10 = true;
        if (i10 == 0) {
            kotlin.f.b(obj);
            fVarD = d(str, str2, str3, str4);
            e eVar = fVarD.f28422a;
            synchronized (this.f28428a) {
                try {
                    if (!kotlin.jvm.internal.h.b(this.c, eVar)) {
                        j(eVar);
                    }
                    j = this.f28429b;
                } catch (Throwable th) {
                    throw th;
                }
            }
            com.ugreen.net.b bVar = com.ugreen.net.b.f29384a;
            String str5 = fVarD.f28423b;
            String str6 = fVarD.c;
            remoteMimiIdentityDataSource$removeBinding$1.L$0 = fVarD;
            remoteMimiIdentityDataSource$removeBinding$1.J$0 = j;
            remoteMimiIdentityDataSource$removeBinding$1.label = 1;
            Object objC0 = bVar.c0(str5, str6, remoteMimiIdentityDataSource$removeBinding$1);
            if (objC0 == coroutineSingletons) {
                return coroutineSingletons;
            }
            value = objC0;
            j2 = j;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = remoteMimiIdentityDataSource$removeBinding$1.J$0;
            fVarD = (f) remoteMimiIdentityDataSource$removeBinding$1.L$0;
            kotlin.f.b(obj);
            value = ((Result) obj).getValue();
        }
        kotlin.f.b(value);
        e(fVarD.f28422a, j2);
        synchronized (this.f28428a) {
            try {
                if (!kotlin.jvm.internal.h.b(this.c, fVarD.f28422a) || this.f28429b != j2) {
                    z10 = false;
                }
                if (z10) {
                    this.f28430d = new g(fVarD, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            return m.f33901a;
        }
        throw new CancellationException("Mimi account changed while unbinding the device");
    }

    public final void j(e eVar) {
        this.f28429b++;
        this.c = eVar;
        this.f28430d = null;
        h hVar = this.f28431e;
        if (hVar != null) {
            hVar.c.E(new CancellationException("Mimi binding lookup replaced by another account"));
        }
        this.f28431e = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ae, code lost:
    
        if (r12 == r1) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.mimi.data.i.k(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.ugreen.common.session.a
    public final void b() {
    }
}
