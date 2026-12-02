package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jc0 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f15996m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jc0(int i, nn1 nn1Var, byte b) {
        super(i, nn1Var);
        this.f15996m = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f15996m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                ((jc0) mo38t(nn1Var)).mo7w(dc9Var);
                return dc9Var;
            case 1:
                ((jc0) mo38t(nn1Var)).mo7w(dc9Var);
                return dc9Var;
            case 2:
                ((jc0) mo38t(nn1Var)).mo7w(dc9Var);
                return Boolean.FALSE;
            case 3:
                ((jc0) mo38t(nn1Var)).mo7w(dc9Var);
                return dc9Var;
            case 4:
                ((jc0) mo38t(nn1Var)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((jc0) mo38t(nn1Var)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((jc0) mo38t(nn1Var)).mo7w(dc9Var);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((jc0) mo38t(nn1Var)).mo7w(dc9Var);
            default:
                ((jc0) mo38t(nn1Var)).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        switch (this.f15996m) {
            case 0:
                return new jc0(1, nn1Var, (byte) 0);
            case 1:
                return new jc0(1, nn1Var, (byte) 1);
            case 2:
                return new jc0(1, nn1Var, (byte) 2);
            case 3:
                return new jc0(1, nn1Var, (byte) 3);
            case 4:
                return new jc0(1, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new jc0(1, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new jc0(1, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new jc0(1, nn1Var, (byte) 7);
            default:
                return new jc0(1, nn1Var, (byte) 8);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f15996m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                return dc9Var;
            case 1:
                yy4.m12769w(obj);
                return dc9Var;
            case 2:
                yy4.m12769w(obj);
                return Boolean.FALSE;
            case 3:
                yy4.m12769w(obj);
                return dc9Var;
            case 4:
                yy4.m12769w(obj);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                yy4.m12769w(obj);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                yy4.m12769w(obj);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                yy4.m12769w(obj);
                return new pq7(dc9Var);
            default:
                yy4.m12769w(obj);
                return dc9Var;
        }
    }
}
