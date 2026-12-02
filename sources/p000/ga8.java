package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ga8 implements xp4, do8 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10772i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ pa8 f10773j;

    public /* synthetic */ ga8(pa8 pa8Var, byte b) {
        this.f10772i = b;
        this.f10773j = pa8Var;
    }

    @Override // p000.xp4
    /* JADX INFO: renamed from: c */
    public final void mo843c(Object obj) {
        byte b = this.f10772i;
        pa8 pa8Var = this.f10773j;
        zb6 zb6Var = (zb6) obj;
        switch (b) {
            case 0:
                zb6Var.mo1463f(pa8Var.f27036m);
                break;
            case 1:
                zb6Var.mo1464g(pa8Var.f27039p);
                break;
            case 2:
                zb6Var.mo1454F(pa8Var.f27041r);
                break;
            case 3:
                zb6Var.mo1481x(pa8Var.f27048y);
                break;
            case 4:
                gb8 gb8Var = pa8Var.f27043t;
                zb6Var.mo1456H(gb8Var.f10831a, gb8Var.f10832b);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                zb6Var.mo1468k(pa8Var.f27037n);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                zb6Var.mo1477t(pa8Var.f27042s, false);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                zb6Var.mo1450B(pa8Var.f27040q.f31116a);
                zb6Var.mo1473p(pa8Var.f27040q);
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                zb6Var.mo1453E(pa8Var.f27024a);
                break;
            case 9:
                zb6Var.mo1471n(pa8Var.f27027d);
                break;
            case 10:
                zb6Var.mo1476s(pa8Var.f27029f);
                break;
            case 11:
                t86 t86Var = pa8Var.f27029f;
                String str = fh9.f9454a;
                zb6Var.mo1474q(t86Var);
                break;
            case 12:
                zb6Var.mo1465h(pa8Var.f27035l);
                break;
            case 13:
                zb6Var.mo1475r(pa8Var.f27046w);
                break;
            case 14:
                zb6Var.mo1480w(pa8Var.f27047x);
                break;
            case 15:
                zb6Var.mo1461d(pa8Var.f27030g);
                zb6Var.mo1466i(pa8Var.f27030g);
                break;
            case 16:
                zb6Var.mo1451C(pa8Var.f27027d, pa8Var.f27025b);
                break;
            case 17:
                zb6Var.mo1467j(pa8Var.f27026c ? 1 : 0, pa8Var.f27025b);
                break;
            case 18:
            default:
                zb6Var.mo1455G(pa8Var.f27033j);
                break;
            case 19:
                zb6Var.mo1458a(pa8Var.f27028e ? 1 : 0);
                break;
            case 20:
                zb6Var.mo1457I(xh5.m12150M1(pa8Var));
                break;
            case 21:
                zb6Var.mo1452D(pa8Var.f27034k);
                break;
            case 22:
                zb6Var.mo1478u(pa8Var.f27031h);
                break;
            case 23:
                zb6Var.mo1482y(pa8Var.f27032i);
                break;
        }
    }

    @Override // p000.do8
    public final Object get() {
        pa8 pa8Var = this.f10773j;
        oa8 oa8VarM8345a = pa8Var.m8345a();
        oa8VarM8345a.f25103f = null;
        oa8VarM8345a.f25101d = pa8Var.f27045v.m6432l() ? (byte) 4 : (byte) 2;
        return new pa8(oa8VarM8345a);
    }
}
