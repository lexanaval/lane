package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t59 {

    /* JADX INFO: renamed from: i */
    public static final t59 f33409i;

    /* JADX INFO: renamed from: j */
    public static final t59 f33410j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ t59[] f33411k;

    static {
        t59 t59Var = new t59("Add", 0);
        f33409i = t59Var;
        t59 t59Var2 = new t59("Remove", 1);
        f33410j = t59Var2;
        f33411k = new t59[]{t59Var, t59Var2};
    }

    public static t59 valueOf(String str) {
        return (t59) Enum.valueOf(t59.class, str);
    }

    public static t59[] values() {
        return (t59[]) f33411k.clone();
    }
}
