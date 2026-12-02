package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rj4 {

    /* JADX INFO: renamed from: a */
    public static final rp8 f30644a = new rp8(new dc4(11));

    /* JADX INFO: renamed from: a */
    public static final void m9297a(ob5 ob5Var, v80 v80Var, y80 y80Var, long j, k93 k93Var, int i) {
        int i2;
        y80 y80Var2;
        v80 v80Var2;
        Object ty0Var;
        long j2;
        ob5Var.getClass();
        v80Var.getClass();
        k93Var.m6067d0(-341035395);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var.m6070f(v80Var) : k93Var.m6074h(v80Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(y80Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6068e(j) ? 2048 : 1024;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = new ao4[1];
                k93Var.m6083l0(objM6051Q);
            }
            ao4[] ao4VarArr = (ao4[]) objM6051Q;
            boolean zM6074h = k93Var.m6074h(ao4VarArr);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == obj) {
                objM6051Q2 = new mi3((Object) ao4VarArr, (byte) 24);
                k93Var.m6083l0(objM6051Q2);
            }
            y73 y73Var = (y73) objM6051Q2;
            int i4 = i3 & 112;
            int i5 = i3 & 896;
            int i6 = i3 & 7168;
            boolean zM6074h2 = (i4 == 32 || ((i3 & 64) != 0 && k93Var.m6074h(v80Var))) | k93Var.m6074h(ao4VarArr) | (i5 == 256) | (i6 == 2048);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q3 == obj) {
                v80Var2 = v80Var;
                y80Var2 = y80Var;
                j2 = j;
                ty0Var = new ty0(v80Var2, ao4VarArr, y80Var2, j2);
                k93Var.m6083l0(ty0Var);
            } else {
                v80Var2 = v80Var;
                ty0Var = objM6051Q3;
                j2 = j;
                y80Var2 = y80Var;
            }
            ob5 ob5VarM6766s = ld0.m6766s(ob5Var, (y73) ty0Var);
            boolean z = (i4 == 32 || ((i3 & 64) != 0 && k93Var.m6074h(v80Var2))) | (i5 == 256) | (i6 == 2048);
            Object objM6051Q4 = k93Var.m6051Q();
            if (z || objM6051Q4 == obj) {
                objM6051Q4 = new z31(v80Var2, y80Var2, j2);
                k93Var.m6083l0(objM6051Q4);
            }
            C0823w5.m11366b(y73Var, ob5VarM6766s, (y73) objM6051Q4, k93Var, 0);
        } else {
            y80Var2 = y80Var;
            v80Var2 = v80Var;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new b90(ob5Var, v80Var2, y80Var2, j, i, (byte) 2);
        }
    }
}
