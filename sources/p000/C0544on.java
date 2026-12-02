package p000;

/* JADX INFO: renamed from: on */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0544on implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25923i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ nu6 f25924j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f25925k;

    public /* synthetic */ C0544on(nu6 nu6Var, ef5 ef5Var, byte b) {
        this.f25923i = b;
        this.f25924j = nu6Var;
        this.f25925k = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f25923i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f25925k;
        nu6 nu6Var = this.f25924j;
        k93 k93Var = (k93) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    Object objM6051Q = k93Var.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (objM6051Q == c0769up) {
                        objM6051Q = new C0099cm((byte) 1);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM2744b = e38.m2744b(lb5.f19503i, false, (y73) objM6051Q);
                    boolean zM6074h = k93Var.m6074h(nu6Var);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (zM6074h || objM6051Q2 == c0769up) {
                        objM6051Q2 = new C0581pn(nu6Var, (byte) 0);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    ob5 ob5VarM340i = AbstractC0021ak.m340i(mr9.m7311u(ob5VarM2744b, (y73) objM6051Q2), nu6Var.getCanCalculatePosition() ? 1.0f : 0.0f);
                    m83 m83Var = (m83) ef5Var.getValue();
                    Object objM6051Q3 = k93Var.m6051Q();
                    if (objM6051Q3 == c0769up) {
                        objM6051Q3 = C0801vk.f37195c;
                        k93Var.m6083l0(objM6051Q3);
                    }
                    s15 s15Var = (s15) objM6051Q3;
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM340i);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15Var);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    ml1.m7231s(0, m83Var, k93Var, true);
                }
                break;
            default:
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    yb4.m12572b(AbstractC0841wn.f38969b.mo1659a(Boolean.TRUE), e72.m2831y(1022273628, new C0544on(nu6Var, ef5Var, (byte) 0), k93Var), k93Var, 56);
                }
                break;
        }
        return dc9Var;
    }
}
