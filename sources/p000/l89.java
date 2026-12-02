package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l89 {

    /* JADX INFO: renamed from: i */
    public static final l89 f19405i;

    /* JADX INFO: renamed from: j */
    public static final l89 f19406j;

    /* JADX INFO: renamed from: k */
    public static final l89 f19407k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ l89[] f19408l;

    static {
        l89 l89Var = new l89("ContinueTraversal", 0);
        f19405i = l89Var;
        l89 l89Var2 = new l89("SkipSubtreeAndContinueTraversal", 1);
        f19406j = l89Var2;
        l89 l89Var3 = new l89("CancelTraversal", 2);
        f19407k = l89Var3;
        f19408l = new l89[]{l89Var, l89Var2, l89Var3};
    }

    public static l89 valueOf(String str) {
        return (l89) Enum.valueOf(l89.class, str);
    }

    public static l89[] values() {
        return (l89[]) f19408l.clone();
    }
}
