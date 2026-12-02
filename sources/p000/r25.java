package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r25 implements p35, xp4 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f29802i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ r35 f29803j;

    public /* synthetic */ r25(r35 r35Var, byte b) {
        this.f29802i = b;
        this.f29803j = r35Var;
    }

    @Override // p000.p35
    /* JADX INFO: renamed from: b */
    public final void mo92b(dq3 dq3Var, int i) {
        byte b = this.f29802i;
        r35 r35Var = this.f29803j;
        switch (b) {
            case 0:
                dq3Var.mo1284n(r35Var.f29894c, i);
                break;
            case 1:
            case 2:
            default:
                dq3Var.mo1265Z(r35Var.f29894c, i);
                break;
            case 3:
                dq3Var.mo1303y(r35Var.f29894c, i);
                break;
            case 4:
                dq3Var.mo1259Q(r35Var.f29894c, i);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                dq3Var.mo1261T(r35Var.f29894c, i);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                dq3Var.mo1288p0(r35Var.f29894c, i);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                dq3Var.mo1281l0(r35Var.f29894c, i);
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                dq3Var.mo1249D(r35Var.f29894c, i);
                break;
            case 9:
                dq3Var.mo1256M(r35Var.f29894c, i);
                break;
            case 10:
                dq3Var.mo1273g(r35Var.f29894c, i);
                break;
            case 11:
                dq3Var.mo1299v(r35Var.f29894c, i);
                break;
            case 12:
                dq3Var.mo1292r0(r35Var.f29894c, i);
                break;
            case 13:
                dq3Var.mo1263W(r35Var.f29894c, i);
                break;
            case 14:
                int iM9177o = r35Var.m9177o();
                a45 a45Var = r35Var.f29894c;
                if (iM9177o < 6) {
                    dq3Var.mo1297u(a45Var, i, 0.0f);
                } else {
                    dq3Var.mo1276i(a45Var, i);
                }
                break;
            case 15:
                dq3Var.mo1293s(r35Var.f29894c, i);
                break;
        }
    }

    @Override // p000.xp4
    /* JADX INFO: renamed from: c */
    public final void mo843c(Object obj) {
        byte b = this.f29802i;
        r35 r35Var = this.f29803j;
        zb6 zb6Var = (zb6) obj;
        switch (b) {
            case 1:
                zb6Var.mo1453E(r35Var.f29916y);
                break;
            default:
                zb6Var.mo1453E(r35Var.f29916y);
                break;
        }
    }
}
