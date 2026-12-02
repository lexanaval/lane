package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hr3 {

    /* JADX INFO: renamed from: a */
    public static final rp8 f13248a = new rp8(new zh3((byte) 9));

    /* JADX INFO: renamed from: b */
    public static final rp8 f13249b = new rp8(new zh3((byte) 10));

    /* JADX INFO: renamed from: c */
    public static final rp8 f13250c = new rp8(new zh3((byte) 11));

    /* JADX INFO: renamed from: d */
    public static final oa1 f13251d = new oa1((byte) 9);

    /* JADX INFO: renamed from: a */
    public static final C0765ul m4697a(ae2 ae2Var, k93 k93Var, int i) {
        Object c0314ie;
        zz1 zz1Var;
        ae2 ae2Var2;
        ae2Var.getClass();
        zz1 zz1VarM3746d0 = fy4.m3746d0(tp7.f34510a, k93Var);
        ((go7) k93Var.m6078j(io7.f14949b)).getClass();
        fo7 fo7VarM4219a = go7.m4219a(k93Var);
        Object objM6051Q = k93Var.m6051Q();
        C0769up c0769up = ti1.f33974a;
        if (objM6051Q == c0769up) {
            objM6051Q = new zh3((byte) 12);
            k93Var.m6083l0(objM6051Q);
        }
        w73 w73Var = (w73) objM6051Q;
        boolean zM6070f = ((((i & 14) ^ 6) > 4 && k93Var.m6070f(ae2Var)) || (i & 6) == 4) | k93Var.m6070f(fo7VarM4219a) | k93Var.m6074h(zz1VarM3746d0);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6070f || objM6051Q2 == c0769up) {
            zz1Var = zz1VarM3746d0;
            ae2Var2 = ae2Var;
            c0314ie = new C0314ie(ae2Var2, fo7VarM4219a, zz1Var, (nn1) null, (byte) 18);
            k93Var.m6083l0(c0314ie);
        } else {
            c0314ie = objM6051Q2;
            zz1Var = zz1VarM3746d0;
            ae2Var2 = ae2Var;
        }
        return (C0765ul) sd5.m9724J(ae2Var2, zz1Var, fo7VarM4219a, w73Var, (m83) c0314ie, k93Var).getValue();
    }

    /* JADX INFO: renamed from: b */
    public static final lx5 m4698b(ae2 ae2Var, k93 k93Var, int i) {
        lx5 lx5VarM12262B;
        ae2Var.getClass();
        k93Var.m6065c0(-1508925367);
        ((go7) k93Var.m6078j(io7.f14949b)).getClass();
        fo7 fo7VarM4219a = go7.m4219a(k93Var);
        int i2 = i & 14;
        int i3 = i2 ^ 6;
        boolean zM6070f = ((i3 > 4 && k93Var.m6070f(ae2Var)) || (i & 6) == 4) | k93Var.m6070f(fo7VarM4219a);
        Object objM6051Q = k93Var.m6051Q();
        Object obj = ti1.f33974a;
        if (zM6070f || objM6051Q == obj) {
            objM6051Q = io7.m5232b(ae2Var, fo7VarM4219a).f27603b;
            k93Var.m6083l0(objM6051Q);
        }
        String str = (String) objM6051Q;
        boolean z = true;
        if (ul8.m10754R(str, ".xml", true)) {
            k93Var.m6065c0(-1267601485);
            zz1 zz1VarM3746d0 = fy4.m3746d0(tp7.f34510a, k93Var);
            e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj) {
                objM6051Q2 = new zh3((byte) 14);
                k93Var.m6083l0(objM6051Q2);
            }
            w73 w73Var = (w73) objM6051Q2;
            if ((i3 <= 4 || !k93Var.m6070f(ae2Var)) && (i & 6) != 4) {
                z = false;
            }
            boolean zM6074h = z | k93Var.m6074h(zz1VarM3746d0) | k93Var.m6070f(e42Var);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h || objM6051Q3 == obj) {
                Object gr3Var = new gr3(ae2Var, zz1VarM3746d0, e42Var, null, (byte) 1);
                zz1VarM3746d0 = zz1VarM3746d0;
                e42Var = e42Var;
                k93Var.m6083l0(gr3Var);
                objM6051Q3 = gr3Var;
            }
            lx5VarM12262B = xo4.m12262B((pr3) sd5.m9724J(ae2Var, zz1VarM3746d0, e42Var, w73Var, (m83) objM6051Q3, k93Var).getValue(), k93Var);
            k93Var.m6090p(false);
        } else {
            if (!ul8.m10754R(str, ".svg", true)) {
                k93Var.m6065c0(-1267441060);
                ux0 ux0Var = new ux0(m4697a(ae2Var, k93Var, i2));
                k93Var.m6090p(false);
                k93Var.m6090p(false);
                return ux0Var;
            }
            k93Var.m6065c0(-1267490226);
            zz1 zz1VarM3746d1 = fy4.m3746d0(tp7.f34510a, k93Var);
            e42 e42Var2 = (e42) k93Var.m6078j(oj1.f25525h);
            Object objM6051Q4 = k93Var.m6051Q();
            if (objM6051Q4 == obj) {
                objM6051Q4 = new zh3((byte) 13);
                k93Var.m6083l0(objM6051Q4);
            }
            w73 w73Var2 = (w73) objM6051Q4;
            if ((i3 <= 4 || !k93Var.m6070f(ae2Var)) && (i & 6) != 4) {
                z = false;
            }
            boolean zM6074h2 = z | k93Var.m6074h(zz1VarM3746d1) | k93Var.m6070f(e42Var2);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q5 == obj) {
                Object gr3Var2 = new gr3(ae2Var, zz1VarM3746d1, e42Var2, null, (byte) 0);
                zz1VarM3746d1 = zz1VarM3746d1;
                e42Var2 = e42Var2;
                k93Var.m6083l0(gr3Var2);
                objM6051Q5 = gr3Var2;
            }
            lx5VarM12262B = (lx5) sd5.m9724J(ae2Var, zz1VarM3746d1, e42Var2, w73Var2, (m83) objM6051Q5, k93Var).getValue();
            k93Var.m6090p(false);
        }
        k93Var.m6090p(false);
        return lx5VarM12262B;
    }
}
