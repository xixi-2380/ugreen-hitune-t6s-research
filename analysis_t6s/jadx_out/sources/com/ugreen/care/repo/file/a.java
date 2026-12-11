package com.ugreen.care.repo.file;

import F7.c;
import com.reactnativecommunity.clipboard.ClipboardModule;
import com.ugreen.care.domain.model.file.FileUploadHeader;
import com.ugreen.care.domain.model.file.FileUploadPreInfo;
import com.ugreen.care.domain.model.file.MultipartUploadSignUrlBatchRequest;
import com.ugreen.data.CloudUploadResult;
import com.ugreen.net.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.collections.p;
import kotlin.collections.u;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.io.j;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static String b(File file) {
        String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(file.getName());
        if (strGuessContentTypeFromName != null) {
            return strGuessContentTypeFromName;
        }
        String lowerCase = j.H0(file).toLowerCase(Locale.ROOT);
        h.f(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case 1827:
                return !lowerCase.equals("7z") ? "application/octet-stream" : "application/x-7z-compressed";
            case 3315:
                return !lowerCase.equals("gz") ? "application/octet-stream" : "application/gzip";
            case 102340:
                return !lowerCase.equals("gif") ? "application/octet-stream" : "image/gif";
            case 105441:
                return !lowerCase.equals("jpg") ? "application/octet-stream" : "image/jpeg";
            case 111145:
                return !lowerCase.equals("png") ? "application/octet-stream" : "image/png";
            case 120609:
                return !lowerCase.equals("zip") ? "application/octet-stream" : "application/zip";
            case 3000872:
                return !lowerCase.equals("apng") ? "application/octet-stream" : "image/apng";
            case 3268712:
                return !lowerCase.equals("jpeg") ? "application/octet-stream" : "image/jpeg";
            case 3645340:
                return !lowerCase.equals("webp") ? "application/octet-stream" : ClipboardModule.MIMETYPE_WEBP;
            default:
                return "application/octet-stream";
        }
    }

    public static String c(File file) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i3 = fileInputStream.read(bArr);
                if (i3 <= 0) {
                    fileInputStream.close();
                    byte[] bArrDigest = messageDigest.digest();
                    h.f(bArrDigest, "digest(...)");
                    return p.D0(bArrDigest, "", new c(25));
                }
                messageDigest.update(bArr, 0, i3);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static LinkedHashMap d(List list) {
        ArrayList<FileUploadHeader> arrayList = new ArrayList();
        for (Object obj : list) {
            if (!q.N0(((FileUploadHeader) obj).getFieldName())) {
                arrayList.add(obj);
            }
        }
        int iM = E.M(u.h0(arrayList));
        if (iM < 16) {
            iM = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM);
        for (FileUploadHeader fileUploadHeader : arrayList) {
            Pair pair = new Pair(fileUploadHeader.getFieldName(), fileUploadHeader.getFieldValue());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(FileUploadPreInfo fileUploadPreInfo, List list, ContinuationImpl continuationImpl) {
        FileUploadRepositoryImpl$getPartInfoList$1 fileUploadRepositoryImpl$getPartInfoList$1;
        Object objZ;
        if (continuationImpl instanceof FileUploadRepositoryImpl$getPartInfoList$1) {
            fileUploadRepositoryImpl$getPartInfoList$1 = (FileUploadRepositoryImpl$getPartInfoList$1) continuationImpl;
            int i3 = fileUploadRepositoryImpl$getPartInfoList$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fileUploadRepositoryImpl$getPartInfoList$1.label = i3 - Integer.MIN_VALUE;
            } else {
                fileUploadRepositoryImpl$getPartInfoList$1 = new FileUploadRepositoryImpl$getPartInfoList$1(this, continuationImpl);
            }
        } else {
            fileUploadRepositoryImpl$getPartInfoList$1 = new FileUploadRepositoryImpl$getPartInfoList$1(this, continuationImpl);
        }
        Object obj = fileUploadRepositoryImpl$getPartInfoList$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = fileUploadRepositoryImpl$getPartInfoList$1.label;
        if (i10 == 0) {
            f.b(obj);
            MultipartUploadSignUrlBatchRequest multipartUploadSignUrlBatchRequest = new MultipartUploadSignUrlBatchRequest(fileUploadPreInfo.getUploadId(), list);
            fileUploadRepositoryImpl$getPartInfoList$1.label = 1;
            objZ = b.f29384a.z(multipartUploadSignUrlBatchRequest, fileUploadRepositoryImpl$getPartInfoList$1);
            if (objZ == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            objZ = ((Result) obj).getValue();
        }
        f.b(objZ);
        return objZ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b3, code lost:
    
        if (r0 == r3) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(java.lang.String r15, com.ugreen.care.domain.model.file.FileUploadBiz r16, kotlin.coroutines.jvm.internal.ContinuationImpl r17) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.care.repo.file.a.e(java.lang.String, com.ugreen.care.domain.model.file.FileUploadBiz, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0148 A[Catch: all -> 0x021f, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x021f, blocks: (B:44:0x0140, B:47:0x0148, B:50:0x0161, B:52:0x016b, B:54:0x0178, B:58:0x0188, B:57:0x017f), top: B:102:0x0140 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0161 A[Catch: all -> 0x021f, TRY_ENTER, TryCatch #3 {all -> 0x021f, blocks: (B:44:0x0140, B:47:0x0148, B:50:0x0161, B:52:0x016b, B:54:0x0178, B:58:0x0188, B:57:0x017f), top: B:102:0x0140 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x016b A[Catch: all -> 0x021f, TryCatch #3 {all -> 0x021f, blocks: (B:44:0x0140, B:47:0x0148, B:50:0x0161, B:52:0x016b, B:54:0x0178, B:58:0x0188, B:57:0x017f), top: B:102:0x0140 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0178 A[Catch: all -> 0x021f, TryCatch #3 {all -> 0x021f, blocks: (B:44:0x0140, B:47:0x0148, B:50:0x0161, B:52:0x016b, B:54:0x0178, B:58:0x0188, B:57:0x017f), top: B:102:0x0140 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x017c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x017e  */
    /* JADX WARN: Code duplicated, block: B:57:0x017f A[Catch: all -> 0x021f, TryCatch #3 {all -> 0x021f, blocks: (B:44:0x0140, B:47:0x0148, B:50:0x0161, B:52:0x016b, B:54:0x0178, B:58:0x0188, B:57:0x017f), top: B:102:0x0140 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:66:0x01df A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:17:0x0077, B:64:0x01d7, B:66:0x01df, B:67:0x01f7, B:68:0x0219, B:42:0x0129), top: B:97:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0222  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x01c6 -> B:64:0x01d7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(java.io.File r22, com.ugreen.care.domain.model.file.FileUploadPreInfo r23, kotlin.coroutines.jvm.internal.ContinuationImpl r24) {
        /*
            Method dump skipped, instruction units count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.care.repo.file.a.f(java.io.File, com.ugreen.care.domain.model.file.FileUploadPreInfo, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object g(File file, FileUploadPreInfo fileUploadPreInfo, ContinuationImpl continuationImpl) throws IOException {
        FileUploadRepositoryImpl$uploadSingle$1 fileUploadRepositoryImpl$uploadSingle$1;
        if (continuationImpl instanceof FileUploadRepositoryImpl$uploadSingle$1) {
            fileUploadRepositoryImpl$uploadSingle$1 = (FileUploadRepositoryImpl$uploadSingle$1) continuationImpl;
            int i3 = fileUploadRepositoryImpl$uploadSingle$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fileUploadRepositoryImpl$uploadSingle$1.label = i3 - Integer.MIN_VALUE;
            } else {
                fileUploadRepositoryImpl$uploadSingle$1 = new FileUploadRepositoryImpl$uploadSingle$1(this, continuationImpl);
            }
        } else {
            fileUploadRepositoryImpl$uploadSingle$1 = new FileUploadRepositoryImpl$uploadSingle$1(this, continuationImpl);
        }
        FileUploadRepositoryImpl$uploadSingle$1 fileUploadRepositoryImpl$uploadSingle$2 = fileUploadRepositoryImpl$uploadSingle$1;
        Object objH0 = fileUploadRepositoryImpl$uploadSingle$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = fileUploadRepositoryImpl$uploadSingle$2.label;
        if (i10 == 0) {
            f.b(objH0);
            String uploadUrl = fileUploadPreInfo.getUploadUrl();
            if (q.N0(uploadUrl)) {
                throw new IOException("Upload url is empty.");
            }
            String strB = b(file);
            LinkedHashMap linkedHashMapD = d(fileUploadPreInfo.getHeaderList());
            fileUploadRepositoryImpl$uploadSingle$2.L$0 = fileUploadPreInfo;
            fileUploadRepositoryImpl$uploadSingle$2.label = 1;
            objH0 = b.f29384a.h0(file, uploadUrl, strB, linkedHashMapD, fileUploadRepositoryImpl$uploadSingle$2);
            if (objH0 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileUploadPreInfo = (FileUploadPreInfo) fileUploadRepositoryImpl$uploadSingle$2.L$0;
            f.b(objH0);
        }
        CloudUploadResult cloudUploadResult = (CloudUploadResult) objH0;
        if (!cloudUploadResult.isSuccessful()) {
            throw new IOException(B.b(cloudUploadResult.getCode(), "Upload file failed: "));
        }
        String fileKey = fileUploadPreInfo.getFileKey();
        if (q.N0(fileKey)) {
            throw new IllegalArgumentException("Uploaded objectKey is empty.");
        }
        return new c9.a(fileKey, fileUploadPreInfo.getFileAccessAddress(), cloudUploadResult.getETag());
    }
}
