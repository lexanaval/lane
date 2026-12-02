package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yw4 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42452i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ xi5 f42453j;

    public /* synthetic */ yw4(xi5 xi5Var, byte b) {
        this.f42452i = b;
        this.f42453j = xi5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f42452i;
        dc9 dc9Var = dc9.f5870a;
        xi5 xi5Var = this.f42453j;
        String str = (String) obj;
        String str2 = (String) obj2;
        switch (b) {
            case 0:
                str.getClass();
                str2.getClass();
                xi5Var.m12194b(new ui4((byte) 29), new c40(str, str2));
                return dc9Var;
            case 1:
                str.getClass();
                str2.getClass();
                xi5Var.m12194b(new dx4((byte) 28), new z20(str, str2));
                return dc9Var;
            case 2:
                str.getClass();
                fy4.m3778t0(xi5Var, str, str2, null, null);
                return dc9Var;
            case 3:
                str.getClass();
                str2.getClass();
                fy4.m3778t0(xi5Var, str, str2, null, null);
                return dc9Var;
            default:
                str.getClass();
                return Boolean.valueOf(fy4.m3778t0(xi5Var, str, str2, null, null));
        }
    }
}
