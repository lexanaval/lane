package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jf6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f16161i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f16162j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f16163k;

    public /* synthetic */ jf6(ef5 ef5Var, int i, byte b) {
        this.f16161i = b;
        this.f16162j = ef5Var;
        this.f16163k = i;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f16161i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f16163k;
        ef5 ef5Var = this.f16162j;
        switch (b) {
            case 0:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                rf6 rf6Var = (rf6) ef5Var.getValue();
                ar7Var.m560D(rf6Var != null ? rf6Var.m9267a(i) : 0.0f);
                break;
            default:
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.getClass();
                rf6 rf6Var2 = (rf6) ef5Var.getValue();
                ar7Var2.m560D(rf6Var2 != null ? rf6Var2.m9267a(i) : 0.0f);
                break;
        }
        return dc9Var;
    }
}
