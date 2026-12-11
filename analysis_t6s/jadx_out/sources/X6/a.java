package X6;

import I6.e;
import Q3.l;
import R6.d;
import S6.c;
import Z6.j;
import Z6.k;
import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import com.realsil.sdk.dfu.exception.LoadFileException;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f5743a = p000a.a.f6897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f5744b = p000a.a.f6898b;

    public static int a(P6.a aVar, int i3, k kVar) {
        return (kVar == null || e.b(aVar, kVar.i(i3))) ? 1 : 2;
    }

    public static int b(P6.a aVar, k kVar) {
        if (kVar != null) {
            R6.a aVarD = R6.a.d(kVar.f6776f, aVar.f4093o);
            boolean z10 = f5743a;
            if (aVarD == null) {
                F6.b.e(String.format("image(binId=0x%04X) not defined, ignore section size check", Integer.valueOf(aVar.f4093o)), z10);
                return 1;
            }
            if (!aVarD.f4498e) {
                F6.b.e("not support version check , ignore section size check", z10);
                return 1;
            }
            F6.b.i(aVarD.toString());
            if (!e.b(aVar, kVar.h(aVarD.f4495a))) {
                return 2;
            }
        }
        return 1;
    }

    public static int c(P6.a aVar, k kVar, int i3) {
        int i10;
        int i11;
        long j;
        long j2 = aVar.f4090l;
        int i12 = aVar.f4089i;
        j jVarI = kVar.i(aVar.k);
        boolean z10 = f5743a;
        if (jVarI != null) {
            long j3 = jVarI.f6740d;
            if (j3 == 4294967295L || j3 == -1) {
                i10 = -1;
                i11 = i12;
                j = j2;
                F6.b.i(String.format("invalid active version:0x%04X, no need to check", Long.valueOf(j)));
            } else {
                i11 = i12;
                j = j2;
                i10 = -1;
                if (l.l(kVar.f6776f, aVar.f4093o, aVar.k, j, i11, kVar.f6769b, j3, kVar.f6777g, i3, kVar.f6756O) == -1) {
                    F6.b.i(String.format(Locale.US, "active image: file(%08X) < device(%08X)", Long.valueOf(j), Long.valueOf(jVarI.f6740d)));
                    return -1;
                }
                F6.b.j(String.format("active version validate ok :0x%04X", Long.valueOf(j)), z10);
            }
        } else {
            i10 = -1;
            i11 = i12;
            j = j2;
        }
        j jVarK = kVar.k(aVar.k);
        if (jVarK == null) {
            return 1;
        }
        long j9 = j;
        int i13 = i11;
        long j10 = jVarK.f6740d;
        if (j10 == 4294967295L || j10 == -1) {
            F6.b.i(String.format("invalid inactive version:0x%04X, no need to check", Long.valueOf(j9)));
            return 1;
        }
        int i14 = i10;
        if (l.l(kVar.f6776f, aVar.f4093o, aVar.k, j9, i13, kVar.f6769b, j10, kVar.f6777g, i3, kVar.f6756O) == i14) {
            F6.b.i(String.format(Locale.US, "inactive image:  file(%08X) < device(%08X)", Long.valueOf(j9), Long.valueOf(jVarK.f6740d)));
            return i14;
        }
        F6.b.j(String.format("inactive version validate ok :0x%04X", Long.valueOf(j9)), z10);
        return 1;
    }

    public static P6.a d(int i3, InputStream inputStream, long j, long j2, int i10, boolean z10) {
        if (f5744b) {
            F6.b.i(String.format(Locale.US, "icType=0x%02X, skipOffset=%d,imageHeadsetOffset=%d", Integer.valueOf(i3), Long.valueOf(j), Integer.valueOf(i10)));
        }
        inputStream.skip(j);
        if (i3 <= 3) {
            return new P6.a(inputStream, j2, i10, z10, 2);
        }
        if (i3 == 4 || i3 == 6 || i3 == 7 || i3 == 8) {
            return new P6.a(inputStream, j2, i10, z10, 1);
        }
        if (i3 == 11 || i3 == 17 || i3 == 19 || i3 == 10 || i3 == 13) {
            return new P6.a(inputStream, j2, i10, z10, 0);
        }
        if (i3 == 5 || i3 == 9 || i3 == 12 || i3 == 14) {
            return new P6.a(inputStream, j2, i10, z10, 3);
        }
        if (i3 == 15) {
            return new P6.a(inputStream, j2, i10, z10, 5);
        }
        if (i3 == 16) {
            return new P6.a(inputStream, j2, i10, z10, 4);
        }
        F6.b.d(String.format("not support icType=0x%02X", Integer.valueOf(i3)));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:104:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:106:0x01da  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:111:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:113:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:115:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:126:0x022b A[EDGE_INSN: B:126:0x022b->B:127:0x022c BREAK  A[LOOP:0: B:121:0x0217->B:125:0x0228]] */
    /* JADX WARN: Code duplicated, block: B:128:0x022e  */
    /* JADX WARN: Code duplicated, block: B:130:0x023f  */
    /* JADX WARN: Code duplicated, block: B:143:0x0279  */
    /* JADX WARN: Code duplicated, block: B:156:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:158:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:167:0x02df  */
    /* JADX WARN: Code duplicated, block: B:169:0x0306  */
    /* JADX WARN: Code duplicated, block: B:171:0x030e  */
    /* JADX WARN: Code duplicated, block: B:173:0x0319  */
    /* JADX WARN: Code duplicated, block: B:175:0x0334  */
    /* JADX WARN: Code duplicated, block: B:177:0x034f  */
    /* JADX WARN: Code duplicated, block: B:59:0x012d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0131  */
    /* JADX WARN: Code duplicated, block: B:67:0x0149  */
    /* JADX WARN: Code duplicated, block: B:76:0x0169  */
    /* JADX WARN: Code duplicated, block: B:82:0x017d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0183  */
    /* JADX WARN: Code duplicated, block: B:92:0x019f  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01af  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b5  */
    public static Z6.b e(d dVar) throws LoadFileException {
        InputStream bufferedInputStream;
        M6.b bVar;
        int i3;
        ArrayList arrayList;
        M6.a aVar;
        String str;
        long j;
        InputStream inputStream;
        InputStream inputStreamOpen;
        c cVarA;
        S6.b bVar2;
        FileInputStream fileInputStream;
        B5.b bVar3;
        InputStream bufferedInputStream2;
        S6.b bVar4;
        String strSubstring;
        String str2 = dVar.f4534h;
        Context context = dVar.f4528a;
        int i10 = dVar.f4533g;
        if (TextUtils.isEmpty(str2)) {
            throw new LoadFileException("invalid path: ", 4098);
        }
        String str3 = dVar.f4535i;
        if (TextUtils.isEmpty(str3)) {
            str3 = "BIN";
        }
        String strQ = p058e3.a.q(str2);
        if (strQ == null || !strQ.equalsIgnoreCase(str3)) {
            F6.b.k("invalid suffix(" + strQ + "), conflict with (" + str3 + ")");
            throw new LoadFileException("invalid suffix", 4099);
        }
        Z6.b bVar5 = new Z6.b();
        bVar5.f6654d = 1;
        bVar5.f6658h = 4096;
        bVar5.f6659i = true;
        bVar5.j = 0;
        bVar5.k = 15;
        bVar5.f6660l = new ArrayList();
        bVar5.f6661m = new ArrayList();
        bVar5.f6662n = new ArrayList();
        new ArrayList();
        bVar5.f6663o = new ArrayList();
        bVar5.f6664p = new ArrayList();
        bVar5.k = dVar.f4545u;
        if (i10 != 1) {
            File file = new File(str2);
            if (!file.exists()) {
                throw new LoadFileException("image file not exist", 4100);
            }
            bVar5.f6652a = file.getPath();
            bVar5.f6653b = file.getName();
            bVar5.c = file.length();
        } else {
            if (context == null) {
                throw new LoadFileException("invalid context", 4097);
            }
            bVar5.f6652a = str2;
            int iLastIndexOf = str2.lastIndexOf("/");
            if (iLastIndexOf != -1) {
                if (iLastIndexOf != 0) {
                    str2.substring(0, iLastIndexOf + 1);
                }
                strSubstring = str2.substring(iLastIndexOf + 1);
            } else {
                strSubstring = str2;
            }
            bVar5.f6653b = strSubstring;
        }
        boolean z10 = M6.b.f3408f;
        boolean z11 = dVar.w;
        int i11 = dVar.f4531e;
        c cVarA2 = null;
        if (i10 == 1) {
            if (context == null) {
                F6.b.d("please set the context first.");
            } else {
                try {
                    bufferedInputStream = context.getAssets().open(str2);
                } catch (IOException e10) {
                    F6.b.k(e10.toString());
                }
            }
            bVar = null;
            if (bVar == null) {
                boolean z12 = c.j;
                if (i10 == 1) {
                    bVar3 = new B5.b(context, 1, str2);
                    try {
                        bufferedInputStream2 = context.getAssets().open(str2);
                    } catch (IOException e11) {
                        F6.b.k(e11.toString());
                        bufferedInputStream2 = null;
                    }
                } else {
                    bVar3 = new B5.b((Context) null, 0, str2);
                    try {
                        bufferedInputStream2 = new BufferedInputStream(new FileInputStream(str2));
                    } catch (IOException e12) {
                        if (c.j) {
                            F6.b.i(e12.toString());
                        }
                        bufferedInputStream2 = null;
                    }
                }
                if (bufferedInputStream2 != null) {
                    cVarA2 = c.a(0L, bVar3, bufferedInputStream2);
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e13) {
                        F6.b.k(e13.toString());
                    }
                }
                if (cVarA2 != null) {
                    bVar4 = cVarA2.c;
                    if (bVar4.f4677d) {
                        F6.b.k("pack for MP can not be OTA");
                        throw new LoadFileException("not support pack file.", 4116);
                    }
                    if (!bVar4.c && !z11) {
                        F6.b.k("not support compress pack file.");
                        throw new LoadFileException("not support compress pack file.", 4120);
                    }
                    if ((i11 & 8) == 8) {
                        if (!cVarA2.J()) {
                            F6.b.k("not support common pack file.");
                            throw new LoadFileException("not support common bank pack file.", 4107);
                        }
                    } else {
                        if (!cVarA2.J()) {
                            F6.b.k("not support merge bank pack file.");
                            throw new LoadFileException("not support merge bank pack file.", LoadFileException.ERROR_MERGE_BANK_PACK_NOT_SUPPORTED);
                        }
                        if ((i11 & 2) != 2) {
                            F6.b.k("not support common pack file.");
                            throw new LoadFileException("not support common bank pack file.", 4107);
                        }
                    }
                    F6.b.j(cVarA2.toString(), z10);
                } else if ((i11 & 1) != 1) {
                    F6.b.k("not support single file.");
                    throw new LoadFileException("not support single file.", 4108);
                }
            } else {
                if ((i11 & 4) == 4) {
                    F6.b.k("not support combine pack file.");
                    throw new LoadFileException("not support combine pack file.", 4103);
                }
                i3 = dVar.f4532f;
                F6.b.j(bVar.toString(), z10);
                arrayList = bVar.f3411d;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = bVar.f3411d;
                    int size = arrayList2.size();
                    int i12 = 0;
                    do {
                        if (i12 >= size) {
                            aVar = null;
                            break;
                        }
                        Object obj = arrayList2.get(i12);
                        i12++;
                        aVar = (M6.a) obj;
                    } while (aVar.f3407d != i3);
                } else {
                    aVar = null;
                    break;
                }
                if (aVar != null) {
                    F6.b.k(String.format("not find combine binType(0x%02X)", Integer.valueOf(i3)));
                    throw new LoadFileException("no combine bud item exist.", 4105);
                }
                str = aVar.f3405a;
                j = aVar.f3406b;
                F6.b.j(aVar.toString(), z10);
                if (i10 == 0) {
                    B5.b bVar6 = new B5.b((Context) null, 0, str2);
                    try {
                        fileInputStream = new FileInputStream(str);
                        try {
                            fileInputStream.skip(j);
                        } catch (FileNotFoundException unused) {
                            Locale locale = Locale.US;
                            F6.b.k("FileNotFoundException:" + str + ", " + j);
                        } catch (IOException e14) {
                            e = e14;
                            F6.b.k(e.toString());
                        }
                    } catch (FileNotFoundException unused2) {
                        fileInputStream = null;
                    } catch (IOException e15) {
                        e = e15;
                        fileInputStream = null;
                    }
                    cVarA = c.a(j, bVar6, fileInputStream);
                } else {
                    B5.b bVar7 = new B5.b(context, 1, str2);
                    try {
                        inputStreamOpen = context.getAssets().open(str);
                        try {
                            inputStreamOpen.skip(j);
                        } catch (FileNotFoundException unused3) {
                            Locale locale2 = Locale.US;
                            F6.b.k("FileNotFoundException:" + str + ", " + j);
                        } catch (IOException e16) {
                            e = e16;
                            inputStream = inputStreamOpen;
                            F6.b.k(e.toString());
                            inputStreamOpen = inputStream;
                        }
                    } catch (FileNotFoundException unused4) {
                        inputStreamOpen = null;
                    } catch (IOException e17) {
                        e = e17;
                        inputStream = null;
                    }
                    cVarA = c.a(j, bVar7, inputStreamOpen);
                }
                cVarA2 = cVarA;
                if (cVarA2 != null) {
                    F6.b.k(String.format("combine binType(0x%02X) must be a pack file", Integer.valueOf(i3)));
                    throw new LoadFileException("sub combined file must be a pack file.", 4106);
                }
                bVar2 = cVarA2.c;
                if (bVar2.f4677d) {
                    F6.b.k("pack for MP can not be OTA");
                    throw new LoadFileException("not support pack file.", 4116);
                }
                if (!bVar2.c && !z11) {
                    F6.b.k("not support compress pack file.");
                    throw new LoadFileException("not support compress pack file.", 4120);
                }
                F6.b.j(cVarA2.toString(), z10);
            }
            bVar5.f6665q = cVarA2;
            if (cVarA2 != null) {
                bVar5.f6654d = 1;
                bVar5.f6656f = dVar.f4529b;
                return bVar5;
            }
            F6.b.j(cVarA2.toString(), f5743a);
            bVar5.f6654d = 2;
            c cVar = bVar5.f6665q;
            bVar5.f6656f = cVar.c.f4679f;
            bVar5.f6655e = true;
            bVar5.f6660l = cVar.d(0, dVar);
            bVar5.f6662n = bVar5.f6665q.d(1, dVar);
            return bVar5;
        }
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(str2));
        } catch (FileNotFoundException e18) {
            F6.b.k(e18.toString());
            bufferedInputStream = null;
        }
        if (bufferedInputStream == null) {
            bVar = null;
        } else {
            try {
                bVar = new M6.b(bufferedInputStream);
                if (bVar.available() < 12) {
                    throw new IOException("The input file size is less to 12, please check!");
                }
                bVar.f3412e = str2;
                if (!bVar.a()) {
                    bVar.close();
                    bVar = null;
                }
                try {
                    bufferedInputStream.close();
                } catch (IOException e19) {
                    F6.b.k(e19.toString());
                }
            } catch (IOException e20) {
                F6.b.i(e20.toString());
                bVar = null;
            }
        }
        if (bVar == null) {
            boolean z13 = c.j;
            if (i10 == 1) {
                bVar3 = new B5.b(context, 1, str2);
                bufferedInputStream2 = context.getAssets().open(str2);
            } else {
                bVar3 = new B5.b((Context) null, 0, str2);
                bufferedInputStream2 = new BufferedInputStream(new FileInputStream(str2));
            }
            if (bufferedInputStream2 != null) {
                cVarA2 = c.a(0L, bVar3, bufferedInputStream2);
                bufferedInputStream2.close();
            }
            if (cVarA2 != null) {
                bVar4 = cVarA2.c;
                if (bVar4.f4677d) {
                    F6.b.k("pack for MP can not be OTA");
                    throw new LoadFileException("not support pack file.", 4116);
                }
                if (!bVar4.c) {
                }
                if ((i11 & 8) == 8) {
                    if (!cVarA2.J()) {
                        F6.b.k("not support common pack file.");
                        throw new LoadFileException("not support common bank pack file.", 4107);
                    }
                } else {
                    if (!cVarA2.J()) {
                        F6.b.k("not support merge bank pack file.");
                        throw new LoadFileException("not support merge bank pack file.", LoadFileException.ERROR_MERGE_BANK_PACK_NOT_SUPPORTED);
                    }
                    if ((i11 & 2) != 2) {
                        F6.b.k("not support common pack file.");
                        throw new LoadFileException("not support common bank pack file.", 4107);
                    }
                }
                F6.b.j(cVarA2.toString(), z10);
            } else if ((i11 & 1) != 1) {
                F6.b.k("not support single file.");
                throw new LoadFileException("not support single file.", 4108);
            }
        } else {
            if ((i11 & 4) == 4) {
                F6.b.k("not support combine pack file.");
                throw new LoadFileException("not support combine pack file.", 4103);
            }
            i3 = dVar.f4532f;
            F6.b.j(bVar.toString(), z10);
            arrayList = bVar.f3411d;
            if (arrayList != null) {
                aVar = null;
                break;
            }
            aVar = null;
            break;
            if (aVar != null) {
                F6.b.k(String.format("not find combine binType(0x%02X)", Integer.valueOf(i3)));
                throw new LoadFileException("no combine bud item exist.", 4105);
            }
            str = aVar.f3405a;
            j = aVar.f3406b;
            F6.b.j(aVar.toString(), z10);
            if (i10 == 0) {
                B5.b bVar8 = new B5.b((Context) null, 0, str2);
                fileInputStream = new FileInputStream(str);
                fileInputStream.skip(j);
                cVarA = c.a(j, bVar8, fileInputStream);
            } else {
                B5.b bVar9 = new B5.b(context, 1, str2);
                inputStreamOpen = context.getAssets().open(str);
                inputStreamOpen.skip(j);
                cVarA = c.a(j, bVar9, inputStreamOpen);
            }
            cVarA2 = cVarA;
            if (cVarA2 != null) {
                F6.b.k(String.format("combine binType(0x%02X) must be a pack file", Integer.valueOf(i3)));
                throw new LoadFileException("sub combined file must be a pack file.", 4106);
            }
            bVar2 = cVarA2.c;
            if (bVar2.f4677d) {
                F6.b.k("pack for MP can not be OTA");
                throw new LoadFileException("not support pack file.", 4116);
            }
            if (!bVar2.c) {
            }
            F6.b.j(cVarA2.toString(), z10);
        }
        bVar5.f6665q = cVarA2;
        if (cVarA2 != null) {
            bVar5.f6654d = 1;
            bVar5.f6656f = dVar.f4529b;
            return bVar5;
        }
        F6.b.j(cVarA2.toString(), f5743a);
        bVar5.f6654d = 2;
        c cVar2 = bVar5.f6665q;
        bVar5.f6656f = cVar2.c.f4679f;
        bVar5.f6655e = true;
        bVar5.f6660l = cVar2.d(0, dVar);
        bVar5.f6662n = bVar5.f6665q.d(1, dVar);
        return bVar5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:60:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0180  */
    /* JADX WARN: Code duplicated, block: B:63:0x0184  */
    /* JADX WARN: Code duplicated, block: B:65:0x018c  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f4  */
    public static int f(P6.a aVar, int i3, k kVar) {
        if (kVar != null) {
            long j = aVar.f4090l;
            int i10 = aVar.f4089i;
            if (kVar.f6777g == 0) {
                int i11 = kVar.f6776f;
                if (i11 != 12) {
                    switch (i11) {
                        case 3:
                            if (i3 != 0) {
                                if (i3 == 1 || i3 == 2) {
                                    if (j < kVar.j()) {
                                        F6.b.k(String.format(Locale.US, "app : file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.j())));
                                        return -1;
                                    }
                                    if (j == kVar.j()) {
                                        F6.b.k(String.format(Locale.US, "app : file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.j())));
                                        return 0;
                                    }
                                } else if (i3 == 4) {
                                    long j2 = kVar.f6749H;
                                    if (j < j2) {
                                        F6.b.k(String.format(Locale.US, "patch extension : file(%08X)<device(%08X)", Long.valueOf(j), Integer.valueOf(kVar.f6749H)));
                                        return -1;
                                    }
                                    if (j == j2) {
                                        F6.b.k(String.format(Locale.US, "patch extension : file(%08X)<device(%08X)", Long.valueOf(j), Integer.valueOf(kVar.f6749H)));
                                        return 0;
                                    }
                                }
                            } else {
                                if (j < kVar.l()) {
                                    F6.b.k(String.format(Locale.US, "patch : file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.l())));
                                    return -1;
                                }
                                if (j == kVar.l()) {
                                    F6.b.k(String.format(Locale.US, "patch : file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.l())));
                                    return 0;
                                }
                            }
                            break;
                        case 4:
                        case 6:
                        case 7:
                        case 8:
                            if (i3 != 4) {
                                if (i3 == 5) {
                                    if (j < kVar.j()) {
                                        F6.b.k(String.format(Locale.US, "app: file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.j())));
                                        return -1;
                                    }
                                    if (j == kVar.j()) {
                                        F6.b.k(String.format(Locale.US, "app: file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.j())));
                                        return 0;
                                    }
                                }
                            } else {
                                if (j < kVar.l()) {
                                    F6.b.k(String.format(Locale.US, "patch : file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.l())));
                                    return -1;
                                }
                                if (j == kVar.l()) {
                                    F6.b.k(String.format(Locale.US, "patch : file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.l())));
                                    return 0;
                                }
                            }
                        case 5:
                        case 9:
                            if (i3 != 4) {
                                if (i3 == 5) {
                                    if (j <= kVar.j()) {
                                        F6.b.k(String.format(Locale.US, "app : file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.j())));
                                        return -1;
                                    }
                                    if (j <= kVar.j()) {
                                        F6.b.k(String.format(Locale.US, "app : file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.j())));
                                        return 0;
                                    }
                                }
                            } else {
                                if (j <= kVar.l()) {
                                    F6.b.k(String.format(Locale.US, "patch: file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.l())));
                                    return -1;
                                }
                                if (j <= kVar.l()) {
                                    F6.b.k(String.format(Locale.US, "patch: file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.l())));
                                    return 0;
                                }
                            }
                    }
                } else if (i3 != 4) {
                    if (i3 == 5) {
                        if (j <= kVar.j()) {
                            F6.b.k(String.format(Locale.US, "app : file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.j())));
                            return -1;
                        }
                        if (j <= kVar.j()) {
                            F6.b.k(String.format(Locale.US, "app : file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.j())));
                            return 0;
                        }
                    }
                } else {
                    if (j <= kVar.l()) {
                        F6.b.k(String.format(Locale.US, "patch: file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.l())));
                        return -1;
                    }
                    if (j <= kVar.l()) {
                        F6.b.k(String.format(Locale.US, "patch: file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.l())));
                        return 0;
                    }
                }
            } else {
                int i12 = kVar.f6776f;
                boolean z10 = f5744b;
                if (i12 <= 3) {
                    F6.b.e(String.format("not support version check for bee1 when otaVersion=%d", Integer.valueOf(i10)), z10);
                    return 1;
                }
                R6.a aVarB = R6.a.b(i12, i3);
                if (aVarB == null) {
                    F6.b.e(String.format("not find BinIndicator with bitNumber=%d", Integer.valueOf(i3)), z10);
                    return 1;
                }
                if (!aVarB.f4498e) {
                    F6.b.e(String.format("not support version check  with bitNumber=%d", Integer.valueOf(i3)), z10);
                    return 1;
                }
                j jVarH = kVar.h(aVarB.f4495a);
                if (jVarH == null) {
                    F6.b.e(String.format("not find soc image version info with bitNumber=%d", Integer.valueOf(i3)), z10);
                    return 1;
                }
                if (z10) {
                    F6.b.i(aVarB.toString());
                }
                int i13 = jVarH.f6738a;
                if (i13 == i3 || i13 + 16 == i3) {
                    if (l.k(j, jVarH.f6740d, i10, kVar.f6777g, aVarB.f4499f) <= 0) {
                        F6.b.k(String.format(Locale.US, "image: bitNumber=%d, file(%08X)<device(%08X)", Integer.valueOf(i3), Long.valueOf(j), Long.valueOf(jVarH.f6740d)));
                        return -1;
                    }
                    F6.b.j("version validate ok: " + j, z10);
                    return 1;
                }
            }
        }
        return 1;
    }

    public static int g(P6.a aVar, k kVar) {
        if (kVar != null) {
            int i3 = aVar.f4093o;
            int i10 = kVar.f6776f;
            if (i10 <= 3) {
                F6.b.d("not support version check for bee1 when otaVersion=1");
                return 1;
            }
            R6.a aVarA = R6.a.a(i10, i3, 0);
            if (aVarA != null) {
                int i11 = aVarA.f4495a;
                F6.b.d(aVarA.toString());
                j jVarH = kVar.h(i11);
                if (jVarH != null) {
                    long j = aVar.f4090l;
                    int i12 = aVarA.f4499f;
                    if (l.k(j, jVarH.f6740d, i12, kVar.f6777g, i12) <= 0) {
                        F6.b.k(String.format(Locale.US, "image: bitNumber=%d, file(%08X)<device(%08X)", Integer.valueOf(i11), Long.valueOf(aVar.f4090l), Long.valueOf(jVarH.f6740d)));
                        return -1;
                    }
                    F6.b.i("version validate ok: " + aVar.f4090l);
                    return 1;
                }
            }
        }
        return 1;
    }

    public static P6.a h(Context context, int i3, String str, long j, long j2, int i10, boolean z10) {
        AssetManager assets = context.getAssets();
        if (assets == null) {
            F6.b.k("assetManager is null");
            return null;
        }
        InputStream inputStreamOpen = assets.open(str);
        if (inputStreamOpen == null) {
            F6.b.k("open asset file(" + str + ") failed");
            return null;
        }
        Locale locale = Locale.US;
        F6.b.j("fileName=" + str + ", icType=" + i3, f5744b);
        return d(i3, inputStreamOpen, j, j2, i10, z10);
    }

    public static P6.a i(int i3, d dVar) {
        int i10 = dVar.f4546v;
        try {
            if (dVar.f4533g == 1) {
                return h(dVar.f4528a, i3, dVar.f4534h, 0L, 0L, d.a(i3, i10), false);
            }
            String str = dVar.f4534h;
            return d(i3, new FileInputStream(str), 0L, 0L, d.a(i3, i10), false);
        } catch (Exception e10) {
            F6.b.k(e10.toString());
            return null;
        }
    }

    public static P6.a j(int i3, d dVar) {
        byte[] bArr;
        P6.a aVarI = i(i3, dVar);
        if (aVarI == null) {
            bArr = new byte[0];
        } else {
            aVarI.B();
            byte[] bArr2 = aVarI.f4099u;
            try {
                aVarI.close();
            } catch (Exception e10) {
                F6.b.k(e10.toString());
            }
            bArr = bArr2;
        }
        P6.a aVarI2 = i(i3, dVar);
        if (aVarI2 != null) {
            aVarI2.f4099u = bArr;
        }
        return aVarI2;
    }
}
