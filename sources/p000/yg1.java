package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yg1 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41828i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f41829j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f41830k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f41831l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f41832m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f41833n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f41834o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f41835p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f41836q;

    public /* synthetic */ yg1(bh1 bh1Var, Object obj, Object obj2, Boolean bool, Object obj3, Object obj4, Object obj5, int i) {
        this.f41828i = (byte) 0;
        this.f41830k = bh1Var;
        this.f41831l = obj;
        this.f41832m = obj2;
        this.f41836q = bool;
        this.f41833n = obj3;
        this.f41834o = obj4;
        this.f41835p = obj5;
        this.f41829j = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f41828i;
        Object obj3 = this.f41835p;
        Object obj4 = this.f41834o;
        Object obj5 = this.f41833n;
        Object obj6 = this.f41832m;
        Object obj7 = this.f41831l;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f41829j;
        Object obj8 = this.f41836q;
        Object obj9 = this.f41830k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i) | 1;
                ((bh1) obj9).m1167j(this.f41831l, this.f41832m, (Boolean) obj8, this.f41833n, this.f41834o, this.f41835p, (k93) obj, iM4828F);
                break;
            case 1:
                ((Integer) obj2).getClass();
                zl5.m13024c((jk4) obj9, (w73) obj7, (y73) obj6, (hm2) obj5, (gs1) obj4, (id0) obj3, (w73) obj8, (k93) obj, i15.m4828F(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                v15.m10892c((l86) obj9, (Integer) obj7, (m83) obj6, (w73) obj5, (y73) obj4, (y73) obj3, (w73) obj8, (k93) obj, i15.m4828F(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                hq6.m4665A((String) obj9, (nb3) obj7, (es6) obj6, (w73) obj5, (w73) obj4, (w73) obj3, (w73) obj8, (k93) obj, i15.m4828F(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                ka5.m6134d((d39) obj9, (c29) obj7, (qz2) obj6, (w73) obj5, (y73) obj4, (w73) obj3, (ob5) obj8, (k93) obj, i15.m4828F(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                de9.m2378b((s97) obj9, (w73) obj7, (w73) obj6, (w73) obj5, (w73) obj4, (w73) obj3, (ng0) obj8, (k93) obj, i15.m4828F(i | 1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ yg1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i, byte b) {
        this.f41828i = b;
        this.f41830k = obj;
        this.f41831l = obj2;
        this.f41832m = obj3;
        this.f41833n = obj4;
        this.f41834o = obj5;
        this.f41835p = obj6;
        this.f41836q = obj7;
        this.f41829j = i;
    }
}
