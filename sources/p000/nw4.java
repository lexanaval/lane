package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nw4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f24483i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f24484j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ xi5 f24485k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0715t8 f24486l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ef5 f24487m;

    public /* synthetic */ nw4(String str, xi5 xi5Var, C0715t8 c0715t8, ef5 ef5Var, byte b) {
        this.f24483i = b;
        this.f24484j = str;
        this.f24485k = xi5Var;
        this.f24486l = c0715t8;
        this.f24487m = ef5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f24483i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f24487m;
        C0715t8 c0715t8 = this.f24486l;
        xi5 xi5Var = this.f24485k;
        String str = this.f24484j;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                str2.getClass();
                fy4.m3720F(xi5Var, c0715t8, ef5Var, str2, new C0563p5(EnumC0309i9.f14082n, str));
                break;
            case 1:
                String str3 = (String) obj;
                str3.getClass();
                fy4.m3719E(xi5Var, c0715t8, ef5Var, str3, new C0563p5(EnumC0309i9.f14082n, str));
                break;
            case 2:
                String str4 = (String) obj;
                str4.getClass();
                fy4.m3720F(xi5Var, c0715t8, ef5Var, str4, new C0563p5(EnumC0309i9.f14083o, str));
                break;
            case 3:
                String str5 = (String) obj;
                str5.getClass();
                fy4.m3719E(xi5Var, c0715t8, ef5Var, str5, new C0563p5(EnumC0309i9.f14083o, str));
                break;
            case 4:
                C0563p5 c0563p5 = (C0563p5) obj;
                c0563p5.getClass();
                fy4.m3720F(xi5Var, c0715t8, ef5Var, str, c0563p5);
                break;
            default:
                C0563p5 c0563p6 = (C0563p5) obj;
                c0563p6.getClass();
                fy4.m3719E(xi5Var, c0715t8, ef5Var, str, c0563p6);
                break;
        }
        return dc9Var;
    }
}
