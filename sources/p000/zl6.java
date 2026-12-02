package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zl6 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43566i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f43567j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f43568k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f43569l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ob5 f43570m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ i83 f43571n;

    public /* synthetic */ zl6(boolean z, boolean z2, boolean z3, i83 i83Var, ob5 ob5Var, int i, byte b) {
        this.f43566i = b;
        this.f43567j = z;
        this.f43568k = z2;
        this.f43569l = z3;
        this.f43571n = i83Var;
        this.f43570m = ob5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f43566i;
        dc9 dc9Var = dc9.f5870a;
        i83 i83Var = this.f43571n;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(24577);
                sd5.m9728a(this.f43567j, this.f43568k, this.f43569l, (y73) i83Var, this.f43570m, (k93) obj, iM4828F);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(1);
                ko9.m6365a(this.f43567j, this.f43568k, this.f43569l, (w73) i83Var, this.f43570m, (k93) obj, iM4828F2);
                break;
        }
        return dc9Var;
    }
}
