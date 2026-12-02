package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iq8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f15043m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ b37 f15044n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iq8(b37 b37Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f15043m = b;
        this.f15044n = b37Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f15043m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((iq8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 1:
                ((iq8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 2:
                ((iq8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 3:
                ((iq8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 4:
                ((iq8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((iq8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((iq8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((iq8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f15043m;
        b37 b37Var = this.f15044n;
        switch (b) {
            case 0:
                return new iq8(b37Var, nn1Var, (byte) 0);
            case 1:
                return new iq8(b37Var, nn1Var, (byte) 1);
            case 2:
                return new iq8(b37Var, nn1Var, (byte) 2);
            case 3:
                return new iq8(b37Var, nn1Var, (byte) 3);
            case 4:
                return new iq8(b37Var, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new iq8(b37Var, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new iq8(b37Var, nn1Var, (byte) 6);
            default:
                return new iq8(b37Var, nn1Var, (byte) 7);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f15043m;
        dc9 dc9Var = dc9.f5870a;
        b37 b37Var = this.f15044n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                b37Var.m853a();
                break;
            case 1:
                yy4.m12769w(obj);
                b37Var.m855c();
                break;
            case 2:
                yy4.m12769w(obj);
                b37Var.m855c();
                break;
            case 3:
                yy4.m12769w(obj);
                b37Var.m853a();
                break;
            case 4:
                yy4.m12769w(obj);
                b37Var.m855c();
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                yy4.m12769w(obj);
                b37Var.m855c();
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                yy4.m12769w(obj);
                b37Var.m853a();
                break;
            default:
                yy4.m12769w(obj);
                b37Var.m855c();
                break;
        }
        return dc9Var;
    }
}
