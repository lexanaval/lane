package p000;

/* JADX INFO: renamed from: dc */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0128dc implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5821i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ yi4 f5822j;

    public /* synthetic */ C0128dc(yi4 yi4Var, byte b) {
        this.f5821i = b;
        this.f5822j = yi4Var;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x01be  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f5821i;
        boolean z = true;
        int i = -1;
        yi4 yi4Var = this.f5822j;
        switch (b) {
            case 0:
                return Integer.valueOf(yi4Var.m12645i());
            case 1:
                ri4 ri4VarM12646j = yi4Var.m12646j();
                si4 si4Var = (si4) xb1.m12068s0(ri4VarM12646j.f30566l);
                i = si4Var != null ? si4Var.f32344a : -1;
                if (i < 0 || i < ri4VarM12646j.f30569o - 5) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                yi4Var.m12644h();
                return Integer.valueOf(yi4Var.m12645i());
            case 3:
                si4 si4Var2 = (si4) xb1.m12068s0(yi4Var.m12646j().f30566l);
                if (si4Var2 != null) {
                    i = si4Var2.f32344a;
                }
                return Integer.valueOf(i);
            case 4:
                yi4Var.m12644h();
                return Integer.valueOf(yi4Var.m12645i());
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return Integer.valueOf(yi4Var.m12645i() + yi4Var.m12644h());
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                yi4Var.m12644h();
                return Integer.valueOf(yi4Var.m12645i());
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return Integer.valueOf(yi4Var.m12645i());
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return Integer.valueOf(yi4Var.m12645i());
            case 9:
                return Integer.valueOf(yi4Var.m12645i() + yi4Var.m12644h());
            case 10:
                if (yi4Var.f41921j.mo2590a()) {
                    return null;
                }
                return new ox5(Integer.valueOf(yi4Var.m12644h()), Integer.valueOf(yi4Var.m12645i()));
            case 11:
                si4 si4Var3 = (si4) xb1.m12068s0(yi4Var.m12646j().f30566l);
                return Integer.valueOf(si4Var3 != null ? si4Var3.f32344a : 0);
            case 12:
                return Integer.valueOf(yi4Var.m12646j().f30569o);
            case 13:
                return Integer.valueOf(((ri4) yi4Var.f41917f.getValue()).f30565k);
            case 14:
                yi4Var.m12644h();
                return Integer.valueOf(yi4Var.m12645i());
            case 15:
                if (yi4Var.m12644h() <= 0 && yi4Var.m12645i() <= 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 16:
                if (yi4Var.m12644h() <= 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 17:
                return Integer.valueOf(yi4Var.m12645i() + yi4Var.m12644h());
            case 18:
                return Integer.valueOf(yi4Var.m12645i() + yi4Var.m12644h());
            case 19:
                return Integer.valueOf(yi4Var.m12645i() + yi4Var.m12644h());
            case 20:
                return Boolean.valueOf(yi4Var.f41921j.mo2590a());
            case 21:
                if (!yi4Var.mo2592c() && !yi4Var.mo2593d()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 22:
                yi4Var.m12644h();
                return Integer.valueOf(yi4Var.m12645i());
            case 23:
                return Integer.valueOf(yi4Var.m12645i());
            case 24:
                return Integer.valueOf(yi4Var.m12644h() > 0 ? Integer.MAX_VALUE : yi4Var.m12645i());
            case 25:
                si4 si4Var4 = (si4) xb1.m12068s0(yi4Var.m12646j().f30566l);
                if (si4Var4 != null) {
                    i = si4Var4.f32344a;
                }
                return Integer.valueOf(i);
            case 26:
                si4 si4Var5 = (si4) xb1.m12068s0(yi4Var.m12646j().f30566l);
                if (si4Var5 != null) {
                    i = si4Var5.f32344a;
                }
                return Integer.valueOf(i);
            case 27:
                yi4Var.m12644h();
                return Integer.valueOf(yi4Var.m12645i());
            case 28:
                return Integer.valueOf(yi4Var.m12645i() + yi4Var.m12644h());
            default:
                return Float.valueOf(yi4Var.m12644h() <= 0 ? nv4.m7751j(yi4Var.m12645i() / 90.0f, 0.0f, 1.0f) : 1.0f);
        }
    }
}
