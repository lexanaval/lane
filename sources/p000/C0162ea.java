package p000;

/* JADX INFO: renamed from: ea */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0162ea extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f7368m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f7369n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ bz0 f7370o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f7371p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0162ea(boolean z, bz0 bz0Var, ef5 ef5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f7368m = b;
        this.f7369n = z;
        this.f7370o = bz0Var;
        this.f7371p = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f7368m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((C0162ea) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 1:
                ((C0162ea) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 2:
                ((C0162ea) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((C0162ea) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f7368m) {
            case 0:
                return new C0162ea(this.f7369n, this.f7370o, this.f7371p, nn1Var, (byte) 0);
            case 1:
                return new C0162ea(this.f7369n, this.f7370o, this.f7371p, nn1Var, (byte) 1);
            case 2:
                return new C0162ea(this.f7369n, this.f7370o, this.f7371p, nn1Var, (byte) 2);
            default:
                return new C0162ea(this.f7369n, this.f7370o, this.f7371p, nn1Var, (byte) 3);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f7368m;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f7371p;
        bz0 bz0Var = this.f7370o;
        boolean z = this.f7369n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                if (z) {
                    bz0Var.m1383c(true, new C0126da(ef5Var, (byte) 0));
                }
                break;
            case 1:
                yy4.m12769w(obj);
                if (z) {
                    bz0Var.m1383c(true, new zq0(ef5Var, (byte) 3));
                }
                break;
            case 2:
                yy4.m12769w(obj);
                if (z) {
                    bz0Var.m1383c(true, new zq0(ef5Var, (byte) 7));
                }
                break;
            default:
                yy4.m12769w(obj);
                if (z) {
                    bz0Var.m1383c(true, new zq0(ef5Var, (byte) 18));
                }
                break;
        }
        return dc9Var;
    }
}
