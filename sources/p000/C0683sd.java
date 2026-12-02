package p000;

/* JADX INFO: renamed from: sd */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0683sd implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32119i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f32120j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f32121k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ w73 f32122l;

    public /* synthetic */ C0683sd(boolean z, boolean z2, w73 w73Var, byte b) {
        this.f32119i = b;
        this.f32120j = z;
        this.f32121k = z2;
        this.f32122l = w73Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f32119i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f32121k;
        boolean z2 = this.f32120j;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                } else if (z2) {
                    k93Var.m6065c0(1911907381);
                    la7.m6675a(ob8.m7970n(lb5.f19503i, 20.0f), bc1.f2451e, 2.0f, 0L, 0, 0.0f, k93Var, 438, 56);
                    k93Var.m6090p(false);
                } else if (!z) {
                    k93Var.m6065c0(1585701572);
                    lq3.m6935a(ds7.m2463E(), null, null, bc1.m1005c(this.f32122l == null ? 0.35f : 1.0f, AbstractC0498ne.f23708b), k93Var, 48, 4);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(1585698743);
                    lq3.m6935a(e72.m2820n(), null, null, jo7.m5801h(4294927723L), k93Var, 3120, 4);
                    k93Var.m6090p(false);
                }
                break;
            default:
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var2.m6056W();
                } else {
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 56.0f);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10108m, false);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7964h);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(te4.f33812a0);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                    if (z2) {
                        k93Var2.m6065c0(-1537054355);
                        long j = bc1.f2451e;
                        ob5 ob5VarM7970n = ob8.m7970n(uz0.f36301a.m10834b(lb5Var, fv7.f10109n), 22.0f);
                        Object objM6051Q = k93Var2.m6051Q();
                        if (objM6051Q == ti1.f33974a) {
                            objM6051Q = new iq2((byte) 18);
                            k93Var2.m6083l0(objM6051Q);
                        }
                        la7.m6675a(e38.m2744b(ob5VarM7970n, false, (y73) objM6051Q), j, 2.0f, 0L, 0, 0.0f, k93Var2, 432, 56);
                        k93Var2 = k93Var2;
                        k93Var2.m6090p(false);
                    } else if (z) {
                        k93Var2.m6065c0(-1536755143);
                        q43.m8646d(ec4.m2880a((dl8) ok8.f25738J.getValue(), new Object[0], k93Var2), this.f32122l, ni0.m7533T(lb5Var, 28.0f, 0.0f, 0.0f, 0.0f, 14), 0.0f, k93Var2, 384, 8);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(-1536606188);
                        k93Var2.m6090p(false);
                    }
                    k93Var2.m6090p(true);
                }
                break;
        }
        return dc9Var;
    }
}
