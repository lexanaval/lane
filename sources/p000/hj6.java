package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hj6 {

    /* JADX INFO: renamed from: i */
    public static final hj6 f12914i;

    /* JADX INFO: renamed from: j */
    public static final hj6 f12915j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ hj6[] f12916k;

    static {
        hj6 hj6Var = new hj6("Download", 0);
        f12914i = hj6Var;
        hj6 hj6Var2 = new hj6("Remove", 1);
        f12915j = hj6Var2;
        f12916k = new hj6[]{hj6Var, hj6Var2};
    }

    public static hj6 valueOf(String str) {
        return (hj6) Enum.valueOf(hj6.class, str);
    }

    public static hj6[] values() {
        return (hj6[]) f12916k.clone();
    }
}
