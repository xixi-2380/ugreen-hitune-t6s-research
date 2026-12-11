package com.jieli.jl_fatfs.tool;

import com.jieli.jl_fatfs.model.PackFileInfo;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PackResFormat {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f22942b = "PackResFormat";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile long f22943a;

    static {
        try {
            System.loadLibrary("jl_pack_format");
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public PackResFormat() {
        this.f22943a = 0L;
        this.f22943a = libInit();
        if (this.f22943a == 0) {
            throw new RuntimeException("init lib failed.");
        }
    }

    public void destroy() {
        libDestroy(this.f22943a);
        this.f22943a = 0L;
    }

    public native byte[] getFileData(long j, String str);

    public byte[] getFileData(String str) {
        return getFileData(this.f22943a, str);
    }

    public native void libDestroy(long j);

    public native long libInit();

    public native ArrayList<PackFileInfo> uncompressData(long j, byte[] bArr);

    public ArrayList<PackFileInfo> uncompressPackDataFile(byte[] bArr) {
        return uncompressData(this.f22943a, bArr);
    }

    public byte[] getFileData(byte[] bArr, String str) {
        ArrayList<PackFileInfo> arrayListUncompressPackDataFile = uncompressPackDataFile(bArr);
        if (arrayListUncompressPackDataFile == null || arrayListUncompressPackDataFile.isEmpty()) {
            JL_Log.e(f22942b, "getFileData", "Did not extract the file.");
            return null;
        }
        JL_Log.i(f22942b, "getFileData", RcspUtil.formatString("========= Unzip file :[%d], target : %s =========", Integer.valueOf(arrayListUncompressPackDataFile.size()), str));
        Iterator<PackFileInfo> it = arrayListUncompressPackDataFile.iterator();
        while (it.hasNext()) {
            JL_Log.d(f22942b, "getFileData", it.next().toString());
        }
        JL_Log.i(f22942b, "getFileData", "================= Unzip file End ===============");
        return getFileData(str);
    }
}
