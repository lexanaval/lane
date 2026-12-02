package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gm0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11461i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f11462j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f11463k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f11464l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f11465m;

    public /* synthetic */ gm0(xg2 xg2Var, String str, boolean z, boolean z2, int i) {
        this.f11461i = (byte) 3;
        this.f11464l = xg2Var;
        this.f11465m = str;
        this.f11462j = z;
        this.f11463k = z2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f11461i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f11465m;
        Object obj4 = this.f11464l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                jm0.m5745c(this.f11462j, this.f11463k, (w73) obj4, (bh1) obj3, (k93) obj, i15.m4828F(3073));
                break;
            case 1:
                ((Integer) obj2).getClass();
                C0860x5.m11849b(this.f11462j, (ob5) obj4, this.f11463k, (b91) obj3, (k93) obj, i15.m4828F(49));
                break;
            case 2:
                ((Integer) obj2).getClass();
                fe1.m3469e((yd1) obj3, this.f11462j, this.f11463k, (w73) obj4, (k93) obj, i15.m4828F(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                lk2.m6867e((xg2) obj4, (String) obj3, this.f11462j, this.f11463k, (k93) obj, i15.m4828F(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                kv3.m6402c((jv3) obj3, this.f11462j, this.f11463k, (w73) obj4, (k93) obj, i15.m4828F(1));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                w73 w73Var = (w73) obj4;
                hy5 hy5Var = (hy5) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7975s(ob8.m7966j(lb5.f19503i, 48.0f, 0.0f, 2), 108.0f, 0.0f, 2), ot7.m8136b(24.0f)), jo7.m5801h(4281474592L), e65.f7205r);
                    long jM5801h = jo7.m5801h(4294932343L);
                    boolean z = this.f11462j;
                    ob5 ob5VarM7530Q = ni0.m7530Q(kg3.m6292o(ob5VarM11969p, 1.0f, bc1.m1005c(z ? 0.25f : 0.08f, jM5801h), ot7.m8136b(24.0f)), 16.0f, 12.0f);
                    boolean zM6072g = k93Var.m6072g(z) | k93Var.m6070f(w73Var);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6072g || objM6051Q == ti1.f33974a) {
                        objM6051Q = new ln1((byte) 2, w73Var, z);
                        k93Var.m6083l0(objM6051Q);
                    }
                    qp4.m8843b((w73) objM6051Q, ob5VarM7530Q, z, null, null, e72.m2831y(-212036485, new sm0(this.f11463k, z, hy5Var, (byte) 1), k93Var), k93Var, 196608, 24);
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                ji7.m5714a((String) obj4, this.f11462j, this.f11463k, (y73) obj3, (k93) obj, i15.m4828F(1));
                break;
            default:
                ((Integer) obj2).getClass();
                mp8.m7278a(this.f11462j, (ob5) obj4, this.f11463k, (kp8) obj3, (k93) obj, i15.m4828F(49));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ gm0(Enum r1, boolean z, boolean z2, w73 w73Var, int i, byte b) {
        this.f11461i = b;
        this.f11465m = r1;
        this.f11462j = z;
        this.f11463k = z2;
        this.f11464l = w73Var;
    }

    public /* synthetic */ gm0(String str, boolean z, boolean z2, y73 y73Var, int i) {
        this.f11461i = (byte) 6;
        this.f11464l = str;
        this.f11462j = z;
        this.f11463k = z2;
        this.f11465m = y73Var;
    }

    public /* synthetic */ gm0(boolean z, w73 w73Var, boolean z2, hy5 hy5Var) {
        this.f11461i = (byte) 5;
        this.f11462j = z;
        this.f11464l = w73Var;
        this.f11463k = z2;
        this.f11465m = hy5Var;
    }

    public /* synthetic */ gm0(boolean z, ob5 ob5Var, boolean z2, Object obj, int i, byte b) {
        this.f11461i = b;
        this.f11462j = z;
        this.f11464l = ob5Var;
        this.f11463k = z2;
        this.f11465m = obj;
    }

    public /* synthetic */ gm0(boolean z, boolean z2, w73 w73Var, bh1 bh1Var, int i) {
        this.f11461i = (byte) 0;
        this.f11462j = z;
        this.f11463k = z2;
        this.f11464l = w73Var;
        this.f11465m = bh1Var;
    }
}
