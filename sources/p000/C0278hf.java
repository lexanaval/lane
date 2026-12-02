package p000;

/* JADX INFO: renamed from: hf */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0278hf implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12654i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f12655j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f12656k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f12657l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f12658m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f12659n;

    public /* synthetic */ C0278hf(nc1 nc1Var, o78 o78Var, fa9 fa9Var, bh1 bh1Var, int i) {
        this.f12654i = (byte) 11;
        oc5 oc5Var = oc5.f25210a;
        this.f12655j = nc1Var;
        this.f12657l = o78Var;
        this.f12658m = fa9Var;
        this.f12659n = bh1Var;
        this.f12656k = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f12654i;
        C0769up c0769up = ti1.f33974a;
        Object obj3 = this.f12655j;
        Object obj4 = this.f12657l;
        Object obj5 = this.f12658m;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f12656k;
        Object obj6 = this.f12659n;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC0573pf.m8414d((w73) obj3, (ob5) obj4, (o82) obj5, (bh1) obj6, (k93) obj, i15.m4828F(i | 1));
                break;
            case 1:
                ((Integer) obj2).intValue();
                fy5.m3812a((o20) obj4, (w73) obj3, (w73) obj5, (w73) obj6, (k93) obj, i15.m4828F(i | 1));
                break;
            case 2:
                j39 j39Var = (j39) obj3;
                String str = (String) obj4;
                lh6 lh6Var = (lh6) obj5;
                y73 y73Var = (y73) obj6;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    boolean z = lh6Var != null && lh6Var.m6821a(j39Var);
                    Integer numValueOf = Integer.valueOf(i);
                    boolean zM6070f = k93Var.m6070f(y73Var) | k93Var.m6066d(i);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new w50(y73Var, i, (byte) 0);
                        k93Var.m6083l0(objM6051Q);
                    }
                    i60.m4887k(j39Var, str, z, numValueOf, null, (w73) objM6051Q, k93Var, j39.f15649n, 16);
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                ld0.m6753f((o09) obj3, (ef5) obj5, (ob5) obj4, (bh1) obj6, (k93) obj, i15.m4828F(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((bh1) obj6).m1168k(this.f12655j, this.f12657l, this.f12658m, (k93) obj, i15.m4828F(i) | 1);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                wa2.m11446e((za2) obj4, (w73) obj3, (w73) obj5, (w73) obj6, (k93) obj, i15.m4828F(i | 1));
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                lq2.m6929a((r86) obj4, (w73) obj3, (w73) obj5, (w73) obj6, (k93) obj, i15.m4828F(i | 1));
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                xa3.m12009i((za3) obj4, (w73) obj3, (w73) obj5, (w73) obj6, (k93) obj, i15.m4828F(i | 1));
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                gd4.m4038b((hd4) obj3, (y73) obj5, (y73) obj6, (ob5) obj4, (k93) obj, i15.m4828F(i | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                fy5.m3822k((Boolean) obj3, (AbstractC0375k2) obj4, (mn4) obj5, (y73) obj6, (k93) obj, i15.m4828F(i | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                fy5.m3818g(this.f12655j, this.f12657l, (mn4) obj5, (y73) obj6, (k93) obj, i15.m4828F(i | 1));
                break;
            case 11:
                oc5 oc5Var = oc5.f25210a;
                ((Integer) obj2).getClass();
                h15.m4355a((nc1) obj3, (o78) obj4, (fa9) obj5, (bh1) obj6, (k93) obj, i15.m4828F(i | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                g16.m3900a((String) obj4, (y73) obj5, (w73) obj3, (if4) obj6, (k93) obj, i15.m4828F(i | 1));
                break;
            case 13:
                zj7 zj7Var = (zj7) obj3;
                ef5 ef5Var = (ef5) obj6;
                nt6 nt6Var = (nt6) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                nt6Var.getClass();
                nt6Var.m7707a();
                zj7Var.f43474i += fFloatValue;
                fp8 fp8Var = (fp8) ((rt6) obj4);
                float fMo184b = fp8Var.mo184b() * 4.5f;
                float fM12099d = xd6.m12099d(((zj7) obj5).f43474i, (int) (fp8Var.f9783G & 4294967295L), fMo184b) + zj7Var.f43474i;
                float f = (int) (fp8Var.f9783G & 4294967295L);
                float f2 = f / 3.0f;
                float f3 = f2 - fM12099d;
                ((m83) ef5Var.getValue()).mo5o(Integer.valueOf(i), Float.valueOf(j15.m5435C(nv4.m7751j((fM12099d <= f2 ? f3 / (f2 - fMo184b) : f3 / ((f - fMo184b) - f2)) * 12.0f, -12.0f, 12.0f) * 2.0f) / 2.0f));
                break;
            case 14:
                ((Integer) obj2).getClass();
                sd5.m9738k((d16) obj4, (fm6) obj5, (y73) obj6, (w73) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                sd5.m9737j((re9) obj4, (fm6) obj5, (y73) obj6, (w73) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case 16:
                fj0 fj0Var = (fj0) obj3;
                hy5 hy5Var = (hy5) obj4;
                ef5 ef5Var2 = (ef5) obj5;
                ef5 ef5Var3 = (ef5) obj6;
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var2.m6056W();
                } else {
                    k93Var2.m6061a0(203548631, k93Var2.m6042H(fj0Var, Integer.valueOf(i)));
                    ob5 ob5VarM7960d = ob8.m7960d(lb5.f19503i, 1.0f);
                    String strM2880a = ec4.m2880a((dl8) bk8.f2884q0.getValue(), new Object[0], k93Var2);
                    boolean zM6070f2 = k93Var2.m6070f(hy5Var) | k93Var2.m6066d(i) | k93Var2.m6070f(ef5Var2);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (zM6070f2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new cx6(i, hy5Var, ef5Var2);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    y73 y73Var2 = (y73) objM6051Q2;
                    boolean zM6070f3 = k93Var2.m6070f(ef5Var3);
                    Object objM6051Q3 = k93Var2.m6051Q();
                    if (zM6070f3 || objM6051Q3 == c0769up) {
                        objM6051Q3 = new pp6(ef5Var3, (byte) 8);
                        k93Var2.m6083l0(objM6051Q3);
                    }
                    Float fValueOf = Float.valueOf(0.64f);
                    boolean z2 = !f95.m3357y(k93Var2);
                    ej0 ej0Var = fj0.Companion;
                    yq0.m12705a(fj0Var, ob5VarM7960d, strM2880a, y73Var2, (w73) objM6051Q3, fValueOf, z2, k93Var2, 196656, 0);
                    k93Var2.m6090p(false);
                }
                break;
            case 17:
                ((Integer) obj2).intValue();
                s05.m9507f(i15.m4828F(i | 1), (w73) obj3, (k93) obj, (pr3) obj4, (String) obj5, (String) obj6);
                break;
            case 18:
                ((Integer) obj2).getClass();
                m15.m7046g((String) obj3, (String) obj5, (ng0) obj6, (ob5) obj4, (k93) obj, i15.m4828F(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                rn8.m9361b((sn8) obj4, (w73) obj3, (w73) obj5, (y73) obj6, (k93) obj, i15.m4828F(i | 1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0278hf(fj0 fj0Var, int i, hy5 hy5Var, ef5 ef5Var, ef5 ef5Var2) {
        this.f12654i = (byte) 16;
        this.f12655j = fj0Var;
        this.f12656k = i;
        this.f12657l = hy5Var;
        this.f12658m = ef5Var;
        this.f12659n = ef5Var2;
    }

    public /* synthetic */ C0278hf(bh1 bh1Var, Object obj, Object obj2, Object obj3, int i) {
        this.f12654i = (byte) 4;
        this.f12659n = bh1Var;
        this.f12655j = obj;
        this.f12657l = obj2;
        this.f12658m = obj3;
        this.f12656k = i;
    }

    public /* synthetic */ C0278hf(o09 o09Var, ef5 ef5Var, ob5 ob5Var, bh1 bh1Var, int i) {
        this.f12654i = (byte) 3;
        this.f12655j = o09Var;
        this.f12658m = ef5Var;
        this.f12657l = ob5Var;
        this.f12659n = bh1Var;
        this.f12656k = i;
    }

    public /* synthetic */ C0278hf(j39 j39Var, String str, lh6 lh6Var, int i, y73 y73Var) {
        this.f12654i = (byte) 2;
        this.f12655j = j39Var;
        this.f12657l = str;
        this.f12658m = lh6Var;
        this.f12656k = i;
        this.f12659n = y73Var;
    }

    public /* synthetic */ C0278hf(Object obj, w73 w73Var, w73 w73Var2, i83 i83Var, int i, byte b) {
        this.f12654i = b;
        this.f12657l = obj;
        this.f12655j = w73Var;
        this.f12658m = w73Var2;
        this.f12659n = i83Var;
        this.f12656k = i;
    }

    public /* synthetic */ C0278hf(Object obj, Object obj2, Object obj3, w73 w73Var, int i, byte b) {
        this.f12654i = b;
        this.f12657l = obj;
        this.f12658m = obj2;
        this.f12659n = obj3;
        this.f12655j = w73Var;
        this.f12656k = i;
    }

    public /* synthetic */ C0278hf(Object obj, Object obj2, Object obj3, ob5 ob5Var, int i, byte b) {
        this.f12654i = b;
        this.f12655j = obj;
        this.f12658m = obj2;
        this.f12659n = obj3;
        this.f12657l = ob5Var;
        this.f12656k = i;
    }

    public /* synthetic */ C0278hf(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.f12654i = b;
        this.f12655j = obj;
        this.f12657l = obj2;
        this.f12658m = obj3;
        this.f12659n = obj4;
        this.f12656k = i;
    }

    public /* synthetic */ C0278hf(String str, y73 y73Var, w73 w73Var, if4 if4Var, int i) {
        this.f12654i = (byte) 12;
        this.f12657l = str;
        this.f12658m = y73Var;
        this.f12655j = w73Var;
        this.f12659n = if4Var;
        this.f12656k = i;
    }
}
