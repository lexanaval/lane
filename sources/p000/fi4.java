package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fi4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9480i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ii4 f9481j;

    public /* synthetic */ fi4(ii4 ii4Var, byte b) {
        this.f9480i = b;
        this.f9481j = ii4Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f9480i;
        ii4 ii4Var = this.f9481j;
        switch (b) {
            case 0:
                jh4 jh4Var = (jh4) ii4Var.f14631w.mo240b();
                int iMo5698a = jh4Var.mo5698a();
                int i = 0;
                while (i < iMo5698a) {
                    if (jh4Var.mo5699b(i).equals(obj)) {
                        return Integer.valueOf(i);
                    }
                    i++;
                }
                i = -1;
                return Integer.valueOf(i);
            default:
                int iIntValue = ((Integer) obj).intValue();
                jh4 jh4Var2 = (jh4) ii4Var.f14631w.mo240b();
                if (iIntValue < 0 || iIntValue >= jh4Var2.mo5698a()) {
                    vy3.m11157a("Can't scroll to index " + iIntValue + ", it is out of bounds [0, " + jh4Var2.mo5698a() + ")");
                }
                e65.m2776G(ii4Var.m7465b1(), null, null, new hi4(ii4Var, iIntValue, (nn1) null), 3);
                return Boolean.TRUE;
        }
    }
}
