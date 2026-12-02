package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q25 implements p35, xp4 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28262i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ r35 f28263j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f28264k;

    public /* synthetic */ q25(r35 r35Var, int i, byte b) {
        this.f28262i = b;
        this.f28263j = r35Var;
        this.f28264k = i;
    }

    @Override // p000.p35
    /* JADX INFO: renamed from: b */
    public final void mo92b(dq3 dq3Var, int i) {
        byte b = this.f28262i;
        int i2 = this.f28264k;
        r35 r35Var = this.f28263j;
        switch (b) {
            case 0:
                dq3Var.mo1264X(r35Var.f29894c, i, i2);
                break;
            case 1:
            case 3:
            case pv6.STRING_FIELD_NUMBER /* 5 */:
            default:
                dq3Var.mo1277i0(r35Var.f29894c, i, i2);
                break;
            case 2:
                dq3Var.mo1253I(r35Var.f29894c, i, i2);
                break;
            case 4:
                dq3Var.mo1248C(r35Var.f29894c, i, i2);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                dq3Var.mo1250F(r35Var.f29894c, i, i2);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                dq3Var.mo1294s0(r35Var.f29894c, i, i2);
                break;
        }
    }

    @Override // p000.xp4
    /* JADX INFO: renamed from: c */
    public final void mo843c(Object obj) {
        byte b = this.f28262i;
        int i = this.f28264k;
        r35 r35Var = this.f28263j;
        zb6 zb6Var = (zb6) obj;
        switch (b) {
            case 1:
                zb6Var.mo1477t(i, r35Var.f29907p.f6012u);
                break;
            case 3:
                zb6Var.mo1477t(i, r35Var.f29907p.f6012u);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                zb6Var.mo1477t(i, r35Var.f29907p.f6012u);
                break;
            case 9:
                zb6Var.mo1477t(i, r35Var.f29907p.f6012u);
                break;
            case 10:
                zb6Var.mo1477t(i, r35Var.f29907p.f6012u);
                break;
            default:
                zb6Var.mo1477t(i, r35Var.f29907p.f6012u);
                break;
        }
    }
}
