package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xw3 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40982i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f40983j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f40984k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ y73 f40985l;

    public /* synthetic */ xw3(String str, w73 w73Var, y73 y73Var, int i, byte b) {
        this.f40982i = b;
        this.f40983j = str;
        this.f40984k = w73Var;
        this.f40985l = y73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f40982i;
        dc9 dc9Var = dc9.f5870a;
        y73 y73Var = this.f40985l;
        w73 w73Var = this.f40984k;
        String str = this.f40983j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                e65.m2785i(str, w73Var, y73Var, k93Var, i15.m4828F(1));
                break;
            default:
                e65.m2784h(str, w73Var, y73Var, k93Var, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }
}
