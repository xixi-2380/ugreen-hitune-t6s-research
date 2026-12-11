package org.joda.time.tz;

import com.baidu.location.BDLocation;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36915a = "org/joda/time/tz/data".concat("/");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ClassLoader f36916b = j.class.getClassLoader();
    public final ConcurrentHashMap c;

    public j() throws IOException {
        InputStream inputStreamD = d("ZoneInfoMap");
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        DataInputStream dataInputStream = new DataInputStream(inputStreamD);
        try {
            e(dataInputStream, concurrentHashMap);
            try {
                dataInputStream.close();
            } catch (IOException unused) {
            }
            concurrentHashMap.put("UTC", new SoftReference(DateTimeZone.UTC));
            this.c = concurrentHashMap;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    public static void e(DataInputStream dataInputStream, ConcurrentHashMap concurrentHashMap) throws IOException {
        int unsignedShort = dataInputStream.readUnsignedShort();
        String[] strArr = new String[unsignedShort];
        for (int i3 = 0; i3 < unsignedShort; i3++) {
            strArr[i3] = dataInputStream.readUTF().intern();
        }
        int unsignedShort2 = dataInputStream.readUnsignedShort();
        for (int i10 = 0; i10 < unsignedShort2; i10++) {
            try {
                concurrentHashMap.put(strArr[dataInputStream.readUnsignedShort()], strArr[dataInputStream.readUnsignedShort()]);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new IOException("Corrupt zone info map");
            }
        }
    }

    @Override // org.joda.time.tz.g
    public final DateTimeZone a(String str) {
        Object obj = this.c.get(str);
        if (obj == null) {
            return null;
        }
        if (str.equals(obj)) {
            return c(str);
        }
        if (!(obj instanceof SoftReference)) {
            return a((String) obj);
        }
        DateTimeZone dateTimeZone = (DateTimeZone) ((SoftReference) obj).get();
        return dateTimeZone != null ? dateTimeZone : c(str);
    }

    @Override // org.joda.time.tz.g
    public final Set b() {
        return new TreeSet(this.c.keySet());
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0029: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:42), block:B:12:0x0029 */
    public final DateTimeZone c(String str) throws Throwable {
        InputStream inputStreamD;
        InputStream inputStream;
        ConcurrentHashMap concurrentHashMap = this.c;
        InputStream inputStream2 = null;
        try {
            try {
                inputStreamD = d(str);
                try {
                    DateTimeZone dateTimeZoneA = inputStreamD instanceof DataInput ? d.a((DataInput) inputStreamD, str) : d.a(new DataInputStream(inputStreamD), str);
                    concurrentHashMap.put(str, new SoftReference(dateTimeZoneA));
                    try {
                        inputStreamD.close();
                    } catch (IOException unused) {
                    }
                    return dateTimeZoneA;
                } catch (IOException e10) {
                    e = e10;
                    Thread threadCurrentThread = Thread.currentThread();
                    threadCurrentThread.getThreadGroup().uncaughtException(threadCurrentThread, e);
                    concurrentHashMap.remove(str);
                    if (inputStreamD != 0) {
                        try {
                            inputStreamD.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (IOException e11) {
            e = e11;
            inputStreamD = 0;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream2 != null) {
                inputStream2.close();
            }
            throw th;
        }
    }

    public final InputStream d(String str) throws IOException {
        String strConcat = this.f36915a.concat(str);
        ClassLoader classLoader = this.f36916b;
        InputStream resourceAsStream = classLoader != null ? classLoader.getResourceAsStream(strConcat) : ClassLoader.getSystemResourceAsStream(strConcat);
        if (resourceAsStream != null) {
            return resourceAsStream;
        }
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("Resource not found: \"");
        sb2.append(strConcat);
        sb2.append("\" ClassLoader: ");
        sb2.append(classLoader != null ? classLoader.toString() : BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_SYSTEM);
        throw new IOException(sb2.toString());
    }
}
