package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h16 {

    /* JADX INFO: renamed from: i */
    public static final h16 f12044i;

    /* JADX INFO: renamed from: j */
    public static final h16 f12045j;

    /* JADX INFO: renamed from: k */
    public static final h16 f12046k;

    /* JADX INFO: renamed from: l */
    public static final h16 f12047l;

    /* JADX INFO: renamed from: m */
    public static final h16 f12048m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ h16[] f12049n;

    static {
        h16 h16Var = new h16("Idle", 0);
        f12044i = h16Var;
        h16 h16Var2 = new h16("ShortQuery", 1);
        f12045j = h16Var2;
        h16 h16Var3 = new h16("Loading", 2);
        f12046k = h16Var3;
        h16 h16Var4 = new h16("Results", 3);
        f12047l = h16Var4;
        h16 h16Var5 = new h16("Error", 4);
        f12048m = h16Var5;
        f12049n = new h16[]{h16Var, h16Var2, h16Var3, h16Var4, h16Var5};
    }

    public static h16 valueOf(String str) {
        return (h16) Enum.valueOf(h16.class, str);
    }

    public static h16[] values() {
        return (h16[]) f12049n.clone();
    }
}
