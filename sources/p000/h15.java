package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h15 {

    /* JADX INFO: renamed from: a */
    public static final we2 f12043a;

    static {
        new rp8(new xr4((byte) 20));
        f12043a = new we2(new xr4((byte) 21), (byte) 1);
    }

    /* JADX INFO: renamed from: a */
    public static final void m4355a(nc1 nc1Var, o78 o78Var, fa9 fa9Var, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        oc5 oc5Var = oc5.f25210a;
        k93Var.m6067d0(904511636);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(nc1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(oc5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(o78Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6070f(fa9Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 16384 : 8192;
        }
        byte b = 0;
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
            }
            k93Var.m6091q();
            e15 e15Var = new e15(nc1Var, fa9Var, o78Var);
            sr7 sr7VarM8924a = qr7.m8924a(7, 0.0f);
            long j = nc1Var.f23585a;
            boolean zM6068e = k93Var.m6068e(j);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6068e || objM6051Q == ti1.f33974a) {
                objM6051Q = new fx8(j, bc1.m1005c(0.4f, j));
                k93Var.m6083l0(objM6051Q);
            }
            yb4.m12573c(new fb7[]{f12043a.mo1659a(e15Var), kx3.f18693a.mo1659a(sr7VarM8924a), gx8.f11915a.mo1659a((fx8) objM6051Q)}, e72.m2831y(-1750539308, new g15(fa9Var, bh1Var, b), k93Var), k93Var, 56);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0278hf(nc1Var, o78Var, fa9Var, bh1Var, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m4356b(nc1 nc1Var, o78 o78Var, fa9 fa9Var, bh1 bh1Var, k93 k93Var, final int i, final int i2) {
        int i3;
        k93 k93Var2;
        final bh1 bh1Var2;
        final fa9 fa9Var2;
        final o78 o78Var2;
        final nc1 nc1Var2;
        k93Var.m6067d0(-449719819);
        if ((i & 6) == 0) {
            i3 = (((i2 & 1) == 0 && k93Var.m6070f(nc1Var)) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i3 | 144;
        if (k93Var.m6053T(i4 & 1, (i4 & 1171) != 1170)) {
            k93Var.m6058Y();
            int i5 = i & 1;
            we2 we2Var = f12043a;
            if (i5 == 0 || k93Var.m6036B()) {
                if ((i2 & 1) != 0) {
                    nc1Var = ((e15) k93Var.m6078j(we2Var)).f7018a;
                    i4 &= -15;
                }
                o78Var = ((e15) k93Var.m6078j(we2Var)).f7020c;
                fa9Var = ((e15) k93Var.m6078j(we2Var)).f7019b;
            } else {
                k93Var.m6056W();
                if ((i2 & 1) != 0) {
                    i4 &= -15;
                }
            }
            int i6 = i4 & (-1009);
            nc1 nc1Var3 = nc1Var;
            o78 o78Var3 = o78Var;
            fa9 fa9Var3 = fa9Var;
            k93Var.m6091q();
            ((e15) k93Var.m6078j(we2Var)).getClass();
            oc5 oc5Var = oc5.f25210a;
            k93Var2 = k93Var;
            m4355a(nc1Var3, o78Var3, fa9Var3, bh1Var, k93Var2, (i6 & 14) | 24576);
            bh1Var2 = bh1Var;
            nc1Var2 = nc1Var3;
            o78Var2 = o78Var3;
            fa9Var2 = fa9Var3;
        } else {
            k93Var2 = k93Var;
            bh1Var2 = bh1Var;
            k93Var2.m6056W();
            fa9Var2 = fa9Var;
            o78Var2 = o78Var;
            nc1Var2 = nc1Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: f15
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    h15.m4356b(nc1Var2, o78Var2, fa9Var2, bh1Var2, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }
}
