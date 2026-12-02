package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tu8 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f34699m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ yu8 f34700n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tu8(yu8 yu8Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f34699m = b;
        this.f34700n = yu8Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f34699m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                ((tu8) mo38t(nn1Var)).mo7w(dc9Var);
                break;
            case 1:
                ((tu8) mo38t(nn1Var)).mo7w(dc9Var);
                break;
            case 2:
                ((tu8) mo38t(nn1Var)).mo7w(dc9Var);
                break;
            default:
                ((tu8) mo38t(nn1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f34699m;
        yu8 yu8Var = this.f34700n;
        switch (b) {
            case 0:
                return new tu8(yu8Var, nn1Var, (byte) 0);
            case 1:
                return new tu8(yu8Var, nn1Var, (byte) 1);
            case 2:
                return new tu8(yu8Var, nn1Var, (byte) 2);
            default:
                return new tu8(yu8Var, nn1Var, (byte) 3);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f34699m;
        dc9 dc9Var = dc9.f5870a;
        yu8 yu8Var = this.f34700n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                yu8Var.f42380A = false;
                break;
            case 1:
                yy4.m12769w(obj);
                yu8Var.m12723c();
                break;
            case 2:
                yy4.m12769w(obj);
                yu8Var.m12722a(yu8Var.f42380A);
                break;
            default:
                yy4.m12769w(obj);
                yu8Var.m12735o();
                break;
        }
        return dc9Var;
    }
}
