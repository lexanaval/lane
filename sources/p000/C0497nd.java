package p000;

import java.util.List;

/* JADX INFO: renamed from: nd */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0497nd implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23666i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f23667j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f23668k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f23669l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ w73 f23670m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ w73 f23671n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f23672o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f23673p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f23674q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f23675r;

    public /* synthetic */ C0497nd(C0943ze c0943ze, boolean z, w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, boolean z2, boolean z3, int i) {
        this.f23673p = c0943ze;
        this.f23667j = z;
        this.f23670m = w73Var;
        this.f23671n = w73Var2;
        this.f23674q = w73Var3;
        this.f23675r = w73Var4;
        this.f23668k = z2;
        this.f23669l = z3;
        this.f23672o = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f23666i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f23672o;
        Object obj3 = this.f23675r;
        Object obj4 = this.f23674q;
        Object obj5 = this.f23673p;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i | 1);
                AbstractC0498ne.m7472b((C0943ze) obj5, this.f23667j, this.f23670m, this.f23671n, (w73) obj4, (w73) obj3, this.f23668k, this.f23669l, (k93) obj, iM4828F);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(i | 1);
                yh3.m12637b((List) obj5, (List) obj4, this.f23667j, this.f23668k, this.f23669l, (jg8) obj3, this.f23670m, this.f23671n, (k93) obj, iM4828F2);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0497nd(List list, List list2, boolean z, boolean z2, boolean z3, jg8 jg8Var, w73 w73Var, w73 w73Var2, int i) {
        this.f23673p = list;
        this.f23674q = list2;
        this.f23667j = z;
        this.f23668k = z2;
        this.f23669l = z3;
        this.f23675r = jg8Var;
        this.f23670m = w73Var;
        this.f23671n = w73Var2;
        this.f23672o = i;
    }
}
