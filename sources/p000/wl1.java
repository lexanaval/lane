package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wl1 {

    /* JADX INFO: renamed from: i */
    public static final wl1 f38902i;

    /* JADX INFO: renamed from: j */
    public static final wl1 f38903j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ wl1[] f38904k;

    static {
        wl1 wl1Var = new wl1("VIEW_APPEAR", 0);
        f38902i = wl1Var;
        wl1 wl1Var2 = new wl1("VIEW_DISAPPEAR", 1);
        f38903j = wl1Var2;
        f38904k = new wl1[]{wl1Var, wl1Var2};
    }

    public static wl1 valueOf(String str) {
        return (wl1) Enum.valueOf(wl1.class, str);
    }

    public static wl1[] values() {
        return (wl1[]) f38904k.clone();
    }
}
