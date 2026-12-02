package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ps5 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27774i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ it5 f27775j;

    public /* synthetic */ ps5(it5 it5Var, byte b) {
        this.f27774i = b;
        this.f27775j = it5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f27774i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                b45 b45Var = (b45) obj;
                if (b45Var != null) {
                    byte[] bArr = b45Var.f2059a;
                    String str = b45Var.f2060b;
                    it5 it5Var = this.f27775j;
                    it5Var.getClass();
                    bArr.getClass();
                    str.getClass();
                    e65.m2776G(r00.m9066R(it5Var), null, null, new x42((Object) it5Var, (Object) str, (Object) bArr, (nn1) null, (byte) 21), 3);
                }
                break;
            default:
                String str2 = (String) obj;
                str2.getClass();
                String strM10759W = ul8.m10759W(str2, "@", "");
                it5 it5Var2 = this.f27775j;
                mg8 mg8Var = it5Var2.f15176m;
                String strM7661w0 = nl8.m7661w0(strM10759W, "@");
                nn1 nn1Var = null;
                it5Var2.f15174k.m7181m(null, strM7661w0);
                xf8 xf8Var = it5Var2.f15183t;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                if (strM7661w0.equals(it5Var2.f15184u)) {
                    mg8Var.m7181m(null, ng9.f23809a);
                } else if (strM7661w0.length() >= 3) {
                    it5Var2.f15183t = e65.m2776G(r00.m9066R(it5Var2), null, null, new C0092cf(it5Var2, strM7661w0, nn1Var, (byte) 16), 3);
                } else {
                    mg8Var.m7181m(null, new mg9(jd4.m5641b(mc4.f21548X, new Object[0])));
                }
                break;
        }
        return dc9Var;
    }
}
