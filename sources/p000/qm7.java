package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qm7 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f29003i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f29004j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f29005k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f29006l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f29007m;

    public /* synthetic */ qm7(String str, wo5 wo5Var, int i, vo5 vo5Var) {
        this.f29003i = (byte) 2;
        this.f29005k = str;
        this.f29004j = wo5Var;
        this.f29006l = i;
        this.f29007m = vo5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f29003i;
        boolean z = false;
        Object obj = this.f29007m;
        int i = this.f29006l;
        Object obj2 = this.f29004j;
        String str = this.f29005k;
        switch (b) {
            case 0:
                ef5 ef5Var = (ef5) obj;
                if (((mm7) obj2).f22482g.m5402g() == null) {
                    ((m83) ef5Var.getValue()).mo5o(str, Integer.valueOf(i - 1));
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                ef5 ef5Var2 = (ef5) obj;
                if (((mm7) obj2).f22482g.m5402g() == null) {
                    ((m83) ef5Var2.getValue()).mo5o(str, Integer.valueOf(i + 1));
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                StringBuilder sbM8188p = ov6.m8188p("Can not interpret the string '", str, "' as ");
                sbM8188p.append(((to5) ((wo5) obj2).f39050a.get(i)).f34444b);
                sbM8188p.append(": ");
                sbM8188p.append(((vo5) obj).mo798d());
                return sbM8188p.toString();
        }
    }

    public /* synthetic */ qm7(mm7 mm7Var, String str, int i, ef5 ef5Var, byte b) {
        this.f29003i = b;
        this.f29004j = mm7Var;
        this.f29005k = str;
        this.f29006l = i;
        this.f29007m = ef5Var;
    }
}
