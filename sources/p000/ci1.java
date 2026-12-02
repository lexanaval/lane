package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ci1 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public int f4326k;

    /* JADX INFO: renamed from: l */
    public int f4327l;

    /* JADX INFO: renamed from: m */
    public int f4328m;

    /* JADX INFO: renamed from: n */
    public boolean f4329n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ nn1 f4330o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ di1 f4331p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci1(di1 di1Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f4331p = di1Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((ci1) mo6u((nn1) obj2, (b48) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        ci1 ci1Var = new ci1(this.f4331p, nn1Var);
        ci1Var.f4330o = (nn1) obj;
        return ci1Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        b48 b48Var;
        int i;
        int i2;
        int i3;
        String strM10167j;
        int i4;
        int i5;
        String str;
        di1 di1Var = this.f4331p;
        pe5 pe5Var = di1Var.f6180i;
        be5 be5Var = di1Var.f6182k;
        boolean z = this.f4329n;
        if (!z) {
            yy4.m12769w(obj);
            b48Var = (b48) this.f4330o;
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.f4328m;
            i2 = this.f4327l;
            i3 = this.f4326k;
            b48Var = (b48) this.f4330o;
            yy4.m12769w(obj);
        }
        if (i3 >= Math.min(di1Var.f6183l + 10, be5Var.f2555b)) {
            return dc9.f5870a;
        }
        int i6 = i3 + 1;
        int iM1124c = be5Var.m1124c(i3);
        switch (iM1124c) {
            case 0:
                strM10167j = "up";
                break;
            case 1:
                Object objM8399g = pe5Var.m8399g(i2);
                i2++;
                strM10167j = "down " + objM8399g;
                break;
            case 2:
                strM10167j = tc5.m10167j(be5Var.m1124c(i6), be5Var.m1124c(i3 + 2), "remove ", " ");
                i6 = i3 + 3;
                break;
            case 3:
                int iM1124c2 = be5Var.m1124c(i6);
                int iM1124c3 = be5Var.m1124c(i3 + 2);
                int iM1124c4 = be5Var.m1124c(i3 + 3);
                StringBuilder sbM10178u = tc5.m10178u("move ", iM1124c2, " ", iM1124c3, " ");
                sbM10178u.append(iM1124c4);
                strM10167j = sbM10178u.toString();
                i6 = i3 + 4;
                break;
            case 4:
                strM10167j = "clear";
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                i4 = i3 + 2;
                int iM1124c5 = be5Var.m1124c(i6);
                i5 = i2 + 1;
                str = "insertBottomUp " + iM1124c5 + " " + pe5Var.m8399g(i2);
                int i7 = i4;
                strM10167j = str;
                i6 = i7;
                i2 = i5;
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                i4 = i3 + 2;
                int iM1124c6 = be5Var.m1124c(i6);
                i5 = i2 + 1;
                str = "insertTopDown " + iM1124c6 + " " + pe5Var.m8399g(i2);
                int i8 = i4;
                strM10167j = str;
                i6 = i8;
                i2 = i5;
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                Object objM8399g2 = pe5Var.m8399g(i2);
                objM8399g2.getClass();
                o99.m7877w(2, objM8399g2);
                i2 += 2;
                strM10167j = "apply " + ((m83) objM8399g2);
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                strM10167j = "reuse " + di1Var.f6181j.m8399g(i);
                i++;
                break;
            case 9:
                strM10167j = "recompose pending";
                break;
            default:
                strM10167j = ov6.m8185m(iM1124c, "unknown op: ");
                break;
        }
        this.f4330o = b48Var;
        this.f4326k = i6;
        this.f4327l = i2;
        this.f4328m = i;
        this.f4329n = true;
        b48Var.m912d(this, i3 + ": " + strM10167j);
        return ap1.f1423i;
    }
}
