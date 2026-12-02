package p000;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cs2 {

    /* JADX INFO: renamed from: a */
    public final int f5031a;

    /* JADX INFO: renamed from: b */
    public final int f5032b;

    /* JADX INFO: renamed from: c */
    public final long f5033c;

    /* JADX INFO: renamed from: d */
    public final byte[] f5034d;

    public cs2(long j, byte[] bArr, int i, int i2) {
        this.f5031a = i;
        this.f5032b = i2;
        this.f5033c = j;
        this.f5034d = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static cs2 m2091a(long j, ByteOrder byteOrder) {
        long[] jArr = {j};
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[gs2.f11711E[4]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putInt((int) jArr[0]);
        return new cs2(byteBufferWrap.array(), 4, 1);
    }

    /* JADX INFO: renamed from: b */
    public static cs2 m2092b(es2 es2Var, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[gs2.f11711E[5]]);
        byteBufferWrap.order(byteOrder);
        es2 es2Var2 = new es2[]{es2Var}[0];
        byteBufferWrap.putInt((int) es2Var2.f8329a);
        byteBufferWrap.putInt((int) es2Var2.f8330b);
        return new cs2(byteBufferWrap.array(), 5, 1);
    }

    /* JADX INFO: renamed from: c */
    public static cs2 m2093c(int i, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[gs2.f11711E[3]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putShort((short) new int[]{i}[0]);
        return new cs2(byteBufferWrap.array(), 3, 1);
    }

    /* JADX INFO: renamed from: d */
    public final double m2094d(ByteOrder byteOrder) throws Throwable {
        Object objM2097g = m2097g(byteOrder);
        if (objM2097g == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objM2097g instanceof String) {
            return Double.parseDouble((String) objM2097g);
        }
        if (objM2097g instanceof long[]) {
            long[] jArr = (long[]) objM2097g;
            if (jArr.length == 1) {
                return jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objM2097g instanceof int[]) {
            int[] iArr = (int[]) objM2097g;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objM2097g instanceof double[]) {
            double[] dArr = (double[]) objM2097g;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objM2097g instanceof es2[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        es2[] es2VarArr = (es2[]) objM2097g;
        if (es2VarArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        es2 es2Var = es2VarArr[0];
        return es2Var.f8329a / es2Var.f8330b;
    }

    /* JADX INFO: renamed from: e */
    public final int m2095e(ByteOrder byteOrder) {
        Object objM2097g = m2097g(byteOrder);
        if (objM2097g == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objM2097g instanceof String) {
            return Integer.parseInt((String) objM2097g);
        }
        if (objM2097g instanceof long[]) {
            long[] jArr = (long[]) objM2097g;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objM2097g instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objM2097g;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    /* JADX INFO: renamed from: f */
    public final String m2096f(ByteOrder byteOrder) throws Throwable {
        Object objM2097g = m2097g(byteOrder);
        if (objM2097g == null) {
            return null;
        }
        if (objM2097g instanceof String) {
            return (String) objM2097g;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (objM2097g instanceof long[]) {
            long[] jArr = (long[]) objM2097g;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objM2097g instanceof int[]) {
            int[] iArr = (int[]) objM2097g;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objM2097g instanceof double[]) {
            double[] dArr = (double[]) objM2097g;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(objM2097g instanceof es2[])) {
            return null;
        }
        es2[] es2VarArr = (es2[]) objM2097g;
        while (i < es2VarArr.length) {
            sb.append(es2VarArr[i].f8329a);
            sb.append('/');
            sb.append(es2VarArr[i].f8330b);
            i++;
            if (i != es2VarArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0105: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:262), block:B:72:0x0105 */
    /* JADX WARN: Type inference failed for: r13v14, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v15, types: [long[]] */
    /* JADX WARN: Type inference failed for: r13v16, types: [es2[]] */
    /* JADX WARN: Type inference failed for: r13v17, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v18, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v19, types: [es2[]] */
    /* JADX WARN: Type inference failed for: r13v20, types: [double[]] */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v22, types: [double[]] */
    /* JADX INFO: renamed from: g */
    public final Serializable m2097g(ByteOrder byteOrder) throws Throwable {
        bs2 bs2Var;
        InputStream inputStream;
        String str;
        byte b;
        ?? r13;
        byte[] bArr = this.f5034d;
        InputStream inputStream2 = null;
        try {
            try {
                bs2Var = new bs2(bArr);
                try {
                    bs2Var.f3195k = byteOrder;
                    int i = this.f5031a;
                    int length = 0;
                    int i2 = this.f5032b;
                    switch (i) {
                        case 1:
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                str = new String(bArr, gs2.f11720N);
                                try {
                                    bs2Var.close();
                                    return str;
                                } catch (IOException e) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                    return str;
                                }
                            }
                            String str2 = new String(new char[]{(char) (b + 48)});
                            try {
                                bs2Var.close();
                                return str2;
                            } catch (IOException e2) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                return str2;
                            }
                        case 2:
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            if (i2 >= gs2.f11712F.length) {
                                int i3 = 0;
                                while (true) {
                                    byte[] bArr2 = gs2.f11712F;
                                    if (i3 >= bArr2.length) {
                                        length = bArr2.length;
                                    } else if (bArr[i3] == bArr2[i3]) {
                                        i3++;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (length < i2) {
                                byte b2 = bArr[length];
                                if (b2 == 0) {
                                    str = sb.toString();
                                    bs2Var.close();
                                    return str;
                                }
                                if (b2 >= 32) {
                                    sb.append((char) b2);
                                } else {
                                    sb.append('?');
                                }
                                length++;
                            }
                            str = sb.toString();
                            bs2Var.close();
                            return str;
                        case 3:
                            r13 = new int[i2];
                            while (length < i2) {
                                r13[length] = bs2Var.readUnsignedShort();
                                length++;
                            }
                            try {
                                bs2Var.close();
                                return r13;
                            } catch (IOException e3) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                return r13;
                            }
                        case 4:
                            r13 = new long[i2];
                            while (length < i2) {
                                r13[length] = ((long) bs2Var.readInt()) & 4294967295L;
                                length++;
                            }
                            bs2Var.close();
                            return r13;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            r13 = new es2[i2];
                            while (length < i2) {
                                r13[length] = new es2(((long) bs2Var.readInt()) & 4294967295L, ((long) bs2Var.readInt()) & 4294967295L);
                                length++;
                            }
                            bs2Var.close();
                            return r13;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            r13 = new int[i2];
                            while (length < i2) {
                                r13[length] = bs2Var.readShort();
                                length++;
                            }
                            bs2Var.close();
                            return r13;
                        case 9:
                            r13 = new int[i2];
                            while (length < i2) {
                                r13[length] = bs2Var.readInt();
                                length++;
                            }
                            bs2Var.close();
                            return r13;
                        case 10:
                            r13 = new es2[i2];
                            while (length < i2) {
                                r13[length] = new es2(bs2Var.readInt(), bs2Var.readInt());
                                length++;
                            }
                            bs2Var.close();
                            return r13;
                        case 11:
                            r13 = new double[i2];
                            while (length < i2) {
                                r13[length] = bs2Var.readFloat();
                                length++;
                            }
                            bs2Var.close();
                            return r13;
                        case 12:
                            r13 = new double[i2];
                            while (length < i2) {
                                r13[length] = bs2Var.readDouble();
                                length++;
                            }
                            bs2Var.close();
                            return r13;
                        default:
                            try {
                                bs2Var.close();
                                return null;
                            } catch (IOException e4) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                return null;
                            }
                    }
                } catch (IOException e5) {
                    e = e5;
                    Log.w("ExifInterface", "IOException occurred during reading a value", e);
                    if (bs2Var != null) {
                        try {
                            bs2Var.close();
                        } catch (IOException e6) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                        }
                    }
                    return null;
                }
            } catch (IOException e7) {
                e = e7;
                bs2Var = null;
            } catch (Throwable th) {
                th = th;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e8) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e8);
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream2 = inputStream;
            if (inputStream2 != null) {
                inputStream2.close();
            }
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(gs2.f11710D[this.f5031a]);
        sb.append(", data length:");
        return tc5.m10171n(sb, this.f5034d.length, ")");
    }

    public cs2(byte[] bArr, int i, int i2) {
        this(-1L, bArr, i, i2);
    }
}
