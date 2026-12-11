package com.tencent.bugly.crashreport.crash.anr;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.quick.qt.analytics.autotrack.r;
import com.tencent.bugly.proguard.al;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class TraceFileHelper {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f26327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f26328b;
        public long c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Map<String, String[]> f26329d;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface b {
        boolean a(long j);

        boolean a(long j, long j2, String str);

        boolean a(String str, int i3, String str2, String str3);
    }

    private static Object[] a(BufferedReader bufferedReader, Pattern... patternArr) throws IOException {
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return null;
            }
            for (Pattern pattern : patternArr) {
                if (pattern.matcher(line).matches()) {
                    return new Object[]{pattern, line};
                }
            }
        }
    }

    private static String b(BufferedReader bufferedReader) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null || line.trim().length() <= 0) {
                break;
            }
            stringBuffer.append(line.concat(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE));
        }
        return stringBuffer.toString();
    }

    public static a readFirstDumpInfo(String str, boolean z10) throws Throwable {
        if (str == null) {
            al.e("path:%s", str);
            return null;
        }
        a aVar = new a();
        readTraceFile(str, new com.tencent.bugly.crashreport.crash.anr.b(aVar, z10));
        if (aVar.f26327a > 0 && aVar.c > 0 && aVar.f26328b != null) {
            return aVar;
        }
        al.e("first dump error %s", aVar.f26327a + " " + aVar.c + " " + aVar.f26328b);
        return null;
    }

    public static a readTargetDumpInfo(String str, String str2, boolean z10) {
        if (str == null || str2 == null) {
            return null;
        }
        a aVar = new a();
        readTraceFile(str2, new com.tencent.bugly.crashreport.crash.anr.a(aVar, str, z10));
        if (aVar.f26327a <= 0 || aVar.c <= 0 || aVar.f26328b == null) {
            return null;
        }
        return aVar;
    }

    public static void readTraceFile(String str, b bVar) throws Throwable {
        Throwable th;
        if (str == null || bVar == null) {
            return;
        }
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        file.lastModified();
        file.length();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                try {
                    Pattern patternCompile = Pattern.compile("-{5}\\spid\\s\\d+\\sat\\s\\d+-\\d+-\\d+\\s\\d{2}:\\d{2}:\\d{2}\\s-{5}");
                    Pattern patternCompile2 = Pattern.compile("-{5}\\send\\s\\d+\\s-{5}");
                    Pattern patternCompile3 = Pattern.compile("Cmd\\sline:\\s(\\S+)");
                    Pattern patternCompile4 = Pattern.compile("\".+\"\\s(daemon\\s){0,1}prio=\\d+\\stid=\\d+\\s.*");
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(r.c, Locale.US);
                    while (true) {
                        Object[] objArrA = a(bufferedReader2, patternCompile);
                        if (objArrA != null) {
                            Object[] objArrA2 = a(bufferedReader2, patternCompile3);
                            if (objArrA2 != null) {
                                String[] strArrSplit = objArrA[1].toString().split("\\s");
                                long j = Long.parseLong(strArrSplit[2]);
                                long time = simpleDateFormat.parse(strArrSplit[4] + " " + strArrSplit[5]).getTime();
                                Matcher matcher = patternCompile3.matcher(objArrA2[1].toString());
                                matcher.find();
                                matcher.group(1);
                                if (bVar.a(j, time, matcher.group(1))) {
                                    while (true) {
                                        Object[] objArrA3 = a(bufferedReader2, patternCompile4, patternCompile2);
                                        if (objArrA3 != null) {
                                            if (objArrA3[0] != patternCompile4) {
                                                if (bVar.a(Long.parseLong(objArrA3[1].toString().split("\\s")[2]))) {
                                                    break;
                                                }
                                                try {
                                                    bufferedReader2.close();
                                                    return;
                                                } catch (IOException e10) {
                                                    e = e10;
                                                    if (al.a(e)) {
                                                        return;
                                                    }
                                                }
                                            } else {
                                                String string = objArrA3[1].toString();
                                                Matcher matcher2 = Pattern.compile("\".+\"").matcher(string);
                                                matcher2.find();
                                                String strGroup = matcher2.group();
                                                String strSubstring = strGroup.substring(1, strGroup.length() - 1);
                                                string.contains("NATIVE");
                                                Matcher matcher3 = Pattern.compile("tid=\\d+").matcher(string);
                                                matcher3.find();
                                                String strGroup2 = matcher3.group();
                                                bVar.a(strSubstring, Integer.parseInt(strGroup2.substring(strGroup2.indexOf("=") + 1)), a(bufferedReader2), b(bufferedReader2));
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    try {
                                        bufferedReader2.close();
                                        return;
                                    } catch (IOException e11) {
                                        e = e11;
                                        if (al.a(e)) {
                                            return;
                                        }
                                    }
                                }
                            } else {
                                al.d("Failed to find process name.", new Object[0]);
                                try {
                                    bufferedReader2.close();
                                    return;
                                } catch (IOException e12) {
                                    e = e12;
                                    if (al.a(e)) {
                                        return;
                                    }
                                }
                            }
                        } else {
                            try {
                                bufferedReader2.close();
                                return;
                            } catch (IOException e13) {
                                e = e13;
                                if (al.a(e)) {
                                    return;
                                }
                            }
                        }
                        e.printStackTrace();
                        return;
                    }
                } catch (Exception e14) {
                    e = e14;
                    bufferedReader = bufferedReader2;
                    if (!al.a(e)) {
                        e.printStackTrace();
                    }
                    al.d("trace open fail:%s : %s", e.getClass().getName(), e.getMessage());
                    if (bufferedReader == null) {
                        return;
                    }
                    try {
                        bufferedReader.close();
                    } catch (IOException e15) {
                        e = e15;
                        if (al.a(e)) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader == null) {
                        throw th;
                    }
                    try {
                        bufferedReader.close();
                        throw th;
                    } catch (IOException e16) {
                        if (al.a(e16)) {
                            throw th;
                        }
                        e16.printStackTrace();
                        throw th;
                    }
                }
            } catch (Exception e17) {
                e = e17;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static String a(BufferedReader bufferedReader) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i3 = 0; i3 < 3; i3++) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return null;
            }
            stringBuffer.append(line.concat(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE));
        }
        return stringBuffer.toString();
    }
}
