package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class de9 {

    /* JADX INFO: renamed from: a */
    public static final long f6023a = jo7.m5801h(4279571733L);

    /* JADX INFO: renamed from: b */
    public static final long f6024b = bc1.m1005c(0.1f, bc1.f2451e);

    /* JADX INFO: renamed from: c */
    public static final long f6025c = jo7.m5801h(4287795858L);

    /* JADX INFO: renamed from: d */
    public static final List f6026d = zl5.m13004D(new pe8(jo7.m5801h(4282729797L), 4542510730733997261L, 0.88f, 0.85f, 0.25f));

    /* JADX INFO: renamed from: a */
    public static final void m2377a(int i, w73 w73Var, k93 k93Var, pr3 pr3Var, String str) {
        k93 k93Var2 = k93Var;
        String str2 = str;
        k93Var2.m6067d0(1749990394);
        int i2 = i | (k93Var2.m6070f(str2) ? 4 : 2) | (k93Var.m6070f(pr3Var) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128);
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            boolean z = w73Var != null;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 70.0f);
            tr7 tr7Var = new tr7(0);
            boolean z2 = (i2 & 896) == 256;
            Object objM6051Q = k93Var2.m6051Q();
            if (z2 || objM6051Q == ti1.f33974a) {
                objM6051Q = new e97(w73Var, (byte) 8);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7531R = ni0.m7531R(qp4.m8834C(ob5VarM7964h, 0.0f, z, null, tr7Var, (w73) objM6051Q, 5), 17.0f, 0.0f, 2);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            long j = bc1.f2451e;
            lq3.m6935a(pr3Var, null, ob8.m7970n(lb5Var, 20.0f), j, k93Var2, ((i2 >> 3) & 14) | 3504, 0);
            xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 14.0f));
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            pw8.m8565b(str, new if4(1.0f, true), j, qu4.m8959o(14), null, p13.f26602n, q03VarM1997D, 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, (i2 & 14) | 1597824, 24960, 241448);
            str2 = str;
            k93Var2 = k93Var;
            lq3.m6935a(dz0.m2642W(), null, ob8.m7970n(lb5Var, 20.0f), j, k93Var2, 3504, 0);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new b57(str2, pr3Var, w73Var, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m2378b(s97 s97Var, w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, w73 w73Var5, ng0 ng0Var, k93 k93Var, int i) {
        int i2;
        w73 w73Var6;
        w73 w73Var7;
        w73 w73Var8;
        w73 w73Var9;
        w73 w73Var10;
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var.m6067d0(1382432463);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(s97Var) : k93Var.m6074h(s97Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            w73Var6 = w73Var;
            i2 |= k93Var.m6074h(w73Var6) ? 32 : 16;
        } else {
            w73Var6 = w73Var;
        }
        if ((i & 384) == 0) {
            w73Var7 = w73Var2;
            i2 |= k93Var.m6074h(w73Var7) ? 256 : 128;
        } else {
            w73Var7 = w73Var2;
        }
        if ((i & 3072) == 0) {
            w73Var8 = w73Var3;
            i2 |= k93Var.m6074h(w73Var8) ? 2048 : 1024;
        } else {
            w73Var8 = w73Var3;
        }
        if ((i & 24576) == 0) {
            w73Var9 = w73Var4;
            i2 |= k93Var.m6074h(w73Var9) ? 16384 : 8192;
        } else {
            w73Var9 = w73Var4;
        }
        if ((196608 & i) == 0) {
            w73Var10 = w73Var5;
            i2 |= k93Var.m6074h(w73Var10) ? 131072 : 65536;
        } else {
            w73Var10 = w73Var5;
        }
        if ((1572864 & i) == 0) {
            i2 |= (2097152 & i) == 0 ? k93Var.m6070f(ng0Var) : k93Var.m6074h(ng0Var) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (599187 & i3) != 599186)) {
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, ot7.m8137c(34.0f, 34.0f, 12), f6023a, 0L, bc1.m1005c(0.72f, bc1.f2448b), null, new me8((byte) 14), null, e72.m2831y(2130628155, new ce9(s97Var, bz0VarM5341K, w73Var6, w73Var7, w73Var8, ng0Var, w73Var9, w73Var10, (byte) 0), k93Var), k93Var, ((i3 >> 3) & 14) | 100663296, 197040, 18040);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new yg1(s97Var, w73Var, w73Var2, w73Var3, w73Var4, w73Var5, ng0Var, i, (byte) 5);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m2379c(bz0 bz0Var, w73 w73Var, w73 w73Var2) {
        bz0Var.m1383c(true, new C0311ib(w73Var, w73Var2, (byte) 14));
    }
}
