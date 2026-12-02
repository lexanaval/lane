package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qa0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28552i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f28553j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ bh1 f28554k;

    public /* synthetic */ qa0(String str, bh1 bh1Var) {
        this.f28552i = (byte) 1;
        this.f28553j = str;
        this.f28554k = bh1Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28552i;
        dc9 dc9Var = dc9.f5870a;
        bh1 bh1Var = this.f28554k;
        String str = this.f28553j;
        k93 k93Var = (k93) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                wa0.m11434c(str, bh1Var, k93Var, i15.m4828F(49));
                break;
            case 1:
                int iIntValue = num.intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    boolean zM6070f = k93Var.m6070f(str);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == ti1.f33974a) {
                        objM6051Q = new C0712t5(str, (byte) 10);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM2744b = e38.m2744b(lb5.f19503i, false, (y73) objM6051Q);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2744b);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    ml1.m7230r(0, bh1Var, k93Var, true);
                }
                break;
            case 2:
                num.getClass();
                em2.m3015b(str, bh1Var, k93Var, i15.m4828F(49));
                break;
            default:
                num.getClass();
                j59.m5522p(str, bh1Var, k93Var, i15.m4828F(49));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ qa0(String str, bh1 bh1Var, int i, byte b) {
        this.f28552i = b;
        this.f28553j = str;
        this.f28554k = bh1Var;
    }
}
