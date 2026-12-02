package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pz6 {

    /* JADX INFO: renamed from: i */
    public static final pz6 f28157i;

    /* JADX INFO: renamed from: j */
    public static final pz6 f28158j;

    /* JADX INFO: renamed from: k */
    public static final pz6 f28159k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ pz6[] f28160l;

    static {
        pz6 pz6Var = new pz6("IDLE", 0);
        f28157i = pz6Var;
        pz6 pz6Var2 = new pz6("CHECKING", 1);
        f28158j = pz6Var2;
        pz6 pz6Var3 = new pz6("UNCONFIRMED", 2);
        f28159k = pz6Var3;
        f28160l = new pz6[]{pz6Var, pz6Var2, pz6Var3};
    }

    public static pz6 valueOf(String str) {
        return (pz6) Enum.valueOf(pz6.class, str);
    }

    public static pz6[] values() {
        return (pz6[]) f28160l.clone();
    }
}
