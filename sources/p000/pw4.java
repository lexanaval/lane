package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pw4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28015i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ xi5 f28016j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0715t8 f28017k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ef5 f28018l;

    public /* synthetic */ pw4(xi5 xi5Var, C0715t8 c0715t8, ef5 ef5Var, byte b) {
        this.f28015i = b;
        this.f28016j = xi5Var;
        this.f28017k = c0715t8;
        this.f28018l = ef5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f28015i;
        ef5 ef5Var = this.f28018l;
        C0715t8 c0715t8 = this.f28017k;
        dc9 dc9Var = dc9.f5870a;
        xi5 xi5Var = this.f28016j;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                fy4.m3720F(xi5Var, c0715t8, ef5Var, str, new C0563p5(EnumC0309i9.f14079k));
                break;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                fy4.m3719E(xi5Var, c0715t8, ef5Var, str2, new C0563p5(EnumC0309i9.f14079k));
                break;
            case 2:
                String str3 = (String) obj;
                str3.getClass();
                fy4.m3725K(xi5Var, c0715t8, ef5Var, str3, new C0563p5(EnumC0309i9.f14079k));
                break;
            case 3:
                String str4 = (String) obj;
                str4.getClass();
                fy4.m3725K(xi5Var, c0715t8, ef5Var, str4, new C0563p5(EnumC0309i9.f14085q));
                break;
            case 4:
                String str5 = (String) obj;
                str5.getClass();
                fy4.m3719E(xi5Var, c0715t8, ef5Var, str5, new C0563p5(EnumC0309i9.f14085q));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                String str6 = (String) obj;
                str6.getClass();
                fy4.m3719E(xi5Var, c0715t8, ef5Var, str6, new C0563p5(EnumC0309i9.f14085q));
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0568pa c0568pa = (C0568pa) obj;
                c0568pa.getClass();
                fy4.m3720F(xi5Var, c0715t8, ef5Var, c0568pa.f26978a, new C0563p5(EnumC0309i9.f14085q));
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                String str7 = (String) obj;
                str7.getClass();
                fy4.m3719E(xi5Var, c0715t8, ef5Var, str7, new C0563p5(EnumC0309i9.f14079k));
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                C0568pa c0568pa2 = (C0568pa) obj;
                c0568pa2.getClass();
                fy4.m3720F(xi5Var, c0715t8, ef5Var, c0568pa2.f26978a, new C0563p5(EnumC0309i9.f14085q));
                break;
            default:
                wc4 wc4Var = (wc4) obj;
                wc4Var.getClass();
                String str8 = wc4Var.f38513a;
                C0563p5 c0563p5 = new C0563p5(EnumC0309i9.f14085q);
                String string = nl8.m7639L0(wc4Var.f38520h).toString();
                if (nl8.m7654p0(string)) {
                    string = null;
                }
                fy4.m3721G(this.f28017k, this.f28018l, EnumC0527o6.f24869m, str8, c0563p5, new qw4((Object) xi5Var, (Object) str8, (Object) string, (byte) 2));
                break;
        }
        return dc9Var;
    }
}
