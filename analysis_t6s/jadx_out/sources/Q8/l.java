package Q8;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import androidx.compose.foundation.text.o;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.jieli.jl_rcsp.constant.WatchError;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f4314a = {0, 49345, 49537, 320, 49921, 960, 640, 49729, 50689, 1728, 1920, 51009, 1280, 50625, 50305, 1088, 52225, 3264, 3456, 52545, 3840, 53185, 52865, 3648, 2560, 51905, 52097, 2880, 51457, 2496, 2176, 51265, 55297, 6336, 6528, 55617, 6912, 56257, 55937, 6720, 7680, 57025, 57217, 8000, 56577, 7616, 7296, 56385, 5120, 54465, 54657, 5440, 55041, 6080, 5760, 54849, 53761, 4800, 4992, 54081, 4352, 53697, 53377, 4160, 61441, 12480, 12672, 61761, 13056, 62401, 62081, 12864, 13824, 63169, 63361, 14144, 62721, 13760, 13440, 62529, 15360, 64705, 64897, 15680, 65281, 16320, 16000, 65089, 64001, 15040, 15232, 64321, 14592, 63937, 63617, 14400, 10240, 59585, 59777, 10560, 60161, ErrorCode.MSP_ERROR_AUTH_NO_LICENSE, 10880, 59969, 60929, 11968, 12160, 61249, 11520, 60865, 60545, 11328, 58369, 9408, 9600, 58689, 9984, 59329, 59009, 9792, 8704, 58049, 58241, 9024, 57601, 8640, 8320, 57409, 40961, 24768, 24960, 41281, 25344, 41921, 41601, 25152, 26112, 42689, 42881, 26432, 42241, 26048, 25728, 42049, 27648, 44225, 44417, 27968, 44801, 28608, 28288, 44609, 43521, 27328, 27520, 43841, 26880, 43457, 43137, 26688, 30720, 47297, 47489, 31040, 47873, 31680, 31360, 47681, 48641, 32448, 32640, 48961, 32000, 48577, 48257, 31808, 46081, 29888, 30080, 46401, 30464, 47041, 46721, 30272, 29184, 45761, 45953, 29504, 45313, 29120, 28800, 45121, WatchError.ERR_NETWORK_OTA_UNKNOWN, 37057, 37249, 20800, 37633, 21440, 21120, 37441, 38401, 22208, 22400, 38721, 21760, 38337, 38017, 21568, 39937, 23744, 23936, 40257, 24320, 40897, 40577, 24128, 23040, 39617, 39809, 23360, 39169, 22976, 22656, 38977, 34817, 18624, 18816, 35137, 19200, 35777, 35457, 19008, 19968, 36545, 36737, 20288, 36097, 19904, 19584, 35905, 17408, 33985, 34177, 17728, 34561, 18368, 18048, 34369, 33281, 17088, 17280, 33601, 16640, 33217, 32897, 16448};

    public static boolean a(File file, String str, ZipOutputStream zipOutputStream) throws IOException {
        if (file != null) {
            StringBuilder sbW = o.w(str);
            sbW.append(str.isEmpty() ? "" : File.separator);
            sbW.append(file.getName());
            String string = sbW.toString();
            if (file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    for (File file2 : fileArrListFiles) {
                        if (a(file2, string, zipOutputStream)) {
                        }
                    }
                    return true;
                }
                ZipEntry zipEntry = new ZipEntry(string + '/');
                zipEntry.setComment(null);
                zipOutputStream.putNextEntry(zipEntry);
                zipOutputStream.closeEntry();
                return true;
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                ZipEntry zipEntry2 = new ZipEntry(string);
                zipEntry2.setComment(null);
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[8192];
                while (true) {
                    int i3 = bufferedInputStream.read(bArr, 0, 8192);
                    if (i3 == -1) {
                        zipOutputStream.closeEntry();
                        bufferedInputStream.close();
                        return true;
                    }
                    zipOutputStream.write(bArr, 0, i3);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(java.io.File r2, java.util.ArrayList r3, java.util.zip.ZipFile r4, java.util.zip.ZipEntry r5, java.lang.String r6) throws java.io.IOException {
        /*
            java.io.File r0 = new java.io.File
            r0.<init>(r2, r6)
            r3.add(r0)
            boolean r2 = r5.isDirectory()
            r3 = 1
            r6 = 0
            if (r2 == 0) goto L25
            boolean r2 = r0.exists()
            if (r2 == 0) goto L1d
            boolean r2 = r0.isDirectory()
            if (r2 == 0) goto L24
            goto L23
        L1d:
            boolean r2 = r0.mkdirs()
            if (r2 == 0) goto L24
        L23:
            return r3
        L24:
            return r6
        L25:
            boolean r2 = r0.exists()
            if (r2 == 0) goto L30
            boolean r2 = r0.isFile()
            goto L53
        L30:
            java.io.File r2 = r0.getParentFile()
            if (r2 == 0) goto L52
            boolean r1 = r2.exists()
            if (r1 == 0) goto L43
            boolean r2 = r2.isDirectory()
            if (r2 == 0) goto L52
            goto L49
        L43:
            boolean r2 = r2.mkdirs()
            if (r2 == 0) goto L52
        L49:
            boolean r2 = r0.createNewFile()     // Catch: java.io.IOException -> L4e
            goto L53
        L4e:
            r2 = move-exception
            r2.printStackTrace()
        L52:
            r2 = r6
        L53:
            if (r2 != 0) goto L56
            return r6
        L56:
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream
            java.io.InputStream r4 = r4.getInputStream(r5)
            r2.<init>(r4)
            java.io.BufferedOutputStream r4 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L81
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L81
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L81
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L81
            r5 = 8192(0x2000, float:1.14794E-41)
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L78
        L6d:
            int r0 = r2.read(r5)     // Catch: java.lang.Throwable -> L78
            r1 = -1
            if (r0 == r1) goto L7a
            r4.write(r5, r6, r0)     // Catch: java.lang.Throwable -> L78
            goto L6d
        L78:
            r3 = move-exception
            goto L83
        L7a:
            r4.close()     // Catch: java.lang.Throwable -> L81
            r2.close()
            return r3
        L81:
            r3 = move-exception
            goto L8e
        L83:
            throw r3     // Catch: java.lang.Throwable -> L84
        L84:
            r5 = move-exception
            r4.close()     // Catch: java.lang.Throwable -> L89
            goto L8d
        L89:
            r4 = move-exception
            r3.addSuppressed(r4)     // Catch: java.lang.Throwable -> L81
        L8d:
            throw r5     // Catch: java.lang.Throwable -> L81
        L8e:
            throw r3     // Catch: java.lang.Throwable -> L8f
        L8f:
            r4 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> L94
            goto L98
        L94:
            r2 = move-exception
            r3.addSuppressed(r2)
        L98:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Q8.l.b(java.io.File, java.util.ArrayList, java.util.zip.ZipFile, java.util.zip.ZipEntry, java.lang.String):boolean");
    }

    public static String c(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                hexString = "0".concat(hexString);
            }
            sb2.append(hexString);
            sb2.append(" ");
        }
        return sb2.toString().toUpperCase().trim();
    }

    public static int d(byte[] bArr, int i3, int i10, boolean z10) {
        if (i10 < 0 || i10 > 4) {
            throw new IllegalArgumentException();
        }
        int i11 = 1;
        if (!z10) {
            int i12 = bArr[i3] & 255;
            while (i11 < i10) {
                i12 |= (bArr[i3 + i11] & 255) << (i11 * 8);
                i11++;
            }
            return i12;
        }
        int i13 = (i3 + i10) - 1;
        int i14 = bArr[i13] & 255;
        while (i11 < i10) {
            i14 |= (bArr[i13 - i11] & 255) << (i11 * 8);
            i11++;
        }
        return i14;
    }

    public static boolean e(int i3, BluetoothDevice bluetoothDevice) {
        try {
            return ((Boolean) BluetoothDevice.class.getMethod("createBond", Integer.TYPE).invoke(bluetoothDevice, Integer.valueOf(i3))).booleanValue();
        } catch (Exception e10) {
            Ne.d.f3853a.n(e10, "createBond %s error", bluetoothDevice.getAddress());
            return bluetoothDevice.createBond();
        }
    }

    public static byte[] f(int i3, boolean z10) {
        byte[] bArr = new byte[4];
        if (z10) {
            bArr[3] = (byte) (i3 & 255);
            bArr[2] = (byte) ((i3 >> 8) & 255);
            bArr[1] = (byte) ((i3 >> 16) & 255);
            bArr[0] = (byte) ((i3 >> 24) & 255);
            return bArr;
        }
        bArr[0] = (byte) (i3 & 255);
        bArr[1] = (byte) ((i3 >> 8) & 255);
        bArr[2] = (byte) ((i3 >> 16) & 255);
        bArr[3] = (byte) ((i3 >> 24) & 255);
        return bArr;
    }

    public static String g(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                hexString = "0".concat(hexString);
            }
            sb2.append(hexString);
        }
        return sb2.toString().toUpperCase(Locale.US);
    }

    public static boolean h(int i3, int i10, byte[] bArr) {
        return ((bArr[i3 - (i10 / 8)] & 255) & (1 << (i10 % 8))) > 0;
    }

    public static void i(BluetoothDevice bluetoothDevice) {
        try {
            ((Boolean) BluetoothDevice.class.getMethod("removeBond", null).invoke(bluetoothDevice, null)).getClass();
        } catch (Exception e10) {
            Ne.d.f3853a.n(e10, "removeBond %s error", bluetoothDevice.getAddress());
        }
    }

    public static void j(byte[] bArr, int i3, int i10, boolean z10) {
        int i11 = i3 - (i10 / 8);
        int i12 = bArr[i11] & 255;
        int i13 = 1 << (i10 % 8);
        if (z10) {
            bArr[i11] = (byte) (i13 | ((~i13) & i12));
        } else {
            bArr[i11] = (byte) ((~i13) & i12);
        }
    }

    public static ArrayList k(File file, File file2) throws IOException {
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(file);
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                String strReplace = zipEntryNextElement.getName().replace("\\", "/");
                if (strReplace.contains("../")) {
                    Log.e("ZipUtils", "entryName: " + strReplace + " is dangerous!");
                } else if (!b(file2, arrayList, zipFile, zipEntryNextElement, strReplace)) {
                    zipFile.close();
                    return arrayList;
                }
            }
            zipFile.close();
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    zipFile.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public static void l(ArrayList arrayList, File file) throws IOException {
        ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file));
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!a((File) it.next(), "", zipOutputStream)) {
                    zipOutputStream.close();
                    return;
                }
            }
            zipOutputStream.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    zipOutputStream.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }
}
