package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g20 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10365i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f10366j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f10367k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f10368l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f10369m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f10370n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g20(re9 re9Var, ob5 ob5Var, float f, int i, int i2) {
        this.f10365i = (byte) 1;
        this.f10370n = re9Var;
        this.f10366j = ob5Var;
        this.f10367k = f;
        this.f10368l = i;
        this.f10369m = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f10365i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f10368l;
        Object obj3 = this.f10366j;
        Object obj4 = this.f10370n;
        switch (b) {
            case 0:
                String str = (String) obj4;
                ob5 ob5Var = (ob5) obj3;
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i | 1);
                n20.m7408b(this.f10367k, iM4828F, this.f10369m, (k93) obj, ob5Var, str);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(i | 1);
                tb1.m10133a((re9) obj4, (ob5) obj3, this.f10367k, (k93) obj, iM4828F2, this.f10369m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F3 = i15.m4828F(i | 1);
                zg6.m12961c((String) obj4, this.f10367k, (Boolean) obj3, (k93) obj, iM4828F3, this.f10369m);
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g20(String str, float f, Object obj, int i, int i2, byte b) {
        this.f10365i = b;
        this.f10370n = str;
        this.f10367k = f;
        this.f10366j = obj;
        this.f10368l = i;
        this.f10369m = i2;
    }
}
