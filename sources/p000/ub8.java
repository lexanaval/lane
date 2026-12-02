package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ub8 {

    /* JADX INFO: renamed from: i */
    public static final ub8 f35399i;

    /* JADX INFO: renamed from: j */
    public static final ub8 f35400j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ ub8[] f35401k;

    static {
        ub8 ub8Var = new ub8("THUMB", 0);
        f35399i = ub8Var;
        ub8 ub8Var2 = new ub8("TRACK", 1);
        f35400j = ub8Var2;
        f35401k = new ub8[]{ub8Var, ub8Var2};
    }

    public static ub8 valueOf(String str) {
        return (ub8) Enum.valueOf(ub8.class, str);
    }

    public static ub8[] values() {
        return (ub8[]) f35401k.clone();
    }
}
