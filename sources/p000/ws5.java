package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ws5 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39196i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f39197j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ y73 f39198k;

    public /* synthetic */ ws5(String str, y73 y73Var, int i, byte b) {
        this.f39196i = b;
        this.f39197j = str;
        this.f39198k = y73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f39196i;
        dc9 dc9Var = dc9.f5870a;
        y73 y73Var = this.f39198k;
        String str = this.f39197j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                y95.m12526d(str, y73Var, k93Var, i15.m4828F(1));
                break;
            default:
                x57.m11886h(str, y73Var, k93Var, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }
}
