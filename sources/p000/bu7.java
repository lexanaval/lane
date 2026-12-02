package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bu7 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3260i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f3261j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f3262k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f3263l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f3264m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f3265n;

    public /* synthetic */ bu7(eq9 eq9Var, int i, l36 l36Var, int i2, u15 u15Var) {
        this.f3263l = eq9Var;
        this.f3261j = i;
        this.f3264m = l36Var;
        this.f3262k = i2;
        this.f3265n = u15Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f3260i;
        int i = this.f3262k;
        int i2 = this.f3261j;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f3265n;
        Object obj3 = this.f3264m;
        Object obj4 = this.f3263l;
        switch (b) {
            case 0:
                l36[] l36VarArr = (l36[]) obj4;
                cu7 cu7Var = (cu7) obj3;
                int[] iArr = (int[]) obj2;
                k36 k36Var = (k36) obj;
                int length = l36VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    l36 l36Var = l36VarArr[i3];
                    int i5 = i4 + 1;
                    l36Var.getClass();
                    Object objMo31y = l36Var.mo31y();
                    zt7 zt7Var = objMo31y instanceof zt7 ? (zt7) objMo31y : null;
                    z14 z14Var = zt7Var != null ? zt7Var.f43928c : null;
                    int i6 = this.f3261j;
                    k36Var.m6007f(l36Var, iArr[i4], z14Var != null ? z14Var.mo582h(i6, l36Var.f19044j, ce4.f4130i, l36Var, this.f3262k) : cu7Var.f5117b.m6999a(l36Var.f19044j, i6), 0.0f);
                    i3++;
                    i4 = i5;
                }
                break;
            case 1:
                l36 l36Var2 = (l36) obj3;
                k36.m5997i((k36) obj, l36Var2, ((p04) ((eq9) obj4).f8215y.mo5o(new x04((((long) (i2 - l36Var2.f19043i)) << 32) | (((long) (i - l36Var2.f19044j)) & 4294967295L)), ((u15) obj2).getLayoutDirection())).f26552a);
                break;
            default:
                String str = (String) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/platforms/artist");
                if (str != null) {
                    k15.m5961r(ho3Var, "artistId", str);
                }
                k15.m5961r(ho3Var, "page", String.valueOf(i2));
                k15.m5961r(ho3Var, "pageSize", String.valueOf(i));
                cf3 cf3Var = ho3Var.f13110c;
                if (str2 != null) {
                    cf3Var.m5282S0("If-None-Match", str2);
                }
                if (str3 != null) {
                    cf3Var.m5282S0("Authorization", str3);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ bu7(tx9 tx9Var, String str, int i, int i2, String str2, String str3) {
        this.f3263l = str;
        this.f3261j = i;
        this.f3262k = i2;
        this.f3264m = str2;
        this.f3265n = str3;
    }

    public /* synthetic */ bu7(l36[] l36VarArr, cu7 cu7Var, int i, int i2, int[] iArr) {
        this.f3263l = l36VarArr;
        this.f3264m = cu7Var;
        this.f3261j = i;
        this.f3262k = i2;
        this.f3265n = iArr;
    }
}
