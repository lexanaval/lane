package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rh5 {

    /* JADX INFO: renamed from: i */
    public static final rh5 f30495i;

    /* JADX INFO: renamed from: j */
    public static final rh5 f30496j;

    /* JADX INFO: renamed from: k */
    public static final rh5 f30497k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ rh5[] f30498l;

    static {
        rh5 rh5Var = new rh5("Normal", 0);
        f30495i = rh5Var;
        rh5 rh5Var2 = new rh5("Suppressed", 1);
        f30496j = rh5Var2;
        rh5 rh5Var3 = new rh5("Resuming", 2);
        f30497k = rh5Var3;
        f30498l = new rh5[]{rh5Var, rh5Var2, rh5Var3};
    }

    public static rh5 valueOf(String str) {
        return (rh5) Enum.valueOf(rh5.class, str);
    }

    public static rh5[] values() {
        return (rh5[]) f30498l.clone();
    }
}
