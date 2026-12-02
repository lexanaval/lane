package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dk6 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f6294i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f6295j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f6296k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ef5 f6297l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f6298m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ef5 f6299n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f6300o;

    public dk6(zz6 zz6Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5) {
        this.f6298m = zz6Var;
        this.f6295j = ef5Var;
        this.f6296k = ef5Var2;
        this.f6297l = ef5Var3;
        this.f6299n = ef5Var4;
        this.f6300o = ef5Var5;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        sz6 sz6VarM13190C;
        byte b = this.f6294i;
        Object obj2 = this.f6300o;
        ef5 ef5Var = this.f6297l;
        ef5 ef5Var2 = this.f6296k;
        ef5 ef5Var3 = this.f6295j;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f6298m;
        switch (b) {
            case 0:
                ox5 ox5Var = (ox5) obj;
                hy5 hy5Var = (hy5) this.f6299n;
                int iIntValue = ((Number) ox5Var.f26456i).intValue();
                int iIntValue2 = ((Number) ox5Var.f26457j).intValue();
                ak7 ak7Var = (ak7) obj3;
                int i = ak7Var.f987i;
                if (iIntValue < i) {
                    hy5Var.m4728i(hy5Var.m4727h() + 1);
                    ef5Var3.setValue(null);
                } else if (iIntValue > i && iIntValue2 >= ((Number) ef5Var2.getValue()).intValue() + iIntValue) {
                    Float f = (Float) ef5Var3.getValue();
                    if (f != null) {
                        ((iq6) ((w73) ef5Var.getValue()).mo240b()).m5240a((yi4) obj2, f.floatValue());
                    }
                } else if (iIntValue <= ak7Var.f987i) {
                }
                ak7Var.f987i = iIntValue;
                break;
            default:
                sz6 sz6Var = (sz6) obj;
                zz6 zz6Var = (zz6) obj3;
                if (((Boolean) ef5Var3.getValue()).booleanValue() && sz6Var != null && (sz6VarM13190C = zz6Var.m13190C(sz6Var.f33125a)) != null) {
                    ((w73) ef5Var2.getValue()).mo240b();
                    ((m83) ef5Var.getValue()).mo5o(sz6VarM13190C.f33128d, new C0437lr(zz6Var, sz6VarM13190C, this.f6299n, (ef5) obj2, (byte) 28));
                }
                break;
        }
        return dc9Var;
    }

    public dk6(ak7 ak7Var, hy5 hy5Var, ef5 ef5Var, ef5 ef5Var2, yi4 yi4Var, ef5 ef5Var3) {
        this.f6298m = ak7Var;
        this.f6299n = hy5Var;
        this.f6295j = ef5Var;
        this.f6296k = ef5Var2;
        this.f6300o = yi4Var;
        this.f6297l = ef5Var3;
    }
}
