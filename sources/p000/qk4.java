package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qk4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28924i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ hy5 f28925j;

    public /* synthetic */ qk4(hy5 hy5Var, byte b) {
        this.f28924i = b;
        this.f28925j = hy5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f28924i;
        dc9 dc9Var = dc9.f5870a;
        hy5 hy5Var = this.f28925j;
        switch (b) {
            case 0:
                hy5Var.m4728i((int) (((x04) obj).f39501a & 4294967295L));
                break;
            case 1:
                tk4 tk4Var = (tk4) obj;
                tk4Var.getClass();
                hy5Var.m4728i(tk4Var.ordinal());
                break;
            case 2:
                hy5Var.m4728i(((Integer) obj).intValue());
                break;
            case 3:
                hy5Var.m4728i((int) (((x04) obj).f39501a & 4294967295L));
                break;
            case 4:
                hy5Var.m4728i(((Integer) obj).intValue());
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                hy5Var.m4728i((int) (((x04) obj).f39501a & 4294967295L));
                break;
            default:
                hy5Var.m4728i((int) (((x04) obj).f39501a & 4294967295L));
                break;
        }
        return dc9Var;
    }
}
