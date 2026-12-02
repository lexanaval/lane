package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dv4 {

    /* JADX INFO: renamed from: i */
    public static final dv4 f6744i;

    /* JADX INFO: renamed from: j */
    public static final dv4 f6745j;

    /* JADX INFO: renamed from: k */
    public static final dv4 f6746k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ dv4[] f6747l;

    static {
        dv4 dv4Var = new dv4("IsPlacedInLookahead", 0);
        f6744i = dv4Var;
        dv4 dv4Var2 = new dv4("IsPlacedInApproach", 1);
        f6745j = dv4Var2;
        dv4 dv4Var3 = new dv4("IsNotPlaced", 2);
        f6746k = dv4Var3;
        f6747l = new dv4[]{dv4Var, dv4Var2, dv4Var3};
    }

    public static dv4 valueOf(String str) {
        return (dv4) Enum.valueOf(dv4.class, str);
    }

    public static dv4[] values() {
        return (dv4[]) f6747l.clone();
    }
}
