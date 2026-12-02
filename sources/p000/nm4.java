package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nm4 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f24060i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f24061j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob5 f24062k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f24063l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f24064m;

    public /* synthetic */ nm4(String str, ob5 ob5Var, boolean z, int i, byte b) {
        this.f24060i = b;
        this.f24061j = str;
        this.f24062k = ob5Var;
        this.f24063l = z;
        this.f24064m = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f24060i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f24064m;
        boolean z = this.f24063l;
        ob5 ob5Var = this.f24062k;
        String str = this.f24061j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                qm4.m8774e(str, ob5Var, z, k93Var, i15.m4828F(i2));
                break;
            case 1:
                qm4.m8774e(str, ob5Var, z, k93Var, i15.m4828F(i2));
                break;
            default:
                hq6.m4694z(str, ob5Var, z, k93Var, i15.m4828F(i2));
                break;
        }
        return dc9Var;
    }
}
