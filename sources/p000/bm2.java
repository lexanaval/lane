package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bm2 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f2930m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f2931n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ w73 f2932o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bm2(boolean z, w73 w73Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f2930m = b;
        this.f2931n = z;
        this.f2932o = w73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f2930m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((bm2) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((bm2) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f2930m) {
            case 0:
                return new bm2(this.f2931n, this.f2932o, nn1Var, (byte) 0);
            default:
                return new bm2(this.f2931n, this.f2932o, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f2930m;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f2932o;
        boolean z = this.f2931n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                if (z) {
                    w73Var.mo240b();
                }
                break;
            default:
                yy4.m12769w(obj);
                if (!z) {
                    w73Var.mo240b();
                }
                break;
        }
        return dc9Var;
    }
}
