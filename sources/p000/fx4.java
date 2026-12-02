package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fx4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10187i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ xi5 f10188j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f10189k;

    public /* synthetic */ fx4(xi5 xi5Var, String str, byte b) {
        this.f10187i = b;
        this.f10188j = xi5Var;
        this.f10189k = str;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        boolean zM3776s0;
        Object oq7Var;
        byte b = this.f10187i;
        String str = this.f10189k;
        xi5 xi5Var = this.f10188j;
        switch (b) {
            case 0:
                xi5Var.getClass();
                str.getClass();
                String string = nl8.m7639L0(str).toString();
                bi5 bi5VarM5113f = xi5Var.f40371b.m5113f();
                if (bi5VarM5113f == null || string.length() == 0) {
                    zM3776s0 = false;
                } else {
                    int i = qi5.f28866m;
                    if (!s85.m9673t(bi5VarM5113f.f2691j, fk7.m3566a(ru3.class))) {
                        zM3776s0 = false;
                    } else {
                        try {
                            oq7Var = xi5Var.m12193a(fk7.m3566a(gv3.class));
                        } catch (Throwable th) {
                            oq7Var = new oq7(th);
                        }
                        if (oq7Var instanceof oq7) {
                            oq7Var = null;
                        }
                        bi5 bi5Var = (bi5) oq7Var;
                        if (bi5Var != null) {
                            bi5VarM5113f = bi5Var;
                        }
                        xi5Var.m12194b(new mi3((Object) bi5VarM5113f, (byte) 10), new zo6(string, null, null, null));
                        zM3776s0 = true;
                    }
                }
                break;
            case 1:
                zM3776s0 = fy4.m3776s0(xi5Var, str, null, null);
                break;
            default:
                zM3776s0 = fy4.m3774r0(xi5Var, str, null, null);
                break;
        }
        return Boolean.valueOf(zM3776s0);
    }
}
