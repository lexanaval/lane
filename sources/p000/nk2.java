package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nk2 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23981i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f23982j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f23983k;

    public /* synthetic */ nk2(int i, kx0 kx0Var, int i2) {
        this.f23981i = (byte) 0;
        this.f23982j = i;
        this.f23983k = kx0Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f23981i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f23982j;
        Object obj3 = this.f23983k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                sk2.m9884j(i, (kx0) obj3, (k93) obj, i15.m4828F(49));
                break;
            case 1:
                ((Integer) obj2).intValue();
                dz0.m2629I((String) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case 2:
                tf4 tf4Var = (tf4) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    s14 s14VarM12994e = tf4Var.f33890b.f32202U.m12994e(i);
                    ((pf4) s14VarM12994e.f31425c).f27230d.mo272m(vf4.f36993a, Integer.valueOf(i - s14VarM12994e.f31423a), k93Var, 6);
                }
                break;
            case 3:
                ni4 ni4Var = (ni4) obj3;
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var2.m6056W();
                } else {
                    s14 s14VarM12994e2 = ni4Var.f23877b.f22272T.m12994e(i);
                    ((ki4) s14VarM12994e2.f31425c).f17932c.mo272m(ni4Var.f23878c, Integer.valueOf(i - s14VarM12994e2.f31423a), k93Var2, 0);
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                sd5.m9734g((se7) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                sw5 sw5Var = (sw5) obj3;
                k93 k93Var3 = (k93) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    k93Var3.m6056W();
                } else {
                    s14 s14VarM12994e3 = sw5Var.f32976b.f31245T.m12994e(i);
                    ((nw5) s14VarM12994e3.f31425c).f24489b.mo272m(uw5.f36223a, Integer.valueOf(i - s14VarM12994e3.f31423a), k93Var3, 0);
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                tc6 tc6Var = (tc6) obj3;
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                if (i == tc6Var.f33713e) {
                    tc6Var.f33710b.m4325i(fFloatValue);
                }
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ae6 ae6Var = (ae6) obj3;
                float fFloatValue2 = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                if (i == ae6Var.f643j) {
                    ae6Var.f638e.m4325i(nv4.m7751j(fFloatValue2, 0.0f, 1.0f));
                }
                break;
            default:
                ((Integer) obj2).intValue();
                s29.m9560d((f98) obj3, (k93) obj, i15.m4828F(i | 1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ nk2(int i, Object obj, byte b) {
        this.f23981i = b;
        this.f23982j = i;
        this.f23983k = obj;
    }

    public /* synthetic */ nk2(Object obj, int i, byte b) {
        this.f23981i = b;
        this.f23983k = obj;
        this.f23982j = i;
    }
}
