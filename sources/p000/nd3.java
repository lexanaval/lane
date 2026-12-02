package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nd3 {

    /* JADX INFO: renamed from: i */
    public static final nd3 f23684i;

    /* JADX INFO: renamed from: j */
    public static final nd3 f23685j;

    /* JADX INFO: renamed from: k */
    public static final nd3 f23686k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ nd3[] f23687l;

    static {
        nd3 nd3Var = new nd3("Waiting", 0);
        f23684i = nd3Var;
        nd3 nd3Var2 = new nd3("Card", 1);
        f23685j = nd3Var2;
        nd3 nd3Var3 = new nd3("Result", 2);
        f23686k = nd3Var3;
        f23687l = new nd3[]{nd3Var, nd3Var2, nd3Var3};
    }

    public static nd3 valueOf(String str) {
        return (nd3) Enum.valueOf(nd3.class, str);
    }

    public static nd3[] values() {
        return (nd3[]) f23687l.clone();
    }
}
