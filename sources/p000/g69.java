package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g69 {

    /* JADX INFO: renamed from: d */
    public static final g69 f10633d = new g69(new f69());

    /* JADX INFO: renamed from: e */
    public static final String f10634e;

    /* JADX INFO: renamed from: f */
    public static final String f10635f;

    /* JADX INFO: renamed from: g */
    public static final String f10636g;

    /* JADX INFO: renamed from: a */
    public final int f10637a;

    /* JADX INFO: renamed from: b */
    public final boolean f10638b;

    /* JADX INFO: renamed from: c */
    public final boolean f10639c;

    static {
        String str = fh9.f9454a;
        f10634e = "1";
        f10635f = "2";
        f10636g = "3";
    }

    public g69(f69 f69Var) {
        this.f10637a = f69Var.f8911a;
        this.f10638b = f69Var.f8912b;
        this.f10639c = f69Var.f8913c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g69.class == obj.getClass()) {
            g69 g69Var = (g69) obj;
            if (this.f10637a == g69Var.f10637a && this.f10638b == g69Var.f10638b && this.f10639c == g69Var.f10639c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f10637a + 31) * 31) + (this.f10638b ? 1 : 0)) * 31) + (this.f10639c ? 1 : 0);
    }
}
