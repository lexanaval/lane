package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class il3 {

    /* JADX INFO: renamed from: a */
    public static final k41 f14731a;

    /* JADX INFO: renamed from: b */
    public static final String[] f14732b;

    /* JADX INFO: renamed from: c */
    public static final String[] f14733c;

    /* JADX INFO: renamed from: d */
    public static final String[] f14734d;

    static {
        String[] strArr;
        k41 k41Var = k41.f17258l;
        f14731a = C0769up.m10779s("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f14732b = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f14733c = new String[64];
        String[] strArr2 = new String[256];
        for (int i = 0; i < 256; i++) {
            String binaryString = Integer.toBinaryString(i);
            binaryString.getClass();
            String strReplace = wx9.m11718d("%8s", binaryString).replace(' ', '0');
            strReplace.getClass();
            strArr2[i] = strReplace;
        }
        f14734d = strArr2;
        String[] strArr3 = f14733c;
        strArr3[0] = "";
        strArr3[1] = "END_STREAM";
        int[] iArr = {1};
        strArr3[8] = "PADDED";
        int i2 = iArr[0];
        strArr3[i2 | 8] = ov6.m8187o(new StringBuilder(), strArr3[i2], "|PADDED");
        strArr3[4] = "END_HEADERS";
        strArr3[32] = "PRIORITY";
        strArr3[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        int i3 = 0;
        while (true) {
            strArr = f14733c;
            if (i3 >= 3) {
                break;
            }
            int i4 = iArr2[i3];
            int i5 = iArr[0];
            int i6 = i5 | i4;
            strArr[i6] = strArr[i5] + '|' + strArr[i4];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr[i5]);
            sb.append('|');
            strArr[i6 | 8] = ov6.m8187o(sb, strArr[i4], "|PADDED");
            i3++;
        }
        int length = strArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            String[] strArr4 = f14733c;
            if (strArr4[i7] == null) {
                strArr4[i7] = f14734d[i7];
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m5138a(int i) {
        String[] strArr = f14732b;
        return i < strArr.length ? strArr[i] : wx9.m11718d("0x%02x", Integer.valueOf(i));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0055  */
    /* JADX INFO: renamed from: b */
    public static String m5139b(boolean z, int i, int i2, int i3, int i4) {
        String strM10759W;
        String str;
        String strM5138a = m5138a(i3);
        if (i4 == 0) {
            strM10759W = "";
        } else {
            String[] strArr = f14734d;
            if (i3 == 2 || i3 == 3) {
                strM10759W = strArr[i4];
            } else if (i3 == 4 || i3 == 6) {
                strM10759W = i4 == 1 ? "ACK" : strArr[i4];
            } else if (i3 == 7 || i3 == 8) {
                strM10759W = strArr[i4];
            } else {
                String[] strArr2 = f14733c;
                if (i4 < strArr2.length) {
                    str = strArr2[i4];
                    str.getClass();
                } else {
                    str = strArr[i4];
                }
                if (i3 != 5 || (i4 & 4) == 0) {
                    strM10759W = (i3 != 0 || (i4 & 32) == 0) ? str : ul8.m10759W(str, "PRIORITY", "COMPRESSED");
                } else {
                    strM10759W = ul8.m10759W(str, "HEADERS", "PUSH_PROMISE");
                }
            }
        }
        return wx9.m11718d("%s 0x%08x %5d %-13s %s", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), strM5138a, strM10759W);
    }

    /* JADX INFO: renamed from: c */
    public static String m5140c(int i, int i2, long j, boolean z) {
        return wx9.m11718d("%s 0x%08x %5d %-13s %d", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), m5138a(8), Long.valueOf(j));
    }
}
