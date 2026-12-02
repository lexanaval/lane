package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eq5 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8204i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ es6 f8205j;

    public /* synthetic */ eq5(es6 es6Var, byte b) {
        this.f8204i = b;
        this.f8205j = es6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        Integer numValueOf;
        String str;
        String str2;
        byte b = this.f8204i;
        int iM4838h = 0;
        int iM11194h = 0;
        es6 es6Var = this.f8205j;
        ix3 ix3Var = (ix3) obj;
        ix3 ix3Var2 = (ix3) obj2;
        switch (b) {
            case 0:
                j39 j39Var = (j39) ix3Var.f15338b;
                j39 j39Var2 = (j39) ix3Var2.f15338b;
                switch (es6Var.ordinal()) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                        iM4838h = i15.m4838h(i15.m4823A(j39Var.f15653c), i15.m4823A(j39Var2.f15653c), es6Var == es6.f8338m);
                        break;
                    case 3:
                    case 4:
                        iM4838h = i15.m4838h(i15.m4823A(j39Var.f15654d), i15.m4823A(j39Var2.f15654d), es6Var == es6.f8339n);
                        break;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        iM4838h = i15.m4838h(i15.m4856z(j39Var.f15656f), i15.m4856z(j39Var2.f15656f), es6Var == es6.f8340o);
                        break;
                    default:
                        fr2.m3615n();
                        return null;
                }
                numValueOf = iM4838h != 0 ? Integer.valueOf(iM4838h) : null;
                return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : z14.m12820t(ix3Var.f15337a, ix3Var2.f15337a));
            case 1:
                eb2 eb2Var = (eb2) ix3Var.f15338b;
                za4 za4Var = eb2Var.f7414d;
                if (za4Var == null || (str = za4Var.f43072a) == null) {
                    str = eb2Var.f7411a.f16353c;
                }
                String strM4823A = i15.m4823A(str);
                eb2 eb2Var2 = (eb2) ix3Var2.f15338b;
                za4 za4Var2 = eb2Var2.f7414d;
                if (za4Var2 == null || (str2 = za4Var2.f43072a) == null) {
                    str2 = eb2Var2.f7411a.f16353c;
                }
                int iM4838h2 = i15.m4838h(strM4823A, i15.m4823A(str2), es6Var == es6.f8338m);
                numValueOf = iM4838h2 != 0 ? Integer.valueOf(iM4838h2) : null;
                return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : z14.m12820t(ix3Var.f15337a, ix3Var2.f15337a));
            default:
                j39 j39Var3 = (j39) ix3Var.f15338b;
                j39 j39Var4 = (j39) ix3Var2.f15338b;
                switch (es6Var.ordinal()) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                        iM11194h = vz4.m11194h(vz4.m11170I(j39Var3.f15653c), vz4.m11170I(j39Var4.f15653c), es6Var == es6.f8338m);
                        break;
                    case 3:
                    case 4:
                        iM11194h = vz4.m11194h(vz4.m11170I(j39Var3.f15654d), vz4.m11170I(j39Var4.f15654d), es6Var == es6.f8339n);
                        break;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        iM11194h = vz4.m11194h(vz4.m11169H(j39Var3.f15656f), vz4.m11169H(j39Var4.f15656f), es6Var == es6.f8340o);
                        break;
                    default:
                        fr2.m3615n();
                        return null;
                }
                numValueOf = iM11194h != 0 ? Integer.valueOf(iM11194h) : null;
                return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : z14.m12820t(ix3Var.f15337a, ix3Var2.f15337a));
        }
    }
}
