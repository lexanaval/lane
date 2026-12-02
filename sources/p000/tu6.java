package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tu6 {

    /* JADX INFO: renamed from: i */
    public static final tu6 f34695i;

    /* JADX INFO: renamed from: j */
    public static final tu6 f34696j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ tu6[] f34697k;

    static {
        tu6 tu6Var = new tu6("EXACT", 0);
        f34695i = tu6Var;
        tu6 tu6Var2 = new tu6("INEXACT", 1);
        f34696j = tu6Var2;
        f34697k = new tu6[]{tu6Var, tu6Var2};
    }

    public static tu6 valueOf(String str) {
        return (tu6) Enum.valueOf(tu6.class, str);
    }

    public static tu6[] values() {
        return (tu6[]) f34697k.clone();
    }
}
