package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dz6 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f6950i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ fz6 f6951j;

    public /* synthetic */ dz6(fz6 fz6Var, byte b) {
        this.f6950i = b;
        this.f6951j = fz6Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        Object value;
        byte b = this.f6950i;
        dc9 dc9Var = dc9.f5870a;
        fz6 fz6Var = this.f6951j;
        switch (b) {
            case 0:
                wz6 wz6Var = (wz6) obj;
                mg8 mg8Var = fz6Var.f10268d;
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, az6.m718a((az6) value, null, null, wz6Var, 11)));
                break;
            default:
                t07 t07Var = (t07) obj;
                t07 t07Var2 = fz6Var.f10270f;
                if (t07Var2 != null && !t07Var2.equals(t07Var)) {
                    fz6Var.m3867u();
                }
                break;
        }
        return dc9Var;
    }
}
