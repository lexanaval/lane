package p000;

/* JADX INFO: renamed from: qk */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0615qk {

    /* JADX INFO: renamed from: a */
    public static final float f28911a = (25.0f * 2.0f) / 2.4142137f;

    /* JADX INFO: renamed from: a */
    public static final void m8738a(yq5 yq5Var, ob5 ob5Var, long j, k93 k93Var, int i, int i2) {
        k93Var.m6067d0(1776202187);
        int i3 = (k93Var.m6070f(yq5Var) ? 4 : 2) | i | (k93Var.m6070f(ob5Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && k93Var.m6068e(j)) ? 256 : 128;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            } else if ((i2 & 4) != 0) {
                i3 &= -897;
                j = 9205357640488583168L;
            }
            k93Var.m6091q();
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objM6051Q = k93Var.m6051Q();
            if (z || objM6051Q == ti1.f33974a) {
                objM6051Q = new m41(yq5Var, (byte) 12);
                k93Var.m6083l0(objM6051Q);
            }
            ds7.m2488g(yq5Var, fv7.f10106k, e72.m2831y(-1653527038, new C0430lk(j, e38.m2744b(ob5Var, false, (y73) objM6051Q)), k93Var), k93Var, i4 | 432);
        } else {
            k93Var.m6056W();
        }
        long j2 = j;
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0467mk(yq5Var, ob5Var, j2, i, i2, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8739b(int i, int i2, k93 k93Var, ob5 ob5Var) {
        int i3;
        k93Var.m6067d0(694251107);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        }
        byte b = 0;
        if (k93Var.m6053T(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                ob5Var = lb5.f19503i;
            }
            xo4.m12268c(k93Var, ld0.m6765r(ob8.m7971o(ob5Var, f28911a, 25.0f), new C0541ok(b, ((fx8) k93Var.m6078j(gx8.f11915a)).f10202a)));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0504nk(i, i2, ob5Var);
        }
    }
}
