package p000;

/* JADX INFO: renamed from: g8 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0234g8 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10688i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0715t8 f10689j;

    public /* synthetic */ C0234g8(C0715t8 c0715t8, byte b) {
        this.f10688i = b;
        this.f10689j = c0715t8;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f10688i;
        xp2 xp2Var = null;
        boolean z = true;
        dc9 dc9Var = dc9.f5870a;
        C0715t8 c0715t8 = this.f10689j;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                c0715t8.m10108k(str, null);
                return dc9Var;
            case 1:
                fg3 fg3Var = (fg3) obj;
                fg3Var.getClass();
                String str2 = fg3Var.f9350b;
                EnumC0527o6 enumC0527o6 = fg3Var.f9349a;
                C0785v4 c0785v4M10101d = c0715t8.m10101d();
                if (c0785v4M10101d == null) {
                    return null;
                }
                String strM10111n = c0715t8.m10111n();
                String str3 = c0715t8.f33509j;
                long jM10112o = c0715t8.m10112o();
                ri7 ri7Var = fg3Var.f9352d;
                if (ri7Var != null) {
                    strM10111n.getClass();
                    str3.getClass();
                    if (enumC0527o6 == ri7Var.f30603c && str2.equals(ri7Var.f30604d) && !nl8.m7654p0(ri7Var.f30601a)) {
                        xp2Var = new xp2(strM10111n, str3, jM10112o, enumC0527o6, str2, new C0563p5(EnumC0309i9.f14080l), ri7Var.f30601a, 128);
                    }
                    if (xp2Var == null) {
                        xp2Var = new xp2(strM10111n, str3, jM10112o, enumC0527o6, str2, fg3Var.m3502a(), null, 192);
                    }
                } else {
                    xp2Var = new xp2(strM10111n, str3, jM10112o, enumC0527o6, str2, fg3Var.m3502a(), null, 192);
                }
                return new c71(c0785v4M10101d.f36515a, xp2Var, c0785v4M10101d);
            case 2:
                c71 c71Var = (c71) obj;
                c71Var.getClass();
                if (!c0715t8.m10104g(c71Var.f3794b, c71Var.f3795c)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                c71 c71Var2 = (c71) obj;
                c71Var2.getClass();
                if (!c0715t8.m10114q(c71Var2.f3794b, c71Var2.f3795c)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                c71 c71Var3 = (c71) obj;
                c71Var3.getClass();
                c0715t8.m10100c(c71Var3.f3794b, c71Var3.f3795c);
                return dc9Var;
        }
    }
}
