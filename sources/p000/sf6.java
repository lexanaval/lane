package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sf6 {

    /* JADX INFO: renamed from: i */
    public static final sf6 f32215i;

    /* JADX INFO: renamed from: j */
    public static final sf6 f32216j;

    /* JADX INFO: renamed from: k */
    public static final sf6 f32217k;

    /* JADX INFO: renamed from: l */
    public static final sf6 f32218l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ sf6[] f32219m;

    static {
        sf6 sf6Var = new sf6("Pending", 0);
        f32215i = sf6Var;
        sf6 sf6Var2 = new sf6("Available", 1);
        f32216j = sf6Var2;
        sf6 sf6Var3 = new sf6("NotFound", 2);
        f32217k = sf6Var3;
        sf6 sf6Var4 = new sf6("Unknown", 3);
        f32218l = sf6Var4;
        f32219m = new sf6[]{sf6Var, sf6Var2, sf6Var3, sf6Var4};
    }

    public static sf6 valueOf(String str) {
        return (sf6) Enum.valueOf(sf6.class, str);
    }

    public static sf6[] values() {
        return (sf6[]) f32219m.clone();
    }
}
