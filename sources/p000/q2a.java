package p000;

import java.io.ByteArrayInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class q2a implements Iterable, Serializable {

    /* JADX INFO: renamed from: k */
    public static final q2a f28277k = new q2a(t2a.f33292a);

    /* JADX INFO: renamed from: i */
    public int f28278i = 0;

    /* JADX INFO: renamed from: j */
    public final byte[] f28279j;

    static {
        int i = o2a.f24751a;
    }

    public q2a(byte[] bArr) {
        bArr.getClass();
        this.f28279j = bArr;
    }

    /* JADX INFO: renamed from: i */
    public static int m8632i(int i, int i2, int i3) {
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

    /* JADX INFO: renamed from: j */
    public static q2a m8633j(int i, byte[] bArr) {
        m8632i(0, i, bArr.length);
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return new q2a(bArr2);
    }

    /* JADX INFO: renamed from: a */
    public byte mo8294a(int i) {
        return this.f28279j[i];
    }

    /* JADX INFO: renamed from: b */
    public byte mo8295b(int i) {
        return this.f28279j[i];
    }

    /* JADX INFO: renamed from: c */
    public int mo8296c() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof q2a) && mo8297f() == ((q2a) obj).mo8297f()) {
            if (mo8297f() == 0) {
                return true;
            }
            if (!(obj instanceof q2a)) {
                return obj.equals(this);
            }
            q2a q2aVar = (q2a) obj;
            int i = this.f28278i;
            int i2 = q2aVar.f28278i;
            if (i == 0 || i2 == 0 || i == i2) {
                int iMo8297f = mo8297f();
                if (iMo8297f > q2aVar.mo8297f()) {
                    throw new IllegalArgumentException("Length too large: " + iMo8297f + mo8297f());
                }
                if (iMo8297f > q2aVar.mo8297f()) {
                    fr2.m3618q(tc5.m10167j(iMo8297f, q2aVar.mo8297f(), "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = q2aVar.f28279j;
                int iMo8296c = mo8296c() + iMo8297f;
                int iMo8296c2 = mo8296c();
                int iMo8296c3 = q2aVar.mo8296c();
                while (iMo8296c2 < iMo8296c) {
                    if (this.f28279j[iMo8296c2] == bArr[iMo8296c3]) {
                        iMo8296c2++;
                        iMo8296c3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int mo8297f() {
        return this.f28279j.length;
    }

    /* JADX INFO: renamed from: g */
    public void mo8298g(int i, byte[] bArr) {
        System.arraycopy(this.f28279j, 0, bArr, 0, i);
    }

    /* JADX INFO: renamed from: h */
    public final ByteArrayInputStream m8634h() {
        return new ByteArrayInputStream(this.f28279j, mo8296c(), mo8297f());
    }

    public final int hashCode() {
        int i = this.f28278i;
        if (i != 0) {
            return i;
        }
        int iMo8297f = mo8297f();
        int iMo8296c = mo8296c();
        byte[] bArr = t2a.f33292a;
        int i2 = iMo8297f;
        for (int i3 = iMo8296c; i3 < iMo8296c + iMo8297f; i3++) {
            i2 = (i2 * 31) + this.f28279j[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.f28278i = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new f41(this);
    }

    /* JADX INFO: renamed from: k */
    public final byte[] m8635k() {
        int iMo8297f = mo8297f();
        if (iMo8297f == 0) {
            return t2a.f33292a;
        }
        byte[] bArr = new byte[iMo8297f];
        mo8298g(iMo8297f, bArr);
        return bArr;
    }

    public final String toString() {
        q2a p2aVar;
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iMo8297f = mo8297f();
        if (mo8297f() <= 50) {
            strConcat = sd5.m9727M(this);
        } else {
            int iM8632i = m8632i(0, 47, mo8297f());
            if (iM8632i == 0) {
                p2aVar = f28277k;
            } else {
                p2aVar = new p2a(this.f28279j, mo8296c(), iM8632i);
            }
            strConcat = sd5.m9727M(p2aVar).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(iMo8297f);
        sb.append(" contents=\"");
        return ov6.m8187o(sb, strConcat, "\">");
    }
}
