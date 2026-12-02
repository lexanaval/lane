package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ox4 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26450i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f26451j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f26452k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f26453l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f26454m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f26455n;

    public /* synthetic */ ox4(l12 l12Var, boolean z, e42 e42Var, rx6 rx6Var, ob5 ob5Var) {
        this.f26452k = l12Var;
        this.f26451j = z;
        this.f26453l = e42Var;
        this.f26454m = rx6Var;
        this.f26455n = ob5Var;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0191  */
    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z;
        String str;
        byte b = this.f26450i;
        dc9 dc9Var = dc9.f5870a;
        lb5 lb5Var = lb5.f19503i;
        Object obj5 = this.f26455n;
        Object obj6 = this.f26454m;
        Object obj7 = this.f26453l;
        final boolean z2 = this.f26451j;
        Object obj8 = this.f26452k;
        switch (b) {
            case 0:
                tj3 tj3Var = (tj3) obj8;
                qh3 qh3Var = (qh3) obj7;
                ef5 ef5Var = (ef5) obj6;
                ef5 ef5Var2 = (ef5) obj5;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                k93 k93Var = (k93) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                int i = (iIntValue & 6) == 0 ? (k93Var.m6072g(zBooleanValue) ? 4 : 2) | iIntValue : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i |= k93Var.m6072g(zBooleanValue2) ? 32 : 16;
                }
                if (!k93Var.m6053T(i & 1, (i & 147) != 146)) {
                    k93Var.m6056W();
                } else {
                    if (qh3Var != null) {
                        yj3 yj3Var = (yj3) ef5Var.getValue();
                        yj3Var.getClass();
                        if (yj3Var.f41962c && z14.m12812k(yj3Var.f41961b, qh3Var.f28814g.f43446b)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    boolean z3 = z2 && zBooleanValue2;
                    ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                    ua5 ua5Var = ((cz4) ef5Var2.getValue()).f5292c;
                    String str2 = null;
                    if (ua5Var != null && (str = ua5Var.f35342c) != null && qh3Var != null && z14.m12812k(qh3Var.f28814g.f43446b, ((yj3) ef5Var.getValue()).f41961b)) {
                        str2 = str;
                    }
                    tj3 tj3Var2 = tj3.f34045d;
                    sh3.m9788a(tj3Var, z, z3, ob5VarM7960d, zBooleanValue, str2, k93Var, 3080 | ((i << 12) & 57344));
                }
                break;
            default:
                final l12 l12Var = (l12) obj8;
                e42 e42Var = (e42) obj7;
                rx6 rx6Var = (rx6) obj6;
                ob5 ob5Var = (ob5) obj5;
                final int iIntValue2 = ((Integer) obj2).intValue();
                k93 k93Var2 = (k93) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((uw5) obj).getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= k93Var2.m6066d(iIntValue2) ? 32 : 16;
                }
                int i2 = iIntValue3;
                if (!k93Var2.m6053T(i2 & 1, (i2 & 145) != 144)) {
                    k93Var2.m6056W();
                } else {
                    ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
                    int i3 = i2 & 112;
                    boolean zM6070f = k93Var2.m6070f(l12Var) | (i3 == 32);
                    Object objM6051Q = k93Var2.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new zb4((Object) l12Var, iIntValue2, (byte) 5);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM7531R = ni0.m7531R(z14.m12788B(ob5VarM7960d2, (y73) objM6051Q), 24.0f, 0.0f, 2);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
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
                    boolean zM6070f2 = k93Var2.m6070f(l12Var) | (i3 == 32) | k93Var2.m6072g(z2);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (zM6070f2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = ae8.m271b(new w73() { // from class: mx6
                            /* JADX WARN: Code duplicated, block: B:7:0x001f  */
                            @Override // p000.w73
                            /* JADX INFO: renamed from: b */
                            public final Object mo240b() {
                                boolean z4;
                                if (z2) {
                                    l12 l12Var2 = l12Var;
                                    if (Math.abs(l12Var2.m2600l() + (l12Var2.m2599k() - iIntValue2)) < 1.0f) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                } else {
                                    z4 = false;
                                }
                                return Boolean.valueOf(z4);
                            }
                        });
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    yb4.m12572b(oj1.f25525h.mo1659a(new h42(e42Var.mo184b(), 1.0f)), e72.m2831y(-476848520, new C0727tk(iIntValue2, rx6Var, ob5Var, (jg8) objM6051Q2), k93Var2), k93Var2, 56);
                    k93Var2.m6090p(true);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ ox4(tj3 tj3Var, qh3 qh3Var, boolean z, ef5 ef5Var, ef5 ef5Var2) {
        this.f26452k = tj3Var;
        this.f26453l = qh3Var;
        this.f26451j = z;
        this.f26454m = ef5Var;
        this.f26455n = ef5Var2;
    }
}
