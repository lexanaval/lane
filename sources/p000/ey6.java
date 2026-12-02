package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ey6 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8590i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f8591j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f8592k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f8593l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f8594m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f8595n;

    public /* synthetic */ ey6(int i, String str, jg8 jg8Var, ob5 ob5Var, float f, int i2) {
        this.f8592k = i;
        this.f8593l = str;
        this.f8594m = jg8Var;
        this.f8595n = ob5Var;
        this.f8591j = f;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f8590i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f8595n;
        Object obj4 = this.f8594m;
        Object obj5 = this.f8593l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(1);
                fy6.m3838a(this.f8592k, (String) obj5, (jg8) obj4, (ob5) obj3, this.f8591j, (k93) obj, iM4828F);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(this.f8592k | 1);
                ji7.m5715b((ni7) obj5, (oi7) obj4, (w73) obj3, this.f8591j, (k93) obj, iM4828F2);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ ey6(ni7 ni7Var, oi7 oi7Var, w73 w73Var, float f, int i) {
        this.f8593l = ni7Var;
        this.f8594m = oi7Var;
        this.f8595n = w73Var;
        this.f8591j = f;
        this.f8592k = i;
    }
}
