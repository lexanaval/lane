package p000;

/* JADX INFO: renamed from: qp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0620qp implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f29168i = 4;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f29169j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f29170k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f29171l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ i83 f29172m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0620qp(eb2 eb2Var, boolean z, w73 w73Var, int i) {
        this.f29169j = eb2Var;
        this.f29171l = z;
        this.f29172m = w73Var;
        this.f29170k = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f29168i;
        byte b2 = this.f29170k;
        boolean z = this.f29171l;
        dc9 dc9Var = dc9.f5870a;
        i83 i83Var = this.f29172m;
        Object obj3 = this.f29169j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(b2 | 1);
                ds7.m2491j(iM4828F, (w73) i83Var, (k93) obj, (ob5) obj3, z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                AbstractC0298hz.m4734c((ob5) obj3, (bh1) i83Var, (k93) obj, i15.m4828F(b2 | 1), z ? 1 : 0);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(1);
                a52.m122a((String) obj3, this.f29171l, (w73) i83Var, (k93) obj, iM4828F2, this.f29170k);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iM4828F3 = i15.m4828F(1);
                lk2.m6865c((String) obj3, (zq0) i83Var, this.f29171l, (k93) obj, iM4828F3, this.f29170k);
                break;
            default:
                ((Integer) obj2).getClass();
                cq5.m2053a((eb2) obj3, z, (w73) i83Var, (k93) obj, i15.m4828F(b2 | 1));
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0620qp(w73 w73Var, boolean z, ob5 ob5Var, int i) {
        this.f29169j = ob5Var;
        this.f29172m = w73Var;
        this.f29171l = z;
        this.f29170k = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0620qp(ob5 ob5Var, bh1 bh1Var, int i, int i2) {
        this.f29169j = ob5Var;
        this.f29172m = bh1Var;
        this.f29170k = i;
        this.f29171l = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0620qp(String str, zq0 zq0Var, boolean z, int i, int i2) {
        this.f29169j = str;
        this.f29172m = zq0Var;
        this.f29171l = z;
        this.f29170k = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0620qp(String str, boolean z, w73 w73Var, int i, int i2) {
        this.f29169j = str;
        this.f29171l = z;
        this.f29172m = w73Var;
        this.f29170k = i2;
    }
}
