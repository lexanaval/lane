package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o57 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f24856i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ z57 f24857j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ n57 f24858k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ byte f24859l;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ o57(z57 z57Var, n57 n57Var, int i, byte b) {
        this.f24856i = b;
        this.f24857j = z57Var;
        this.f24858k = n57Var;
        this.f24859l = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f24856i;
        dc9 dc9Var = dc9.f5870a;
        byte b2 = this.f24859l;
        n57 n57Var = this.f24858k;
        z57 z57Var = this.f24857j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        int i = b2 | 1;
        switch (b) {
            case 0:
                x57.m11893o(z57Var, n57Var, k93Var, i15.m4828F(i));
                break;
            case 1:
                x57.m11892n(z57Var, n57Var, k93Var, i15.m4828F(i));
                break;
            case 2:
                x57.m11881c(z57Var, n57Var, k93Var, i15.m4828F(i));
                break;
            default:
                x57.m11894p(z57Var, n57Var, k93Var, i15.m4828F(i));
                break;
        }
        return dc9Var;
    }
}
