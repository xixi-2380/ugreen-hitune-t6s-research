package okhttp3.internal.http2;

import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.jieli.lib.gif.GifError;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import okhttp3.internal._UtilCommonKt;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lokhttp3/internal/http2/Huffman;", "", "<init>", "()V", "", "symbol", TmpConstant.PAYLOAD_CODE, "codeBitCount", "Lkotlin/m;", "addCode", "(III)V", "Lokio/ByteString;", "source", "Lokio/BufferedSink;", "sink", "encode", "(Lokio/ByteString;Lokio/BufferedSink;)V", "bytes", "encodedLength", "(Lokio/ByteString;)I", "Lokio/BufferedSource;", "", "byteCount", "decode", "(Lokio/BufferedSource;JLokio/BufferedSink;)V", "", "CODES", "[I", "", "CODE_BIT_COUNTS", "[B", "Lokhttp3/internal/http2/Huffman$Node;", "root", "Lokhttp3/internal/http2/Huffman$Node;", "Node", "okhttp"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Huffman {
    public static final Huffman INSTANCE = new Huffman();
    private static final int[] CODES = {8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, 1016, 1017, 4090, 8185, 21, 248, 2042, 1018, 1019, 249, 2043, 250, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, GifError.ERR_NO_IMAG_DSCR, GifError.ERR_D_NO_COLOR_MAP, GifError.ERR_WRONG_RECORD, GifError.ERR_D_DATA_TOO_BIG, GifError.ERR_D_NOT_ENOUGH_MEM, 110, 111, 112, 113, UMErrorCode.E_UM_BE_FILE_OVERSIZE, 252, 115, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, 117, 40, 41, 42, 7, 43, 118, 44, 8, 9, 45, 119, 120, 121, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};
    private static final byte[] CODE_BIT_COUNTS = {13, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.GATQ, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GATQ, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GATQ, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.TOUCH, 6, 10, 10, 12, 13, 6, 8, 11, 10, 10, 8, 11, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, 15, 6, 12, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, 14, 6, 15, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, 15, 11, 14, 13, BinaryMemcacheOpcodes.TOUCH, 20, 22, 20, 20, 22, 22, 22, BinaryMemcacheOpcodes.QUITQ, 22, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.FLUSHQ, 22, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.QUITQ, 21, 22, BinaryMemcacheOpcodes.QUITQ, 22, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, 22, 21, 20, 22, 22, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.QUITQ, 21, BinaryMemcacheOpcodes.QUITQ, 22, 22, BinaryMemcacheOpcodes.FLUSHQ, 21, 22, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.QUITQ, 21, 21, 22, 21, BinaryMemcacheOpcodes.QUITQ, 22, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.QUITQ, 20, 22, 22, 22, BinaryMemcacheOpcodes.QUITQ, 22, 22, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.PREPENDQ, BinaryMemcacheOpcodes.PREPENDQ, 20, 19, 22, BinaryMemcacheOpcodes.QUITQ, 22, BinaryMemcacheOpcodes.APPENDQ, BinaryMemcacheOpcodes.PREPENDQ, BinaryMemcacheOpcodes.PREPENDQ, BinaryMemcacheOpcodes.PREPENDQ, 27, 27, BinaryMemcacheOpcodes.PREPENDQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.APPENDQ, 19, 21, BinaryMemcacheOpcodes.PREPENDQ, 27, 27, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.FLUSHQ, 21, 21, BinaryMemcacheOpcodes.PREPENDQ, BinaryMemcacheOpcodes.PREPENDQ, BinaryMemcacheOpcodes.TOUCH, 27, 27, 27, 20, BinaryMemcacheOpcodes.FLUSHQ, 20, 21, 22, 21, 21, BinaryMemcacheOpcodes.QUITQ, 22, 22, BinaryMemcacheOpcodes.APPENDQ, BinaryMemcacheOpcodes.APPENDQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.PREPENDQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.PREPENDQ, BinaryMemcacheOpcodes.PREPENDQ, 27, 27, 27, 27, 27, BinaryMemcacheOpcodes.TOUCH, 27, 27, 27, 27, 27, BinaryMemcacheOpcodes.PREPENDQ};
    private static final Node root = new Node();

    static {
        for (int i3 = 0; i3 < 256; i3++) {
            INSTANCE.addCode(i3, CODES[i3], CODE_BIT_COUNTS[i3]);
        }
    }

    private Huffman() {
    }

    private final void addCode(int symbol, int code, int codeBitCount) {
        Node node = new Node(symbol, codeBitCount);
        Node node2 = root;
        while (codeBitCount > 8) {
            codeBitCount -= 8;
            int i3 = (code >>> codeBitCount) & 255;
            Node[] children = node2.getChildren();
            h.d(children);
            Node node3 = children[i3];
            if (node3 == null) {
                node3 = new Node();
                children[i3] = node3;
            }
            node2 = node3;
        }
        int i10 = 8 - codeBitCount;
        int i11 = (code << i10) & 255;
        Node[] children2 = node2.getChildren();
        h.d(children2);
        Arrays.fill(children2, i11, (1 << i10) + i11, node);
    }

    public final void decode(BufferedSource source, long byteCount, BufferedSink sink) throws IOException {
        h.g(source, "source");
        h.g(sink, "sink");
        Node node = root;
        int iAnd = 0;
        int terminalBitCount = 0;
        for (long j = 0; j < byteCount; j++) {
            iAnd = (iAnd << 8) | _UtilCommonKt.and(source.readByte(), 255);
            terminalBitCount += 8;
            while (terminalBitCount >= 8) {
                Node[] children = node.getChildren();
                h.d(children);
                node = children[(iAnd >>> (terminalBitCount - 8)) & 255];
                h.d(node);
                if (node.getChildren() == null) {
                    sink.writeByte(node.getSymbol());
                    terminalBitCount -= node.getTerminalBitCount();
                    node = root;
                } else {
                    terminalBitCount -= 8;
                }
            }
        }
        while (terminalBitCount > 0) {
            Node[] children2 = node.getChildren();
            h.d(children2);
            Node node2 = children2[(iAnd << (8 - terminalBitCount)) & 255];
            h.d(node2);
            if (node2.getChildren() != null || node2.getTerminalBitCount() > terminalBitCount) {
                return;
            }
            sink.writeByte(node2.getSymbol());
            terminalBitCount -= node2.getTerminalBitCount();
            node = root;
        }
    }

    public final void encode(ByteString source, BufferedSink sink) throws IOException {
        h.g(source, "source");
        h.g(sink, "sink");
        int size = source.size();
        long j = 0;
        int i3 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            int iAnd = _UtilCommonKt.and(source.getByte(i10), 255);
            int i11 = CODES[iAnd];
            byte b10 = CODE_BIT_COUNTS[iAnd];
            j = (j << b10) | ((long) i11);
            i3 += b10;
            while (i3 >= 8) {
                i3 -= 8;
                sink.writeByte((int) (j >> i3));
            }
        }
        if (i3 > 0) {
            sink.writeByte((int) ((j << (8 - i3)) | (255 >>> i3)));
        }
    }

    public final int encodedLength(ByteString bytes) {
        h.g(bytes, "bytes");
        int size = bytes.size();
        long j = 0;
        for (int i3 = 0; i3 < size; i3++) {
            j += (long) CODE_BIT_COUNTS[_UtilCommonKt.and(bytes.getByte(i3), 255)];
        }
        return (int) ((j + ((long) 7)) >> 3);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006R\u001d\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lokhttp3/internal/http2/Huffman$Node;", "", "()V", "symbol", "", "bits", "(II)V", "children", "", "getChildren", "()[Lokhttp3/internal/http2/Huffman$Node;", "[Lokhttp3/internal/http2/Huffman$Node;", "getSymbol", "()I", "terminalBitCount", "getTerminalBitCount", "okhttp"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Node {
        private final Node[] children;
        private final int symbol;
        private final int terminalBitCount;

        public Node() {
            this.children = new Node[256];
            this.symbol = 0;
            this.terminalBitCount = 0;
        }

        public final Node[] getChildren() {
            return this.children;
        }

        public final int getSymbol() {
            return this.symbol;
        }

        public final int getTerminalBitCount() {
            return this.terminalBitCount;
        }

        public Node(int i3, int i10) {
            this.children = null;
            this.symbol = i3;
            int i11 = i10 & 7;
            this.terminalBitCount = i11 == 0 ? 8 : i11;
        }
    }
}
