package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t11 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f33211i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y73 f33212j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f33213k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f33214l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f33215m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f33216n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f33217o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f33218p;

    public /* synthetic */ t11(ef5 ef5Var, ef5 ef5Var2, m77 m77Var, ca7 ca7Var, y73 y73Var, w73 w73Var, hy5 hy5Var) {
        this.f33211i = (byte) 3;
        this.f33214l = ef5Var;
        this.f33215m = ef5Var2;
        this.f33216n = m77Var;
        this.f33217o = ca7Var;
        this.f33212j = y73Var;
        this.f33213k = w73Var;
        this.f33218p = hy5Var;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e7  */
    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        boolean z;
        long j;
        Object v57Var;
        C0769up c0769up;
        fj0 fj0Var;
        boolean z2;
        ls0 ls0Var;
        byte b = this.f33211i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f33218p;
        Object obj4 = this.f33217o;
        Object obj5 = this.f33216n;
        Object obj6 = this.f33215m;
        Object obj7 = this.f33214l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                vv6.m11116b((List) obj7, this.f33213k, this.f33212j, (y73) obj6, (String) obj5, (wo6) obj4, (id0) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                i15.m4833c((xf6) obj7, (se7) obj6, (ef5) obj5, this.f33212j, this.f33213k, (w73) obj4, (ob5) obj3, (k93) obj, i15.m4828F(9));
                break;
            case 2:
                ((Integer) obj2).getClass();
                zy6.m13165f((az6) obj7, this.f33213k, this.f33212j, (y73) obj6, (w73) obj5, (w73) obj4, (ob5) obj3, (k93) obj, i15.m4828F(1));
                break;
            default:
                ef5 ef5Var = (ef5) obj7;
                ef5 ef5Var2 = (ef5) obj6;
                m77 m77Var = (m77) obj5;
                ca7 ca7Var = (ca7) obj4;
                hy5 hy5Var = (hy5) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    p67 p67Var = ((v67) ef5Var.getValue()).f36669g;
                    w73 w73Var = null;
                    if (p67Var == null || !((Boolean) ef5Var2.getValue()).booleanValue()) {
                        p67Var = null;
                    }
                    if (p67Var != null) {
                        yp0 yp0Var = p67Var.f26877a;
                        long j2 = p67Var.f26879c;
                        boolean z3 = p67Var.f26883g;
                        k93Var.m6065c0(676154885);
                        k93Var.m6061a0(-653301799, Long.valueOf(j2));
                        fj0 fj0Var2 = p67Var.f26880d;
                        boolean zM6070f = k93Var.m6070f(fj0Var2);
                        Object objM6051Q = k93Var.m6051Q();
                        C0769up c0769up2 = ti1.f33974a;
                        if (zM6070f || objM6051Q == c0769up2) {
                            objM6051Q = fj0Var2 != null ? fj0.m3544a(fj0Var2, tq0.m10357a(fj0Var2.f9498h)) : null;
                            k93Var.m6083l0(objM6051Q);
                        }
                        fj0 fj0Var3 = (fj0) objM6051Q;
                        boolean zM6068e = k93Var.m6068e(j2) | k93Var.m6070f(fj0Var3) | k93Var.m6072g(z3);
                        Object objM6051Q2 = k93Var.m6051Q();
                        if (zM6068e || objM6051Q2 == c0769up2) {
                            objM6051Q2 = i15.m4847q(Boolean.FALSE);
                            k93Var.m6083l0(objM6051Q2);
                        }
                        ef5 ef5Var3 = (ef5) objM6051Q2;
                        if (!((v67) ef5Var.getValue()).f36664b || m77Var == null) {
                            z = false;
                        } else {
                            String str = m77Var.f20972a;
                            if (m77Var.f20981j && !nl8.m7654p0(str) && str.equals(yp0Var.f42175a.f37399g)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        String strM4634g = ho0.m4634g(yp0Var.f42176b.f25974b);
                        boolean zM6068e2 = k93Var.m6068e(j2) | k93Var.m6070f(ca7Var);
                        Object objM6051Q3 = k93Var.m6051Q();
                        if (zM6068e2 || objM6051Q3 == c0769up2) {
                            objM6051Q3 = new z31(ca7Var, j2, hy5Var);
                            k93Var.m6083l0(objM6051Q3);
                        }
                        y73 y73Var = (y73) objM6051Q3;
                        boolean zM6070f2 = k93Var.m6070f(ef5Var3);
                        Object objM6051Q4 = k93Var.m6051Q();
                        if (zM6070f2 || objM6051Q4 == c0769up2) {
                            objM6051Q4 = new pp6(ef5Var3, (byte) 20);
                            k93Var.m6083l0(objM6051Q4);
                        }
                        w73 w73Var2 = (w73) objM6051Q4;
                        boolean zM6070f3 = k93Var.m6070f(fj0Var3) | k93Var.m6072g(z3) | k93Var.m6070f(strM4634g) | k93Var.m6070f(y73Var) | k93Var.m6070f(w73Var2);
                        Object objM6051Q5 = k93Var.m6051Q();
                        if (zM6070f3 || objM6051Q5 == c0769up2) {
                            objM6051Q5 = (fj0Var3 == null || z3) ? null : new bh1(-321459007, true, new kh4(fj0Var3, strM4634g, y73Var, w73Var2, (byte) 15));
                            k93Var.m6083l0(objM6051Q5);
                        }
                        n83 n83Var = (n83) objM6051Q5;
                        String str2 = p67Var.f26878b;
                        boolean zM6074h = k93Var.m6074h(ca7Var);
                        Object objM6051Q6 = k93Var.m6051Q();
                        if (zM6074h || objM6051Q6 == c0769up2) {
                            j = j2;
                            c0769up = c0769up2;
                            fj0Var = fj0Var2;
                            v57Var = new v57(0, ca7Var, ca7.class, "closeBadge", "closeBadge()V", 0, (byte) 18);
                            k93Var.m6083l0(v57Var);
                        } else {
                            v57Var = objM6051Q6;
                            j = j2;
                            fj0Var = fj0Var2;
                            c0769up = c0769up2;
                        }
                        w73 w73Var3 = (w73) ((x83) v57Var);
                        y73 y73Var2 = this.f33212j;
                        boolean zM6070f4 = k93Var.m6070f(y73Var2) | k93Var.m6074h(p67Var);
                        Object objM6051Q7 = k93Var.m6051Q();
                        if (zM6070f4 || objM6051Q7 == c0769up) {
                            objM6051Q7 = new my6((Object) y73Var2, (Object) p67Var, (byte) 8);
                            k93Var.m6083l0(objM6051Q7);
                        }
                        w73 w73Var4 = (w73) objM6051Q7;
                        boolean z4 = p67Var.f26881e || !(fj0Var == null || z3 || ((Boolean) ef5Var3.getValue()).booleanValue());
                        String str3 = p67Var.f26882f;
                        boolean zM6074h2 = k93Var.m6074h(ca7Var);
                        Object objM6051Q8 = k93Var.m6051Q();
                        if (zM6074h2 || objM6051Q8 == c0769up) {
                            v57 v57Var2 = new v57(0, ca7Var, ca7.class, "retryBadgeDetails", "retryBadgeDetails()V", 0, (byte) 19);
                            k93Var.m6083l0(v57Var2);
                            objM6051Q8 = v57Var2;
                        }
                        w73 w73Var5 = (w73) ((x83) objM6051Q8);
                        boolean z5 = (((Boolean) ef5Var3.getValue()).booleanValue() && fj0Var != null && z3 == 0) ? false : true;
                        String str4 = (fj0Var == null || (ls0Var = fj0Var.f9498h) == null) ? null : ls0Var.f20316m;
                        if (z) {
                            k93Var.m6065c0(1225076343);
                            boolean zM6074h3 = k93Var.m6074h(ca7Var) | k93Var.m6068e(j);
                            w73 w73Var6 = this.f33213k;
                            boolean zM6070f5 = zM6074h3 | k93Var.m6070f(w73Var6);
                            Object objM6051Q9 = k93Var.m6051Q();
                            if (zM6070f5 || objM6051Q9 == c0769up) {
                                C0458mb c0458mb = new C0458mb(ca7Var, j, w73Var6, (byte) 4);
                                k93Var.m6083l0(c0458mb);
                                objM6051Q9 = c0458mb;
                            }
                            w73Var = (w73) objM6051Q9;
                            z2 = false;
                            k93Var.m6090p(false);
                        } else {
                            z2 = false;
                            k93Var.m6065c0(1225713826);
                            k93Var.m6090p(false);
                        }
                        ho0.m4632e(yp0Var, str2, w73Var3, w73Var4, z4, str3, w73Var5, n83Var, z5, str4, w73Var, k93Var, 0);
                        k93Var.m6090p(z2);
                        k93Var.m6090p(z2);
                    } else {
                        k93Var.m6065c0(676154884);
                        k93Var.m6090p(false);
                    }
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ t11(xf6 xf6Var, se7 se7Var, ef5 ef5Var, y73 y73Var, w73 w73Var, w73 w73Var2, ob5 ob5Var, int i) {
        this.f33211i = (byte) 1;
        this.f33214l = xf6Var;
        this.f33215m = se7Var;
        this.f33216n = ef5Var;
        this.f33212j = y73Var;
        this.f33213k = w73Var;
        this.f33217o = w73Var2;
        this.f33218p = ob5Var;
    }

    public /* synthetic */ t11(Object obj, w73 w73Var, y73 y73Var, y73 y73Var2, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.f33211i = b;
        this.f33214l = obj;
        this.f33213k = w73Var;
        this.f33212j = y73Var;
        this.f33215m = y73Var2;
        this.f33216n = obj2;
        this.f33217o = obj3;
        this.f33218p = obj4;
    }
}
