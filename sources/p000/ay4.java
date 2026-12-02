package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ay4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f1837m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ xi5 f1838n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ bi5 f1839o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f1840p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ay4(xi5 xi5Var, bi5 bi5Var, ef5 ef5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f1837m = b;
        this.f1838n = xi5Var;
        this.f1839o = bi5Var;
        this.f1840p = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f1837m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((ay4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((ay4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f1837m) {
            case 0:
                return new ay4(this.f1838n, this.f1839o, this.f1840p, nn1Var, (byte) 0);
            default:
                return new ay4(this.f1838n, this.f1839o, this.f1840p, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f1837m;
        dc9 dc9Var = dc9.f5870a;
        bi5 bi5Var = this.f1839o;
        ef5 ef5Var = this.f1840p;
        xi5 xi5Var = this.f1838n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                if (!((pv3) ef5Var.getValue()).f27923e && ((pv3) ef5Var.getValue()).f27919a == null) {
                    bi5 bi5VarM5113f = xi5Var.f40371b.m5113f();
                    if (z14.m12812k(bi5VarM5113f != null ? bi5VarM5113f.f2695n : null, bi5Var.f2695n)) {
                        xi5Var.m12194b(new yx4((byte) 2), gv3.INSTANCE);
                    }
                }
                break;
            default:
                yy4.m12769w(obj);
                if ((((kp9) ef5Var.getValue()).f18444e || ((kp9) ef5Var.getValue()).f18448i != null) && z14.m12812k(xi5Var.f40371b.m5113f(), bi5Var)) {
                    xi5Var.m12196e(fk7.m3566a(cf1.class), false);
                }
                break;
        }
        return dc9Var;
    }
}
