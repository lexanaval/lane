package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v53 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36614i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ u73 f36615j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ j39 f36616k;

    public /* synthetic */ v53(u73 u73Var, j39 j39Var, byte b) {
        this.f36614i = b;
        this.f36615j = u73Var;
        this.f36616k = j39Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f36614i;
        dc9 dc9Var = dc9.f5870a;
        j39 j39Var = this.f36616k;
        u73 u73Var = this.f36615j;
        switch (b) {
            case 0:
                u73Var.f35236h.m302f(new kh7(EnumC0527o6.f24866j, j39Var.f15651a, j39Var.f15652b, j39Var.f15653c));
                break;
            default:
                String str = j39Var.f15651a;
                str.getClass();
                e65.m2776G(r00.m9066R(u73Var), null, null, new t73(u73Var, str, null, (byte) 0), 3);
                break;
        }
        return dc9Var;
    }
}
