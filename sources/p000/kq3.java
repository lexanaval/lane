package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kq3 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18471i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f18472j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob5 f18473k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ long f18474l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f18475m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ byte f18476n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f18477o;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kq3(Object obj, String str, ob5 ob5Var, long j, int i, int i2, byte b) {
        this.f18471i = b;
        this.f18477o = obj;
        this.f18472j = str;
        this.f18473k = ob5Var;
        this.f18474l = j;
        this.f18475m = i;
        this.f18476n = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f18471i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f18475m;
        Object obj3 = this.f18477o;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i | 1);
                lq3.m6935a((pr3) obj3, this.f18472j, this.f18473k, this.f18474l, (k93) obj, iM4828F, this.f18476n);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(i | 1);
                lq3.m6936b((lx5) obj3, this.f18472j, this.f18473k, this.f18474l, (k93) obj, iM4828F2, this.f18476n);
                break;
        }
        return dc9Var;
    }
}
