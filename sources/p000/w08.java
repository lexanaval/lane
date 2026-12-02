package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w08 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ dd4 f37904i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f37905j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ y73 f37906k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ lh6 f37907l;

    public w08(dd4 dd4Var, w73 w73Var, y73 y73Var, lh6 lh6Var) {
        this.f37904i = dd4Var;
        this.f37905j = w73Var;
        this.f37906k = y73Var;
        this.f37907l = lh6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        k93 k93Var = (k93) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
            c18.m1427i(this.f37904i, this.f37905j, this.f37906k, this.f37907l, k93Var, dd4.f5915h);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}
