package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jy3 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17000i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f17001j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f17002k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ w73 f17003l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f17004m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jy3(String str, String str2, w73 w73Var, int i, int i2, byte b) {
        this.f17000i = b;
        this.f17001j = str;
        this.f17002k = str2;
        this.f17003l = w73Var;
        this.f17004m = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f17000i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(1);
                ky3.m6425d(this.f17001j, this.f17002k, this.f17003l, (k93) obj, iM4828F, this.f17004m);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(1);
                qm4.m8778i(this.f17001j, this.f17002k, this.f17003l, (k93) obj, iM4828F2, this.f17004m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F3 = i15.m4828F(1);
                cq5.m2054b(this.f17001j, this.f17002k, this.f17003l, (k93) obj, iM4828F3, this.f17004m);
                break;
        }
        return dc9Var;
    }
}
