package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pa7 {

    /* JADX INFO: renamed from: a */
    public final ue5 f27013a;

    /* JADX INFO: renamed from: b */
    public final String f27014b;

    public pa7(ue5 ue5Var) {
        String str = ue5Var.f41332l;
        this.f27013a = ue5Var;
        this.f27014b = str;
    }

    /* JADX INFO: renamed from: a */
    public final Object m8344a(Object obj, Object obj2) {
        ue5 ue5Var = this.f27013a;
        Object objMo8463k = ue5Var.mo8463k(obj);
        if (objMo8463k == null) {
            ue5Var.mo8464r(obj, obj2);
            return null;
        }
        if (objMo8463k.equals(obj2)) {
            return null;
        }
        return objMo8463k;
    }

    public pa7(ue5 ue5Var, String str) {
        this.f27013a = ue5Var;
        this.f27014b = str;
    }
}
