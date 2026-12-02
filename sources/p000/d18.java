package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d18 {

    /* JADX INFO: renamed from: i */
    public static final d18 f5362i;

    /* JADX INFO: renamed from: j */
    public static final d18 f5363j;

    /* JADX INFO: renamed from: k */
    public static final d18 f5364k;

    /* JADX INFO: renamed from: l */
    public static final d18 f5365l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ d18[] f5366m;

    static {
        d18 d18Var = new d18("Idle", 0);
        f5362i = d18Var;
        d18 d18Var2 = new d18("Loading", 1);
        f5363j = d18Var2;
        d18 d18Var3 = new d18("Ready", 2);
        f5364k = d18Var3;
        d18 d18Var4 = new d18("Error", 3);
        f5365l = d18Var4;
        f5366m = new d18[]{d18Var, d18Var2, d18Var3, d18Var4};
    }

    public static d18 valueOf(String str) {
        return (d18) Enum.valueOf(d18.class, str);
    }

    public static d18[] values() {
        return (d18[]) f5366m.clone();
    }
}
