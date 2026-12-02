package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hn0 {

    /* JADX INFO: renamed from: i */
    public static final hn0 f13047i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ hn0[] f13048j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ cq2 f13049k;

    static {
        hn0 hn0Var = new hn0("DEFAULT", 0);
        f13047i = hn0Var;
        hn0[] hn0VarArr = {hn0Var, new hn0("NEWEST", 1), new hn0("OLDEST", 2), new hn0("SIGNAL_DESC", 3), new hn0("SIGNAL_ASC", 4), new hn0("NAME_ASC", 5)};
        f13048j = hn0VarArr;
        f13049k = new cq2(hn0VarArr);
    }

    public static hn0 valueOf(String str) {
        return (hn0) Enum.valueOf(hn0.class, str);
    }

    public static hn0[] values() {
        return (hn0[]) f13048j.clone();
    }
}
