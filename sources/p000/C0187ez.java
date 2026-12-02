package p000;

/* JADX INFO: renamed from: ez */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0187ez implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8602i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f8603j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f8604k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0039az f8605l;

    public /* synthetic */ C0187ez(w73 w73Var, float f, C0039az c0039az, int i, byte b) {
        this.f8602i = b;
        this.f8603j = w73Var;
        this.f8604k = f;
        this.f8605l = c0039az;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f8602i;
        dc9 dc9Var = dc9.f5870a;
        C0039az c0039az = this.f8605l;
        float f = this.f8604k;
        w73 w73Var = this.f8603j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                AbstractC0298hz.m4732a(w73Var, f, c0039az, k93Var, i15.m4828F(1));
                break;
            default:
                AbstractC0298hz.m4735d(w73Var, f, c0039az, k93Var, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }
}
