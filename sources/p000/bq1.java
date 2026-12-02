package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bq1 {

    /* JADX INFO: renamed from: a */
    public static final long f3117a = jo7.m5801h(4279505940L);

    /* JADX INFO: renamed from: b */
    public static final long f3118b = jo7.m5801h(4287466893L);

    /* JADX INFO: renamed from: c */
    public static final List f3119c = zl5.m13004D(new pe8(jo7.m5801h(4280756007L), 4539628425446424576L, 0.85f, 1.2f, 0.4f));

    /* JADX INFO: renamed from: a */
    public static final void m1246a(final String str, final y73 y73Var, final String str2, final y73 y73Var2, final byte[] bArr, final boolean z, final w73 w73Var, final boolean z2, final boolean z3, final String str3, final w73 w73Var2, final w73 w73Var3, final boolean z4, final boolean z5, final w73 w73Var4, k93 k93Var, final int i, final int i2) {
        int i3;
        bz0 bz0Var;
        int i4;
        Object obj;
        str.getClass();
        y73Var.getClass();
        str2.getClass();
        y73Var2.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var.m6067d0(1803205563);
        int i5 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 32 : 16) | (k93Var.m6070f(str2) ? 256 : 128) | (k93Var.m6074h(y73Var2) ? 2048 : 1024) | (k93Var.m6074h(bArr) ? 16384 : 8192) | (k93Var.m6072g(z) ? 131072 : 65536) | (k93Var.m6074h(w73Var) ? 1048576 : 524288) | (k93Var.m6072g(z2) ? 8388608 : 4194304) | (k93Var.m6072g(z3) ? 67108864 : 33554432) | (k93Var.m6070f(str3) ? 536870912 : 268435456);
        if ((i2 & 6) == 0) {
            i3 = (k93Var.m6074h(w73Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= k93Var.m6074h(w73Var3) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= k93Var.m6072g(z4) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= k93Var.m6072g(z5) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= k93Var.m6074h(w73Var4) ? 16384 : 8192;
        }
        if (k93Var.m6053T(i5 & 1, ((i5 & 306783379) == 306783378 && (i3 & 9363) == 9362) ? false : true)) {
            ef5 ef5VarM4851u = i15.m4851u(Boolean.valueOf(z3 && !z5), k93Var);
            boolean zM6070f = k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q = k93Var.m6051Q();
            Object obj2 = ti1.f33974a;
            if (zM6070f || objM6051Q == obj2) {
                objM6051Q = new C0864x9(ef5VarM4851u, (byte) 26);
                k93Var.m6083l0(objM6051Q);
            }
            c98 c98VarM4224C = gp4.m4224C((y73) objM6051Q, k93Var, 6, 0);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            ef5 ef5VarM4851u2 = i15.m4851u(w73Var4, k93Var);
            Boolean boolValueOf = Boolean.valueOf(z5);
            boolean zM6070f2 = ((i3 & 7168) == 2048) | k93Var.m6070f(bz0VarM5341K) | k93Var.m6070f(ef5VarM4851u2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == obj2) {
                int i6 = i3;
                bz0Var = bz0VarM5341K;
                i4 = i6;
                obj = obj2;
                Object c0162ea = new C0162ea(z5, bz0Var, ef5VarM4851u2, null, (byte) 2);
                k93Var.m6083l0(c0162ea);
                objM6051Q2 = c0162ea;
            } else {
                i4 = i3;
                bz0Var = bz0VarM5341K;
                obj = obj2;
            }
            ni0.m7556k((m83) objM6051Q2, k93Var, boolValueOf);
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == obj) {
                objM6051Q3 = new qz2();
                k93Var.m6083l0(objM6051Q3);
            }
            qz2 qz2Var = (qz2) objM6051Q3;
            kz2 kz2Var = (kz2) k93Var.m6078j(oj1.f25526i);
            boolean z6 = (z3 || z5 || bz0Var.m1382b()) ? false : true;
            boolean z7 = z2 && z6 && !nl8.m7654p0(str);
            mt7 mt7VarM8137c = ot7.m8137c(34.0f, 34.0f, 12);
            bz0 bz0Var2 = bz0Var;
            long jM1005c = bc1.m1005c(0.72f, bc1.f2448b);
            boolean zM6072g = k93Var.m6072g(z6);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6072g || objM6051Q4 == obj) {
                objM6051Q4 = new yp1((byte) 0, z6);
                k93Var.m6083l0(objM6051Q4);
            }
            iz1.m5362i(w73Var2, c98VarM4224C, bz0Var2, null, (w73) objM6051Q4, 0.0f, false, mt7VarM8137c, f3117a, 0L, jM1005c, null, new qh1((byte) 14), null, e72.m2831y(672569551, new zp1(z4, str, y73Var, qz2Var, kz2Var, str2, y73Var2, str3, z7, z3, w73Var3, z6, w73Var, bArr, z, (byte) 0), k93Var), k93Var, (i4 & 14) | 100663296, 197040, 18024);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(str, y73Var, str2, y73Var2, bArr, z, w73Var, z2, z3, str3, w73Var2, w73Var3, z4, z5, w73Var4, i, i2) { // from class: aq1

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f1455i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ y73 f1456j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ String f1457k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ y73 f1458l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ byte[] f1459m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ boolean f1460n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ w73 f1461o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ boolean f1462p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ boolean f1463q;

                /* JADX INFO: renamed from: r */
                public final /* synthetic */ String f1464r;

                /* JADX INFO: renamed from: s */
                public final /* synthetic */ w73 f1465s;

                /* JADX INFO: renamed from: t */
                public final /* synthetic */ w73 f1466t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ boolean f1467u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ boolean f1468v;

                /* JADX INFO: renamed from: w */
                public final /* synthetic */ w73 f1469w;

                /* JADX INFO: renamed from: x */
                public final /* synthetic */ int f1470x;

                {
                    this.f1470x = i2;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iM4828F = i15.m4828F(1);
                    int iM4828F2 = i15.m4828F(this.f1470x);
                    bq1.m1246a(this.f1455i, this.f1456j, this.f1457k, this.f1458l, this.f1459m, this.f1460n, this.f1461o, this.f1462p, this.f1463q, this.f1464r, this.f1465s, this.f1466t, this.f1467u, this.f1468v, this.f1469w, (k93) obj3, iM4828F, iM4828F2);
                    return dc9.f5870a;
                }
            };
        }
    }
}
