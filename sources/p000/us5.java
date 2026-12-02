package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class us5 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36078i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f36079j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ short f36080k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f36081l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f36082m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ us5(v27 v27Var, boolean z, y73 y73Var, int i) {
        this.f36081l = v27Var;
        this.f36079j = z;
        this.f36082m = y73Var;
        this.f36080k = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f36078i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f36082m;
        Object obj4 = this.f36081l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(3457);
                y95.m12530h((String) obj4, (lx8) obj3, this.f36080k, this.f36079j, (k93) obj, iM4828F);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(this.f36080k | 1);
                k97.m6108g((v27) obj4, this.f36079j, (y73) obj3, (k93) obj, iM4828F2);
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ us5(String str, lx8 lx8Var, int i, boolean z, int i2) {
        this.f36081l = str;
        this.f36082m = lx8Var;
        this.f36080k = i;
        this.f36079j = z;
    }
}
