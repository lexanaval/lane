package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pr9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27748i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f27749j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f27750k;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pr9(tx9 tx9Var, int i, String str, byte b) {
        this.f27748i = b;
        this.f27749j = i;
        this.f27750k = str;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f27748i;
        dc9 dc9Var = dc9.f5870a;
        String str = this.f27750k;
        byte b2 = this.f27749j;
        ho3 ho3Var = (ho3) obj;
        switch (b) {
            case 0:
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/users/me/recommendation-feedback");
                k15.m5961r(ho3Var, "limit", String.valueOf((int) b2));
                cf3 cf3Var = ho3Var.f13110c;
                if (str != null) {
                    cf3Var.m5282S0("Authorization", str);
                }
                break;
            default:
                ho3Var.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/feed/recent");
                k15.m5961r(ho3Var, "limit", String.valueOf((int) b2));
                cf3 cf3Var2 = ho3Var.f13110c;
                if (str != null) {
                    cf3Var2.m5282S0("Authorization", str);
                }
                break;
        }
        return dc9Var;
    }
}
