package p000;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class i41 implements Iterable, Serializable {

    /* JADX INFO: renamed from: k */
    public static final i41 f13703k = new i41(i14.f13606b);

    /* JADX INFO: renamed from: l */
    public static final h41 f13704l;

    /* JADX INFO: renamed from: i */
    public int f13705i = 0;

    /* JADX INFO: renamed from: j */
    public final byte[] f13706j;

    static {
        f13704l = AbstractC0908yg.m12635a() ? new C0958zt((byte) 4) : new C0431ll((byte) 4);
    }

    public i41(byte[] bArr) {
        bArr.getClass();
        this.f13706j = bArr;
    }

    /* JADX INFO: renamed from: b */
    public static int m4867b(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            fr2.m3616o(tc5.m10168k(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            fr2.m3616o(tc5.m10167j(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        fr2.m3616o(tc5.m10167j(i2, i3, "End index: ", " >= "));
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static i41 m4868c(byte[] bArr, int i, int i2) {
        m4867b(i, i + i2, bArr.length);
        return new i41(f13704l.mo4379c(bArr, i, i2));
    }

    /* JADX INFO: renamed from: a */
    public byte mo3921a(int i) {
        return this.f13706j[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i41) || size() != ((i41) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof i41)) {
            return obj.equals(this);
        }
        i41 i41Var = (i41) obj;
        int i = this.f13705i;
        int i2 = i41Var.f13705i;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > i41Var.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > i41Var.size()) {
            StringBuilder sbM10175r = tc5.m10175r(size, "Ran off end of other: 0, ", ", ");
            sbM10175r.append(i41Var.size());
            throw new IllegalArgumentException(sbM10175r.toString());
        }
        byte[] bArr = i41Var.f13706j;
        int iMo3923g = mo3923g() + size;
        int iMo3923g2 = mo3923g();
        int iMo3923g3 = i41Var.mo3923g();
        while (iMo3923g2 < iMo3923g) {
            if (this.f13706j[iMo3923g2] != bArr[iMo3923g3]) {
                return false;
            }
            iMo3923g2++;
            iMo3923g3++;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public void mo3922f(int i, byte[] bArr) {
        System.arraycopy(this.f13706j, 0, bArr, 0, i);
    }

    /* JADX INFO: renamed from: g */
    public int mo3923g() {
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public byte mo3924h(int i) {
        return this.f13706j[i];
    }

    public final int hashCode() {
        int i = this.f13705i;
        if (i != 0) {
            return i;
        }
        int size = size();
        int iMo3923g = mo3923g();
        int i2 = size;
        for (int i3 = iMo3923g; i3 < iMo3923g + size; i3++) {
            i2 = (i2 * 31) + this.f13706j[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.f13705i = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new f41(this);
    }

    public int size() {
        return this.f13706j.length;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = y95.m12547z(this);
        } else {
            int iM4867b = m4867b(0, 47, size());
            strConcat = y95.m12547z(iM4867b == 0 ? f13703k : new g41(this.f13706j, mo3923g(), iM4867b)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return ov6.m8187o(sb, strConcat, "\">");
    }
}
