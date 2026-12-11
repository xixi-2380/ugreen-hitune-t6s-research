package io.netty.util;

import androidx.appcompat.widget.d1;
import com.facebook.react.modules.systeminfo.AndroidInfoHelpers;
import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SocketUtils;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class NetUtil {
    private static final int IPV4_MAX_CHAR_BETWEEN_SEPARATOR = 3;
    private static final boolean IPV4_PREFERRED;
    private static final int IPV4_SEPARATORS = 3;
    private static final boolean IPV6_ADDRESSES_PREFERRED;
    private static final int IPV6_BYTE_COUNT = 16;
    private static final int IPV6_MAX_CHAR_BETWEEN_SEPARATOR = 4;
    private static final int IPV6_MAX_CHAR_COUNT = 39;
    private static final int IPV6_MAX_SEPARATORS = 8;
    private static final int IPV6_MIN_SEPARATORS = 2;
    private static final int IPV6_WORD_COUNT = 8;
    public static final InetAddress LOCALHOST;
    public static final Inet4Address LOCALHOST4;
    public static final Inet6Address LOCALHOST6;
    public static final NetworkInterface LOOPBACK_IF;
    public static final int SOMAXCONN;
    private static final InternalLogger logger;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static {
        Inet4Address inet4Address;
        Inet6Address inet6Address;
        ArrayList<NetworkInterface> arrayList;
        Iterator it;
        InetAddress inetAddressNextElement;
        InetAddress inetAddress;
        InetAddress inetAddress2;
        boolean z10 = SystemPropertyUtil.getBoolean("java.net.preferIPv4Stack", false);
        IPV4_PREFERRED = z10;
        boolean z11 = SystemPropertyUtil.getBoolean("java.net.preferIPv6Addresses", false);
        IPV6_ADDRESSES_PREFERRED = z11;
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) NetUtil.class);
        logger = internalLoggerFactory;
        internalLoggerFactory.debug("-Djava.net.preferIPv4Stack: {}", Boolean.valueOf(z10));
        internalLoggerFactory.debug("-Djava.net.preferIPv6Addresses: {}", Boolean.valueOf(z11));
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};
        NetworkInterface networkInterface = null;
        try {
            inet4Address = (Inet4Address) InetAddress.getByAddress(AndroidInfoHelpers.DEVICE_LOCALHOST, new byte[]{Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT, 0, 0, 1});
        } catch (Exception e10) {
            PlatformDependent.throwException(e10);
            inet4Address = null;
        }
        LOCALHOST4 = inet4Address;
        try {
            try {
                inet6Address = (Inet6Address) InetAddress.getByAddress(AndroidInfoHelpers.DEVICE_LOCALHOST, bArr);
                loop1: while (true) {
                    if (!it.hasNext()) {
                        inetAddressNextElement = null;
                        break;
                    }
                    NetworkInterface networkInterface2 = (NetworkInterface) it.next();
                    Enumeration<InetAddress> enumerationAddressesFromNetworkInterface = SocketUtils.addressesFromNetworkInterface(networkInterface2);
                    while (enumerationAddressesFromNetworkInterface.hasMoreElements()) {
                        inetAddressNextElement = enumerationAddressesFromNetworkInterface.nextElement();
                        if (inetAddressNextElement.isLoopbackAddress()) {
                            networkInterface = networkInterface2;
                            break loop1;
                        }
                    }
                }
            } catch (Exception e11) {
                PlatformDependent.throwException(e11);
                inet6Address = null;
            }
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                while (networkInterfaces.hasMoreElements()) {
                    NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                    if (SocketUtils.addressesFromNetworkInterface(networkInterfaceNextElement).hasMoreElements()) {
                        arrayList.add(networkInterfaceNextElement);
                    }
                }
            }
        } catch (SocketException e12) {
            logger.warn("Failed to retrieve the list of available network interfaces", (Throwable) e12);
        }
        LOCALHOST6 = inet6Address;
        arrayList = new ArrayList();
        it = arrayList.iterator();
        if (networkInterface == null) {
            try {
                for (NetworkInterface networkInterface3 : arrayList) {
                    if (networkInterface3.isLoopback()) {
                        Enumeration<InetAddress> enumerationAddressesFromNetworkInterface2 = SocketUtils.addressesFromNetworkInterface(networkInterface3);
                        if (enumerationAddressesFromNetworkInterface2.hasMoreElements()) {
                            try {
                                inetAddressNextElement = enumerationAddressesFromNetworkInterface2.nextElement();
                                networkInterface = networkInterface3;
                                break;
                            } catch (SocketException e13) {
                                e = e13;
                                networkInterface = networkInterface3;
                                logger.warn("Failed to find the loopback interface", (Throwable) e);
                            }
                        }
                    }
                }
                if (networkInterface == null) {
                    logger.warn("Failed to find the loopback interface");
                }
            } catch (SocketException e14) {
                e = e14;
            }
        }
        if (networkInterface == null) {
            if (inetAddressNextElement == null) {
                try {
                    if (NetworkInterface.getByInetAddress(LOCALHOST6) != null) {
                        logger.debug("Using hard-coded IPv6 localhost address: {}", inet6Address);
                    } else {
                        inetAddress = inetAddressNextElement;
                    }
                    if (inetAddress == null) {
                        inetAddress = inet6Address;
                        logger.debug("Using hard-coded IPv4 localhost address: {}", inet4Address);
                        inetAddress2 = inet4Address;
                    } else {
                        inetAddress = inet6Address;
                        inetAddress2 = inetAddress;
                    }
                } catch (Exception unused) {
                    if (inetAddressNextElement != null) {
                        inetAddress2 = inetAddressNextElement;
                    }
                    LOOPBACK_IF = networkInterface;
                    LOCALHOST = inetAddress2;
                    SOMAXCONN = ((Integer) AccessController.doPrivileged(new PrivilegedAction<Integer>() { // from class: io.netty.util.NetUtil.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        /* JADX WARN: Not initialized variable reg: 4, insn: 0x0046: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:15:0x0046 */
                        @Override // java.security.PrivilegedAction
                        public Integer run() throws Throwable {
                            BufferedReader bufferedReader;
                            BufferedReader bufferedReader2;
                            Exception e15;
                            Integer numSysctlGetInt;
                            int iIntValue = PlatformDependent.isWindows() ? 200 : 128;
                            File file = new File("/proc/sys/net/core/somaxconn");
                            BufferedReader bufferedReader3 = null;
                            try {
                                try {
                                    try {
                                        if (file.exists()) {
                                            bufferedReader2 = new BufferedReader(new FileReader(file));
                                            try {
                                                iIntValue = Integer.parseInt(bufferedReader2.readLine());
                                                if (NetUtil.logger.isDebugEnabled()) {
                                                    NetUtil.logger.debug("{}: {}", file, Integer.valueOf(iIntValue));
                                                }
                                                bufferedReader3 = bufferedReader2;
                                            } catch (Exception e16) {
                                                e15 = e16;
                                                NetUtil.logger.debug("Failed to get SOMAXCONN from sysctl and file {}. Default: {}", file, Integer.valueOf(iIntValue), e15);
                                                if (bufferedReader2 != null) {
                                                    bufferedReader2.close();
                                                }
                                                return Integer.valueOf(iIntValue);
                                            }
                                        } else {
                                            if (SystemPropertyUtil.getBoolean("io.netty.net.somaxconn.trySysctl", false)) {
                                                numSysctlGetInt = NetUtil.sysctlGetInt("kern.ipc.somaxconn");
                                                if (numSysctlGetInt == null) {
                                                    numSysctlGetInt = NetUtil.sysctlGetInt("kern.ipc.soacceptqueue");
                                                    if (numSysctlGetInt != null) {
                                                        iIntValue = numSysctlGetInt.intValue();
                                                    }
                                                } else {
                                                    iIntValue = numSysctlGetInt.intValue();
                                                }
                                            } else {
                                                numSysctlGetInt = null;
                                            }
                                            if (numSysctlGetInt == null) {
                                                NetUtil.logger.debug("Failed to get SOMAXCONN from sysctl and file {}. Default: {}", file, Integer.valueOf(iIntValue));
                                            }
                                        }
                                        if (bufferedReader3 != null) {
                                            bufferedReader3.close();
                                        }
                                    } catch (Exception unused2) {
                                    }
                                } catch (Exception e17) {
                                    bufferedReader2 = null;
                                    e15 = e17;
                                } catch (Throwable th) {
                                    th = th;
                                    if (bufferedReader3 != null) {
                                        try {
                                            bufferedReader3.close();
                                        } catch (Exception unused3) {
                                        }
                                    }
                                    throw th;
                                }
                                return Integer.valueOf(iIntValue);
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader3 = bufferedReader;
                            }
                        }
                    })).intValue();
                } catch (Throwable th) {
                    if (inetAddressNextElement == null) {
                        logger.debug("Using hard-coded IPv4 localhost address: {}", inet4Address);
                    }
                    throw th;
                }
            }
            LOOPBACK_IF = networkInterface;
            LOCALHOST = inetAddress2;
            SOMAXCONN = ((Integer) AccessController.doPrivileged(new PrivilegedAction<Integer>() { // from class: io.netty.util.NetUtil.1
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Not initialized variable reg: 4, insn: 0x0046: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:15:0x0046 */
                @Override // java.security.PrivilegedAction
                public Integer run() throws Throwable {
                    BufferedReader bufferedReader;
                    BufferedReader bufferedReader2;
                    Exception e15;
                    Integer numSysctlGetInt;
                    int iIntValue = PlatformDependent.isWindows() ? 200 : 128;
                    File file = new File("/proc/sys/net/core/somaxconn");
                    BufferedReader bufferedReader3 = null;
                    try {
                        try {
                            try {
                                if (file.exists()) {
                                    bufferedReader2 = new BufferedReader(new FileReader(file));
                                    try {
                                        iIntValue = Integer.parseInt(bufferedReader2.readLine());
                                        if (NetUtil.logger.isDebugEnabled()) {
                                            NetUtil.logger.debug("{}: {}", file, Integer.valueOf(iIntValue));
                                        }
                                        bufferedReader3 = bufferedReader2;
                                    } catch (Exception e16) {
                                        e15 = e16;
                                        NetUtil.logger.debug("Failed to get SOMAXCONN from sysctl and file {}. Default: {}", file, Integer.valueOf(iIntValue), e15);
                                        if (bufferedReader2 != null) {
                                            bufferedReader2.close();
                                        }
                                        return Integer.valueOf(iIntValue);
                                    }
                                } else {
                                    if (SystemPropertyUtil.getBoolean("io.netty.net.somaxconn.trySysctl", false)) {
                                        numSysctlGetInt = NetUtil.sysctlGetInt("kern.ipc.somaxconn");
                                        if (numSysctlGetInt == null) {
                                            numSysctlGetInt = NetUtil.sysctlGetInt("kern.ipc.soacceptqueue");
                                            if (numSysctlGetInt != null) {
                                                iIntValue = numSysctlGetInt.intValue();
                                            }
                                        } else {
                                            iIntValue = numSysctlGetInt.intValue();
                                        }
                                    } else {
                                        numSysctlGetInt = null;
                                    }
                                    if (numSysctlGetInt == null) {
                                        NetUtil.logger.debug("Failed to get SOMAXCONN from sysctl and file {}. Default: {}", file, Integer.valueOf(iIntValue));
                                    }
                                }
                                if (bufferedReader3 != null) {
                                    bufferedReader3.close();
                                }
                            } catch (Exception unused2) {
                            }
                        } catch (Exception e17) {
                            bufferedReader2 = null;
                            e15 = e17;
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedReader3 != null) {
                                try {
                                    bufferedReader3.close();
                                } catch (Exception unused3) {
                                }
                            }
                            throw th;
                        }
                        return Integer.valueOf(iIntValue);
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader3 = bufferedReader;
                    }
                }
            })).intValue();
        }
        logger.debug("Loopback interface: {} ({}, {})", networkInterface.getName(), networkInterface.getDisplayName(), inetAddressNextElement.getHostAddress());
        inetAddress2 = inetAddressNextElement;
        LOOPBACK_IF = networkInterface;
        LOCALHOST = inetAddress2;
        SOMAXCONN = ((Integer) AccessController.doPrivileged(new PrivilegedAction<Integer>() { // from class: io.netty.util.NetUtil.1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Not initialized variable reg: 4, insn: 0x0046: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:15:0x0046 */
            @Override // java.security.PrivilegedAction
            public Integer run() throws Throwable {
                BufferedReader bufferedReader;
                BufferedReader bufferedReader2;
                Exception e15;
                Integer numSysctlGetInt;
                int iIntValue = PlatformDependent.isWindows() ? 200 : 128;
                File file = new File("/proc/sys/net/core/somaxconn");
                BufferedReader bufferedReader3 = null;
                try {
                    try {
                        try {
                            if (file.exists()) {
                                bufferedReader2 = new BufferedReader(new FileReader(file));
                                try {
                                    iIntValue = Integer.parseInt(bufferedReader2.readLine());
                                    if (NetUtil.logger.isDebugEnabled()) {
                                        NetUtil.logger.debug("{}: {}", file, Integer.valueOf(iIntValue));
                                    }
                                    bufferedReader3 = bufferedReader2;
                                } catch (Exception e16) {
                                    e15 = e16;
                                    NetUtil.logger.debug("Failed to get SOMAXCONN from sysctl and file {}. Default: {}", file, Integer.valueOf(iIntValue), e15);
                                    if (bufferedReader2 != null) {
                                        bufferedReader2.close();
                                    }
                                    return Integer.valueOf(iIntValue);
                                }
                            } else {
                                if (SystemPropertyUtil.getBoolean("io.netty.net.somaxconn.trySysctl", false)) {
                                    numSysctlGetInt = NetUtil.sysctlGetInt("kern.ipc.somaxconn");
                                    if (numSysctlGetInt == null) {
                                        numSysctlGetInt = NetUtil.sysctlGetInt("kern.ipc.soacceptqueue");
                                        if (numSysctlGetInt != null) {
                                            iIntValue = numSysctlGetInt.intValue();
                                        }
                                    } else {
                                        iIntValue = numSysctlGetInt.intValue();
                                    }
                                } else {
                                    numSysctlGetInt = null;
                                }
                                if (numSysctlGetInt == null) {
                                    NetUtil.logger.debug("Failed to get SOMAXCONN from sysctl and file {}. Default: {}", file, Integer.valueOf(iIntValue));
                                }
                            }
                            if (bufferedReader3 != null) {
                                bufferedReader3.close();
                            }
                        } catch (Exception unused2) {
                        }
                    } catch (Exception e17) {
                        bufferedReader2 = null;
                        e15 = e17;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader3 != null) {
                            try {
                                bufferedReader3.close();
                            } catch (Exception unused3) {
                            }
                        }
                        throw th;
                    }
                    return Integer.valueOf(iIntValue);
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader3 = bufferedReader;
                }
            }
        })).intValue();
    }

    private NetUtil() {
    }

    public static String bytesToIpAddress(byte[] bArr) {
        return bytesToIpAddress(bArr, 0, bArr.length);
    }

    public static byte[] createByteArrayFromIpAddressString(String str) {
        if (isValidIpV4Address(str)) {
            return validIpV4ToBytes(str);
        }
        if (!isValidIpV6Address(str)) {
            return null;
        }
        if (str.charAt(0) == '[') {
            str = AbstractC1141j.l(1, 1, str);
        }
        int iIndexOf = str.indexOf(37);
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        return getIPv6ByName(str, true);
    }

    private static int decimalDigit(String str, int i3) {
        return str.charAt(i3) - '0';
    }

    public static Inet6Address getByName(CharSequence charSequence) {
        return getByName(charSequence, true);
    }

    public static String getHostname(InetSocketAddress inetSocketAddress) {
        return PlatformDependent.javaVersion() >= 7 ? inetSocketAddress.getHostString() : inetSocketAddress.getHostName();
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0198  */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x01a8, code lost:
    
        if (r7 <= 2) goto L130;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static byte[] getIPv6ByName(java.lang.CharSequence r27, boolean r28) {
        /*
            Method dump skipped, instruction units count: 668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.NetUtil.getIPv6ByName(java.lang.CharSequence, boolean):byte[]");
    }

    private static boolean inRangeEndExclusive(int i3, int i10, int i11) {
        return i3 >= i10 && i3 < i11;
    }

    public static String intToIpAddress(int i3) {
        StringBuilder sb2 = new StringBuilder(15);
        sb2.append((i3 >> 24) & 255);
        sb2.append('.');
        sb2.append((i3 >> 16) & 255);
        sb2.append('.');
        sb2.append((i3 >> 8) & 255);
        sb2.append('.');
        sb2.append(i3 & 255);
        return sb2.toString();
    }

    private static byte ipv4WordToByte(String str, int i3, int i10) {
        int iDecimalDigit = decimalDigit(str, i3);
        int i11 = i3 + 1;
        if (i11 == i10) {
            return (byte) iDecimalDigit;
        }
        int iDecimalDigit2 = (iDecimalDigit * 10) + decimalDigit(str, i11);
        int i12 = i3 + 2;
        return i12 == i10 ? (byte) iDecimalDigit2 : (byte) ((iDecimalDigit2 * 10) + decimalDigit(str, i12));
    }

    public static boolean isIpV4StackPreferred() {
        return IPV4_PREFERRED;
    }

    public static boolean isIpV6AddressesPreferred() {
        return IPV6_ADDRESSES_PREFERRED;
    }

    private static boolean isValidHexChar(char c) {
        if (c >= '0' && c <= '9') {
            return true;
        }
        if (c < 'A' || c > 'F') {
            return c >= 'a' && c <= 'f';
        }
        return true;
    }

    private static boolean isValidIPv4Mapped(byte[] bArr, int i3, int i10, int i11) {
        boolean z10 = i11 + i10 >= 14;
        return i3 <= 12 && i3 >= 2 && (!z10 || i10 < 12) && isValidIPv4MappedSeparators(bArr[i3 + (-1)], bArr[i3 + (-2)], z10) && PlatformDependent.isZero(bArr, 0, i3 + (-3));
    }

    private static boolean isValidIPv4MappedChar(char c) {
        return c == 'f' || c == 'F';
    }

    private static boolean isValidIPv4MappedSeparators(byte b10, byte b11, boolean z10) {
        if (b10 != b11) {
            return false;
        }
        if (b10 != 0) {
            return !z10 && b11 == -1;
        }
        return true;
    }

    public static boolean isValidIpV4Address(CharSequence charSequence) {
        return isValidIpV4Address(charSequence, 0, charSequence.length());
    }

    private static boolean isValidIpV4Address0(CharSequence charSequence, int i3, int i10) {
        int iIndexOf;
        int iIndexOf2;
        int iIndexOf3;
        int i11 = i10 - i3;
        return i11 <= 15 && i11 >= 7 && (iIndexOf = AsciiString.indexOf(charSequence, '.', i3 + 1)) > 0 && isValidIpV4Word(charSequence, i3, iIndexOf) && (iIndexOf2 = AsciiString.indexOf(charSequence, '.', iIndexOf + 2)) > 0 && isValidIpV4Word(charSequence, iIndexOf + 1, iIndexOf2) && (iIndexOf3 = AsciiString.indexOf(charSequence, '.', iIndexOf2 + 2)) > 0 && isValidIpV4Word(charSequence, iIndexOf2 + 1, iIndexOf3) && isValidIpV4Word(charSequence, iIndexOf3 + 1, i10);
    }

    private static boolean isValidIpV4Word(CharSequence charSequence, int i3, int i10) {
        char cCharAt;
        char cCharAt2;
        int i11 = i10 - i3;
        if (i11 >= 1 && i11 <= 3 && (cCharAt = charSequence.charAt(i3)) >= '0') {
            if (i11 == 3) {
                char cCharAt3 = charSequence.charAt(i3 + 1);
                return cCharAt3 >= '0' && (cCharAt2 = charSequence.charAt(i3 + 2)) >= '0' && ((cCharAt <= '1' && cCharAt3 <= '9' && cCharAt2 <= '9') || (cCharAt == '2' && cCharAt3 <= '5' && (cCharAt2 <= '5' || (cCharAt3 < '5' && cCharAt2 <= '9'))));
            }
            if (cCharAt <= '9' && (i11 == 1 || isValidNumericChar(charSequence.charAt(i3 + 1)))) {
                return true;
            }
        }
        return false;
    }

    public static boolean isValidIpV6Address(String str) {
        return isValidIpV6Address((CharSequence) str);
    }

    private static boolean isValidNumericChar(char c) {
        return c >= '0' && c <= '9';
    }

    private static StringBuilder newSocketAddressStringBuilder(String str, String str2, boolean z10) {
        int length = str.length();
        if (z10) {
            StringBuilder sb2 = new StringBuilder(str2.length() + length + 1);
            sb2.append(str);
            return sb2;
        }
        StringBuilder sb3 = new StringBuilder(str2.length() + length + 3);
        if (length > 1 && str.charAt(0) == '[' && str.charAt(length - 1) == ']') {
            sb3.append(str);
            return sb3;
        }
        sb3.append('[');
        sb3.append(str);
        sb3.append(']');
        return sb3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Integer sysctlGetInt(String str) throws IOException {
        Process processStart = new ProcessBuilder("sysctl", str).start();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream()));
            try {
                String line = bufferedReader.readLine();
                if (line.startsWith(str)) {
                    int length = line.length();
                    while (true) {
                        length--;
                        if (length <= str.length()) {
                            break;
                        }
                        if (!Character.isDigit(line.charAt(length))) {
                            Integer numValueOf = Integer.valueOf(line.substring(length + 1, line.length()));
                            bufferedReader.close();
                            processStart.destroy();
                            return numValueOf;
                        }
                    }
                }
                bufferedReader.close();
                processStart.destroy();
                return null;
            } catch (Throwable th) {
                bufferedReader.close();
                throw th;
            }
        } catch (Throwable th2) {
            if (processStart != null) {
                processStart.destroy();
            }
            throw th2;
        }
    }

    public static String toAddressString(InetAddress inetAddress) {
        return toAddressString(inetAddress, false);
    }

    public static String toSocketAddressString(InetSocketAddress inetSocketAddress) {
        StringBuilder sbNewSocketAddressStringBuilder;
        String strValueOf = String.valueOf(inetSocketAddress.getPort());
        if (inetSocketAddress.isUnresolved()) {
            String hostname = getHostname(inetSocketAddress);
            sbNewSocketAddressStringBuilder = newSocketAddressStringBuilder(hostname, strValueOf, !isValidIpV6Address(hostname));
        } else {
            InetAddress address = inetSocketAddress.getAddress();
            sbNewSocketAddressStringBuilder = newSocketAddressStringBuilder(toAddressString(address), strValueOf, address instanceof Inet4Address);
        }
        sbNewSocketAddressStringBuilder.append(':');
        sbNewSocketAddressStringBuilder.append(strValueOf);
        return sbNewSocketAddressStringBuilder.toString();
    }

    public static byte[] validIpV4ToBytes(String str) {
        int iIndexOf = str.indexOf(46, 1);
        byte bIpv4WordToByte = ipv4WordToByte(str, 0, iIndexOf);
        int i3 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(46, iIndexOf + 2);
        byte bIpv4WordToByte2 = ipv4WordToByte(str, i3, iIndexOf2);
        int iIndexOf3 = str.indexOf(46, iIndexOf2 + 2);
        return new byte[]{bIpv4WordToByte, bIpv4WordToByte2, ipv4WordToByte(str, iIndexOf2 + 1, iIndexOf3), ipv4WordToByte(str, iIndexOf3 + 1, str.length())};
    }

    public static String bytesToIpAddress(byte[] bArr, int i3, int i10) {
        if (i10 != 4) {
            if (i10 == 16) {
                return toAddressString(bArr, i3, false);
            }
            throw new IllegalArgumentException(d1.m(i10, "length: ", " (expected: 4 or 16)"));
        }
        StringBuilder sb2 = new StringBuilder(15);
        sb2.append(bArr[i3] & 255);
        sb2.append('.');
        sb2.append(bArr[i3 + 1] & 255);
        sb2.append('.');
        sb2.append(bArr[i3 + 2] & 255);
        sb2.append('.');
        sb2.append(bArr[i3 + 3] & 255);
        return sb2.toString();
    }

    public static Inet6Address getByName(CharSequence charSequence, boolean z10) {
        byte[] iPv6ByName = getIPv6ByName(charSequence, z10);
        if (iPv6ByName == null) {
            return null;
        }
        try {
            return Inet6Address.getByAddress((String) null, iPv6ByName, -1);
        } catch (UnknownHostException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static boolean isValidIpV4Address(String str) {
        return isValidIpV4Address(str, 0, str.length());
    }

    public static boolean isValidIpV6Address(CharSequence charSequence) {
        int i3;
        int i10;
        int length = charSequence.length();
        int i11 = 2;
        if (length < 2) {
            return false;
        }
        char cCharAt = charSequence.charAt(0);
        if (cCharAt == '[') {
            length--;
            if (charSequence.charAt(length) != ']') {
                return false;
            }
            cCharAt = charSequence.charAt(1);
            i3 = 1;
        } else {
            i3 = 0;
        }
        if (cCharAt != ':') {
            i10 = -1;
            i11 = 0;
        } else {
            if (charSequence.charAt(i3 + 1) != ':') {
                return false;
            }
            int i12 = i3;
            i3 += 2;
            i10 = i12;
        }
        int i13 = 0;
        for (int i14 = i3; i14 < length; i14++) {
            char cCharAt2 = charSequence.charAt(i14);
            if (!isValidHexChar(cCharAt2)) {
                if (cCharAt2 == '%') {
                    length = i14;
                    break;
                }
                if (cCharAt2 == '.') {
                    if ((i10 < 0 && i11 != 6) || ((i11 == 7 && i10 >= i3) || i11 > 7)) {
                        return false;
                    }
                    int i15 = i14 - i13;
                    int i16 = i15 - 2;
                    if (isValidIPv4MappedChar(charSequence.charAt(i16))) {
                        if (!isValidIPv4MappedChar(charSequence.charAt(i15 - 3)) || !isValidIPv4MappedChar(charSequence.charAt(i15 - 4)) || !isValidIPv4MappedChar(charSequence.charAt(i15 - 5))) {
                            return false;
                        }
                        i16 = i15 - 7;
                    }
                    while (i16 >= i3) {
                        char cCharAt3 = charSequence.charAt(i16);
                        if (cCharAt3 != '0' && cCharAt3 != ':') {
                            return false;
                        }
                        i16--;
                    }
                    int iIndexOf = AsciiString.indexOf(charSequence, '%', i15 + 7);
                    if (iIndexOf >= 0) {
                        length = iIndexOf;
                    }
                    return isValidIpV4Address(charSequence, i15, length);
                }
                if (cCharAt2 != ':' || i11 > 7) {
                    return false;
                }
                int i17 = i14 - 1;
                if (charSequence.charAt(i17) != ':') {
                    i13 = 0;
                } else {
                    if (i10 >= 0) {
                        return false;
                    }
                    i10 = i17;
                }
                i11++;
            } else {
                if (i13 >= 4) {
                    return false;
                }
                i13++;
            }
        }
        if (i10 < 0) {
            return i11 == 7 && i13 > 0;
        }
        return i10 + 2 == length || (i13 > 0 && (i11 < 8 || i10 <= i3));
    }

    public static String toAddressString(InetAddress inetAddress, boolean z10) {
        if (inetAddress instanceof Inet4Address) {
            return inetAddress.getHostAddress();
        }
        if (inetAddress instanceof Inet6Address) {
            return toAddressString(inetAddress.getAddress(), 0, z10);
        }
        throw new IllegalArgumentException("Unhandled type: " + inetAddress);
    }

    private static boolean isValidIpV4Address(CharSequence charSequence, int i3, int i10) {
        if (charSequence instanceof String) {
            return isValidIpV4Address((String) charSequence, i3, i10);
        }
        if (charSequence instanceof AsciiString) {
            return isValidIpV4Address((AsciiString) charSequence, i3, i10);
        }
        return isValidIpV4Address0(charSequence, i3, i10);
    }

    private static boolean isValidIpV4Address(String str, int i3, int i10) {
        int iIndexOf;
        int iIndexOf2;
        int iIndexOf3;
        int i11 = i10 - i3;
        return i11 <= 15 && i11 >= 7 && (iIndexOf = str.indexOf(46, i3 + 1)) > 0 && isValidIpV4Word(str, i3, iIndexOf) && (iIndexOf2 = str.indexOf(46, iIndexOf + 2)) > 0 && isValidIpV4Word(str, iIndexOf + 1, iIndexOf2) && (iIndexOf3 = str.indexOf(46, iIndexOf2 + 2)) > 0 && isValidIpV4Word(str, iIndexOf2 + 1, iIndexOf3) && isValidIpV4Word(str, iIndexOf3 + 1, i10);
    }

    private static String toAddressString(byte[] bArr, int i3, boolean z10) {
        int i10;
        int i11;
        int[] iArr = new int[8];
        int i12 = i3 + 8;
        while (true) {
            i10 = 1;
            if (i3 >= i12) {
                break;
            }
            int i13 = i3 << 1;
            iArr[i3] = (bArr[i13 + 1] & 255) | ((bArr[i13] & 255) << 8);
            i3++;
        }
        int i14 = -1;
        boolean z11 = false;
        int i15 = -1;
        int i16 = -1;
        int i17 = 0;
        int i18 = 0;
        while (i17 < 8) {
            if (iArr[i17] == 0) {
                if (i15 < 0) {
                    i15 = i17;
                }
            } else if (i15 >= 0) {
                int i19 = i17 - i15;
                if (i19 > i18) {
                    i18 = i19;
                } else {
                    i15 = i16;
                }
                i16 = i15;
                i15 = -1;
            }
            i17++;
        }
        if (i15 < 0 || (i11 = i17 - i15) <= i18) {
            i15 = i16;
        } else {
            i18 = i11;
        }
        if (i18 == 1) {
            i18 = 0;
        } else {
            i14 = i15;
        }
        int i20 = i18 + i14;
        StringBuilder sb2 = new StringBuilder(39);
        if (i20 < 0) {
            sb2.append(Integer.toHexString(iArr[0]));
            while (i10 < 8) {
                sb2.append(':');
                sb2.append(Integer.toHexString(iArr[i10]));
                i10++;
            }
        } else {
            if (inRangeEndExclusive(0, i14, i20)) {
                sb2.append("::");
                if (z10 && i20 == 5 && iArr[5] == 65535) {
                    z11 = true;
                }
            } else {
                sb2.append(Integer.toHexString(iArr[0]));
            }
            while (i10 < 8) {
                if (!inRangeEndExclusive(i10, i14, i20)) {
                    if (!inRangeEndExclusive(i10 - 1, i14, i20)) {
                        if (z11 && i10 != 6) {
                            sb2.append('.');
                        } else {
                            sb2.append(':');
                        }
                    }
                    if (z11 && i10 > 5) {
                        sb2.append(iArr[i10] >> 8);
                        sb2.append('.');
                        sb2.append(iArr[i10] & 255);
                    } else {
                        sb2.append(Integer.toHexString(iArr[i10]));
                    }
                } else if (!inRangeEndExclusive(i10 - 1, i14, i20)) {
                    sb2.append("::");
                }
                i10++;
            }
        }
        return sb2.toString();
    }

    public static String toSocketAddressString(String str, int i3) {
        String strValueOf = String.valueOf(i3);
        StringBuilder sbNewSocketAddressStringBuilder = newSocketAddressStringBuilder(str, strValueOf, !isValidIpV6Address(str));
        sbNewSocketAddressStringBuilder.append(':');
        sbNewSocketAddressStringBuilder.append(strValueOf);
        return sbNewSocketAddressStringBuilder.toString();
    }

    private static boolean isValidIpV4Address(AsciiString asciiString, int i3, int i10) {
        int iIndexOf;
        int iIndexOf2;
        int iIndexOf3;
        int i11 = i10 - i3;
        return i11 <= 15 && i11 >= 7 && (iIndexOf = asciiString.indexOf('.', i3 + 1)) > 0 && isValidIpV4Word(asciiString, i3, iIndexOf) && (iIndexOf2 = asciiString.indexOf('.', iIndexOf + 2)) > 0 && isValidIpV4Word(asciiString, iIndexOf + 1, iIndexOf2) && (iIndexOf3 = asciiString.indexOf('.', iIndexOf2 + 2)) > 0 && isValidIpV4Word(asciiString, iIndexOf2 + 1, iIndexOf3) && isValidIpV4Word(asciiString, iIndexOf3 + 1, i10);
    }
}
