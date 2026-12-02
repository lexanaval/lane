package p000;

/* JADX INFO: renamed from: op */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0546op implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26027i = 2;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f26028j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f26029k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f26030l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f26031m;

    public /* synthetic */ C0546op(long j, boolean z, ob5 ob5Var, yq5 yq5Var) {
        this.f26029k = j;
        this.f26028j = z;
        this.f26030l = ob5Var;
        this.f26031m = yq5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f26027i;
        final byte b2 = 1;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f26031m;
        Object obj4 = this.f26030l;
        switch (b) {
            case 0:
                ob5 ob5Var = (ob5) obj4;
                final yq5 yq5Var = (yq5) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                final byte b3 = 0;
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    long j = this.f26029k;
                    boolean z = this.f26028j;
                    C0769up c0769up = ti1.f33974a;
                    if (j == 9205357640488583168L) {
                        k93Var.m6065c0(4389176);
                        boolean zM6074h = k93Var.m6074h(yq5Var);
                        Object objM6051Q = k93Var.m6051Q();
                        if (zM6074h || objM6051Q == c0769up) {
                            objM6051Q = new w73() { // from class: pp
                                /* JADX WARN: Code duplicated, block: B:9:0x0026  */
                                @Override // p000.w73
                                /* JADX INFO: renamed from: b */
                                public final Object mo240b() {
                                    byte b4 = b2;
                                    boolean z2 = false;
                                    yq5 yq5Var2 = yq5Var;
                                    switch (b4) {
                                        case 0:
                                            if ((yq5Var2.mo3197a() & 9223372034707292159L) != 9205357640488583168L) {
                                                z2 = true;
                                            }
                                            break;
                                        default:
                                            if ((yq5Var2.mo3197a() & 9223372034707292159L) != 9205357640488583168L) {
                                                z2 = true;
                                            }
                                            break;
                                    }
                                    return Boolean.valueOf(z2);
                                }
                            };
                            k93Var.m6083l0(objM6051Q);
                        }
                        ds7.m2491j(0, (w73) objM6051Q, k93Var, ob5Var, z);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(3458246);
                        C0853wz c0853wz = z ? kg3.f17833j : kg3.f17832i;
                        ob5 ob5VarM7969m = ob8.m7969m(ob5Var, jb2.m5558b(j), jb2.m5557a(j), 0.0f, 0.0f, 12);
                        cu7 cu7VarM628a = au7.m628a(c0853wz, fv7.f10114s, k93Var, 0);
                        int iHashCode = Long.hashCode(k93Var.f17470T);
                        n16 n16VarM6082l = k93Var.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7969m);
                        ni1.f23866d.getClass();
                        k93Var.m6071f0();
                        if (k93Var.f17469S) {
                            k93Var.m6080k(te4.f33812a0);
                        } else {
                            k93Var.m6089o0();
                        }
                        tt4.m10372G(fv7.f10075F, k93Var, cu7VarM628a);
                        tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                        tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                        tt4.m10369D(k93Var);
                        tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                        boolean zM6074h2 = k93Var.m6074h(yq5Var);
                        Object objM6051Q2 = k93Var.m6051Q();
                        if (zM6074h2 || objM6051Q2 == c0769up) {
                            objM6051Q2 = new w73() { // from class: pp
                                /* JADX WARN: Code duplicated, block: B:9:0x0026  */
                                @Override // p000.w73
                                /* JADX INFO: renamed from: b */
                                public final Object mo240b() {
                                    byte b4 = b3;
                                    boolean z2 = false;
                                    yq5 yq5Var2 = yq5Var;
                                    switch (b4) {
                                        case 0:
                                            if ((yq5Var2.mo3197a() & 9223372034707292159L) != 9205357640488583168L) {
                                                z2 = true;
                                            }
                                            break;
                                        default:
                                            if ((yq5Var2.mo3197a() & 9223372034707292159L) != 9205357640488583168L) {
                                                z2 = true;
                                            }
                                            break;
                                    }
                                    return Boolean.valueOf(z2);
                                }
                            };
                            k93Var.m6083l0(objM6051Q2);
                        }
                        ds7.m2491j(6, (w73) objM6051Q2, k93Var, lb5.f19503i, z);
                        k93Var.m6090p(true);
                        k93Var.m6090p(false);
                    }
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                hz0.m4757O((v27) obj3, this.f26028j, this.f26029k, (ob5) obj4, (k93) obj, i15.m4828F(3073));
                break;
            case 2:
                ((Integer) obj2).getClass();
                na6.m7457a(this.f26029k, this.f26028j, (fa6) obj4, (y73) obj3, (k93) obj, i15.m4828F(1));
                break;
            default:
                ((Integer) obj2).getClass();
                tt4.m10378d((String) obj4, this.f26029k, this.f26028j, (w73) obj3, (k93) obj, i15.m4828F(49));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0546op(long j, boolean z, fa6 fa6Var, y73 y73Var, int i) {
        this.f26029k = j;
        this.f26028j = z;
        this.f26030l = fa6Var;
        this.f26031m = y73Var;
    }

    public /* synthetic */ C0546op(v27 v27Var, boolean z, long j, ob5 ob5Var, int i) {
        this.f26031m = v27Var;
        this.f26028j = z;
        this.f26029k = j;
        this.f26030l = ob5Var;
    }

    public /* synthetic */ C0546op(String str, long j, boolean z, w73 w73Var, int i) {
        this.f26030l = str;
        this.f26029k = j;
        this.f26028j = z;
        this.f26031m = w73Var;
    }
}
