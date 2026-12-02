package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wn5 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f38994i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f38995j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f38996k;

    public /* synthetic */ wn5(int i, String str, String str2) {
        this.f38995j = str;
        this.f38996k = str2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f38994i;
        dc9 dc9Var = dc9.f5870a;
        String strM2880a = this.f38995j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                zn5.m13066a(strM2880a, this.f38996k, (k93) obj, i15.m4828F(1));
                break;
            default:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, lb5Var);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, xc1VarM11457a);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    dl8 dl8Var = (dl8) gj8.f11237L.getValue();
                    k93Var.m6065c0(-698036791);
                    if (nl8.m7654p0(strM2880a)) {
                        strM2880a = ec4.m2880a((dl8) gj8.f11276m.getValue(), new Object[0], k93Var);
                    }
                    k93Var.m6090p(false);
                    pw8.m8565b(ec4.m2880a(dl8Var, new Object[]{strM2880a}, k93Var), null, jo7.m5801h(4289374890L), qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
                    k93 k93Var2 = k93Var;
                    String str = this.f38996k;
                    if (str == null) {
                        k93Var2.m6065c0(-164104865);
                        k93Var2.m6090p(false);
                    } else {
                        tc5.m10179v(k93Var2, -164104864, lb5Var, 12.0f, k93Var2);
                        long jM5801h = jo7.m5801h(4294091426L);
                        q03 q03VarM1997D = cp4.m1997D(k93Var2);
                        long jM8959o = qu4.m8959o(13);
                        long jM8959o2 = qu4.m8959o(20);
                        Object objM6051Q = k93Var2.m6051Q();
                        if (objM6051Q == ti1.f33974a) {
                            objM6051Q = new ec6((byte) 24);
                            k93Var2.m6083l0(objM6051Q);
                        }
                        pw8.m8565b(str, e38.m2744b(lb5Var, false, (y73) objM6051Q), jM5801h, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259944);
                        k93Var2 = k93Var2;
                        k93Var2.m6090p(false);
                    }
                    k93Var2.m6090p(true);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ wn5(String str, String str2) {
        this.f38995j = str;
        this.f38996k = str2;
    }
}
