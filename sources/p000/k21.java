package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k21 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17159i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f17160j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f17161k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ob5 f17162l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f17163m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f17164n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f17165o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f17166p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f17167q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ i83 f17168r;

    public /* synthetic */ k21(w73 w73Var, ob5 ob5Var, boolean z, k78 k78Var, g21 g21Var, wy0 wy0Var, iw5 iw5Var, bh1 bh1Var, int i) {
        this.f17160j = w73Var;
        this.f17162l = ob5Var;
        this.f17161k = z;
        this.f17164n = k78Var;
        this.f17165o = g21Var;
        this.f17166p = wy0Var;
        this.f17167q = iw5Var;
        this.f17168r = bh1Var;
        this.f17163m = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f17159i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f17163m;
        i83 i83Var = this.f17168r;
        Object obj3 = this.f17167q;
        Object obj4 = this.f17166p;
        Object obj5 = this.f17165o;
        Object obj6 = this.f17164n;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i | 1);
                o99.m7861g(this.f17160j, this.f17162l, this.f17161k, (k78) obj6, (g21) obj5, (wy0) obj4, (iw5) obj3, (bh1) i83Var, (k93) obj, iM4828F);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(i | 1);
                u68.m10643b((String) obj6, (String) obj5, (nb3) obj4, this.f17160j, (String) obj3, this.f17161k, (w73) i83Var, this.f17162l, (k93) obj, iM4828F2);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ k21(String str, String str2, nb3 nb3Var, w73 w73Var, String str3, boolean z, w73 w73Var2, ob5 ob5Var, int i) {
        this.f17164n = str;
        this.f17165o = str2;
        this.f17166p = nb3Var;
        this.f17160j = w73Var;
        this.f17167q = str3;
        this.f17161k = z;
        this.f17168r = w73Var2;
        this.f17162l = ob5Var;
        this.f17163m = i;
    }
}
