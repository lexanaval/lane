package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lw4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20483i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ xi5 f20484j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ bi5 f20485k;

    public /* synthetic */ lw4(xi5 xi5Var, bi5 bi5Var, byte b) {
        this.f20483i = b;
        this.f20484j = xi5Var;
        this.f20485k = bi5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f20483i;
        dc9 dc9Var = dc9.f5870a;
        bi5 bi5Var = this.f20485k;
        xi5 xi5Var = this.f20484j;
        switch (b) {
            case 0:
                if (z14.m12812k(xi5Var.f40371b.m5113f(), bi5Var)) {
                    xi5Var.m12196e(fk7.m3566a(ai3.class), false);
                }
                break;
            case 1:
                if (z14.m12812k(xi5Var.f40371b.m5113f(), bi5Var)) {
                    xi5Var.m12195d();
                }
                break;
            case 2:
                xi5Var.getClass();
                if (z14.m12812k(xi5Var.f40371b.m5113f(), bi5Var)) {
                    int i = qi5.f28866m;
                    if (s85.m9673t(bi5Var.f2691j, fk7.m3566a(oh2.class))) {
                        oh2 oh2Var = (oh2) i15.m4827E(bi5Var, fk7.m3566a(oh2.class));
                        if (!oh2Var.f25386b) {
                            xi5.m12192c(xi5Var, oh2.m8014a(oh2Var, true, 5));
                        }
                    }
                }
                break;
            case 3:
                xi5Var.getClass();
                if (z14.m12812k(xi5Var.f40371b.m5113f(), bi5Var)) {
                    int i2 = qi5.f28866m;
                    if (s85.m9673t(bi5Var.f2691j, fk7.m3566a(oh2.class))) {
                        oh2 oh2Var2 = (oh2) i15.m4827E(bi5Var, fk7.m3566a(oh2.class));
                        if (oh2Var2.f25386b) {
                            xi5Var.m12194b(new dx4((byte) 26), oh2.m8014a(oh2Var2, false, 1));
                        }
                    }
                }
                break;
            case 4:
                if (z14.m12812k(xi5Var.f40371b.m5113f(), bi5Var)) {
                    ii5 ii5Var = xi5Var.f40371b;
                    qi5 qi5VarM5114g = ii5Var.m5114g();
                    if (qi5VarM5114g != null) {
                        int i3 = qi5.f28866m;
                        if (s85.m9673t(qi5VarM5114g, fk7.m3566a(cf1.class))) {
                            xi5Var.m12194b(new ei9((byte) 26), fp9.INSTANCE);
                        }
                    }
                    qi5 qi5VarM5114g2 = ii5Var.m5114g();
                    if (qi5VarM5114g2 != null) {
                        int i4 = qi5.f28866m;
                        if (s85.m9673t(qi5VarM5114g2, fk7.m3566a(fp9.class))) {
                            xi5Var.m12194b(new ei9((byte) 27), fo9.INSTANCE);
                        }
                    }
                }
                break;
            default:
                if (z14.m12812k(xi5Var.f40371b.m5113f(), bi5Var)) {
                    xi5Var.m12195d();
                }
                break;
        }
        return dc9Var;
    }
}
