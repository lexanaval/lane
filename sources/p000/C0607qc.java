package p000;

/* JADX INFO: renamed from: qc */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0607qc implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28583i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ob5 f28584j;

    public /* synthetic */ C0607qc(ob5 ob5Var, byte b) {
        this.f28583i = b;
        this.f28584j = ob5Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f28583i;
        dc9 dc9Var = dc9.f5870a;
        ob5 ob5Var = this.f28584j;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((pg4) obj).getClass();
        int i = iIntValue & 17;
        switch (b) {
            case 0:
                if (k93Var.m6053T(iIntValue & 1, i != 16)) {
                    AbstractC0498ne.m7475e(ob5Var, k93Var, 0);
                } else {
                    k93Var.m6056W();
                }
                break;
            case 1:
                if (k93Var.m6053T(iIntValue & 1, i != 16)) {
                    ob5 ob5VarM6216A = kf2.m6216A(ob5Var, null, k93Var, 0, 1);
                    xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(18.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var, 6);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM6216A);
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
                    k93Var.m6065c0(816246809);
                    for (int i2 = 0; i2 < 2; i2++) {
                        AbstractC0498ne.m7491u(0, k93Var);
                    }
                    k93Var.m6090p(false);
                    k93Var.m6090p(true);
                } else {
                    k93Var.m6056W();
                }
                break;
            default:
                if (k93Var.m6053T(iIntValue & 1, i != 16)) {
                    hq6.m4674f(ob5Var, k93Var, 0);
                } else {
                    k93Var.m6056W();
                }
                break;
        }
        return dc9Var;
    }
}
