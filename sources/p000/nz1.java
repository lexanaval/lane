package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nz1 {

    /* JADX INFO: renamed from: i */
    public static final nz1 f24588i;

    /* JADX INFO: renamed from: j */
    public static final nz1 f24589j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ nz1[] f24590k;

    static {
        nz1 nz1Var = new nz1("WHITESPACE_SEPARATED", 0);
        f24588i = nz1Var;
        nz1 nz1Var2 = new nz1("ARRAY_WRAPPED", 1);
        f24589j = nz1Var2;
        f24590k = new nz1[]{nz1Var, nz1Var2, new nz1("AUTO_DETECT", 2)};
    }

    public static nz1 valueOf(String str) {
        return (nz1) Enum.valueOf(nz1.class, str);
    }

    public static nz1[] values() {
        return (nz1[]) f24590k.clone();
    }
}
