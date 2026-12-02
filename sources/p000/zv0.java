package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zv0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43962i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ pv8 f43963j;

    public /* synthetic */ zv0(pv8 pv8Var, byte b) {
        this.f43962i = b;
        this.f43963j = pv8Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f43962i;
        dc9 dc9Var = dc9.f5870a;
        pv8 pv8Var = this.f43963j;
        switch (b) {
            case 0:
                return new C0198f9(pv8Var, (byte) 6);
            case 1:
                px8 px8Var = (px8) pv8Var.f27984t.getValue();
                px8 px8Var2 = px8.f28112j;
                if (px8Var == px8Var2) {
                    px8Var2 = px8.f28111i;
                }
                pv8Var.m8559x(px8Var2);
                return dc9Var;
            default:
                pv8Var.m8539b();
                return dc9Var;
        }
    }
}
