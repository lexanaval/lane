package p000;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zk3 {

    /* JADX INFO: renamed from: c */
    public final ue7 f43496c;

    /* JADX INFO: renamed from: f */
    public int f43499f;

    /* JADX INFO: renamed from: g */
    public int f43500g;

    /* JADX INFO: renamed from: a */
    public int f43494a = 4096;

    /* JADX INFO: renamed from: b */
    public final ArrayList f43495b = new ArrayList();

    /* JADX INFO: renamed from: d */
    public te3[] f43497d = new te3[8];

    /* JADX INFO: renamed from: e */
    public int f43498e = 7;

    public zk3(rl3 rl3Var) {
        this.f43496c = new ue7(rl3Var);
    }

    /* JADX INFO: renamed from: a */
    public final int m12986a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.f43497d.length;
            while (true) {
                length--;
                i2 = this.f43498e;
                if (length < i2 || i <= 0) {
                    break;
                }
                te3 te3Var = this.f43497d[length];
                te3Var.getClass();
                int i4 = te3Var.f33810c;
                i -= i4;
                this.f43500g -= i4;
                this.f43499f--;
                i3++;
            }
            te3[] te3VarArr = this.f43497d;
            int i5 = i2 + 1;
            System.arraycopy(te3VarArr, i5, te3VarArr, i5 + i3, this.f43499f);
            this.f43498e += i3;
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public final k41 m12987b(int i) throws IOException {
        if (i >= 0) {
            te3[] te3VarArr = bl3.f2909a;
            if (i <= te3VarArr.length - 1) {
                return te3VarArr[i].f33808a;
            }
        }
        int length = this.f43498e + 1 + (i - bl3.f2909a.length);
        if (length >= 0) {
            te3[] te3VarArr2 = this.f43497d;
            if (length < te3VarArr2.length) {
                te3 te3Var = te3VarArr2[length];
                te3Var.getClass();
                return te3Var.f33808a;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    /* JADX INFO: renamed from: c */
    public final void m12988c(te3 te3Var) {
        this.f43495b.add(te3Var);
        int i = te3Var.f33810c;
        int i2 = this.f43494a;
        if (i > i2) {
            te3[] te3VarArr = this.f43497d;
            r00.m9052D(0, te3VarArr.length, null, te3VarArr);
            this.f43498e = this.f43497d.length - 1;
            this.f43499f = 0;
            this.f43500g = 0;
            return;
        }
        m12986a((this.f43500g + i) - i2);
        int i3 = this.f43499f + 1;
        te3[] te3VarArr2 = this.f43497d;
        if (i3 > te3VarArr2.length) {
            te3[] te3VarArr3 = new te3[te3VarArr2.length << 1];
            System.arraycopy(te3VarArr2, 0, te3VarArr3, te3VarArr2.length, te3VarArr2.length);
            this.f43498e = this.f43497d.length - 1;
            this.f43497d = te3VarArr3;
            te3VarArr2 = te3VarArr3;
        }
        int i4 = this.f43498e;
        this.f43498e = i4 - 1;
        te3VarArr2[i4] = te3Var;
        this.f43499f++;
        this.f43500g += i;
    }

    /* JADX INFO: renamed from: d */
    public final k41 m12989d() {
        ue7 ue7Var = this.f43496c;
        byte b = ue7Var.readByte();
        byte[] bArr = ux9.f36267a;
        int i = b & 255;
        int i2 = 0;
        boolean z = (b & 128) == 128;
        long jM12990e = m12990e(i, 127);
        if (!z) {
            return ue7Var.m10702g(jM12990e);
        }
        s01 s01Var = new s01();
        op3 op3Var = pp3.f27630c;
        op3 op3Var2 = op3Var;
        int i3 = 0;
        for (long j = 0; j < jM12990e; j++) {
            byte b2 = ue7Var.readByte();
            byte[] bArr2 = ux9.f36267a;
            i2 = (i2 << 8) | (b2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                op3[] op3VarArr = (op3[]) op3Var2.f26041k;
                op3VarArr.getClass();
                op3Var2 = op3VarArr[(i2 >>> (i3 - 8)) & 255];
                op3Var2.getClass();
                if (((op3[]) op3Var2.f26041k) == null) {
                    s01Var.m9466Z(op3Var2.f26039i);
                    i3 -= op3Var2.f26040j;
                    op3Var2 = op3Var;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            op3[] op3VarArr2 = (op3[]) op3Var2.f26041k;
            op3VarArr2.getClass();
            op3 op3Var3 = op3VarArr2[(i2 << (8 - i3)) & 255];
            op3Var3.getClass();
            int i4 = op3Var3.f26040j;
            if (((op3[]) op3Var3.f26041k) != null || i4 > i3) {
                break;
            }
            s01Var.m9466Z(op3Var3.f26039i);
            i3 -= i4;
            op3Var2 = op3Var;
        }
        return s01Var.m9481u(s01Var.f31374j);
    }

    /* JADX INFO: renamed from: e */
    public final int m12990e(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            byte b = this.f43496c.readByte();
            byte[] bArr = ux9.f36267a;
            int i5 = b & 255;
            if ((b & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (b & 127) << i4;
            i4 += 7;
        }
    }
}
