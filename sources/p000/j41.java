package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j41 implements Comparable {

    /* JADX INFO: renamed from: k */
    public static final j41 f15673k = new j41(new byte[0]);

    /* JADX INFO: renamed from: l */
    public static final char[] f15674l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: i */
    public final byte[] f15675i;

    /* JADX INFO: renamed from: j */
    public int f15676j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j41(byte[] bArr, int i, int i2) {
        this(r00.m9120y(bArr, i, i2));
        bArr.getClass();
    }

    /* JADX INFO: renamed from: a */
    public final byte m5504a(int i) {
        byte[] bArr = this.f15675i;
        if (i >= 0 && i < bArr.length) {
            return bArr[i];
        }
        StringBuilder sbM10175r = tc5.m10175r(i, "index (", ") is out of byte string bounds: [0..");
        sbM10175r.append(bArr.length);
        sbM10175r.append(')');
        throw new IndexOutOfBoundsException(sbM10175r.toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        j41 j41Var = (j41) obj;
        j41Var.getClass();
        byte[] bArr = j41Var.f15675i;
        if (j41Var == this) {
            return 0;
        }
        byte[] bArr2 = this.f15675i;
        int iMin = Math.min(bArr2.length, bArr.length);
        for (int i = 0; i < iMin; i++) {
            int iM12820t = z14.m12820t(bArr2[i] & 255, bArr[i] & 255);
            if (iM12820t != 0) {
                return iM12820t;
            }
        }
        return z14.m12820t(bArr2.length, bArr.length);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || j41.class != obj.getClass()) {
            return false;
        }
        j41 j41Var = (j41) obj;
        byte[] bArr = j41Var.f15675i;
        int length = bArr.length;
        byte[] bArr2 = this.f15675i;
        if (length != bArr2.length) {
            return false;
        }
        int i2 = j41Var.f15676j;
        if (i2 == 0 || (i = this.f15676j) == 0 || i2 == i) {
            return Arrays.equals(bArr2, bArr);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f15676j;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f15675i);
        this.f15676j = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        byte[] bArr = this.f15675i;
        if (bArr.length == 0) {
            return "ByteString(size=0)";
        }
        String strValueOf = String.valueOf(bArr.length);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 22 + (bArr.length << 1));
        sb.append("ByteString(size=");
        sb.append(strValueOf);
        sb.append(" hex=");
        for (byte b : bArr) {
            char[] cArr = f15674l;
            sb.append(cArr[(b >>> 4) & 15]);
            sb.append(cArr[b & 15]);
        }
        sb.append(')');
        return sb.toString();
    }

    public j41(byte[] bArr) {
        this.f15675i = bArr;
    }
}
