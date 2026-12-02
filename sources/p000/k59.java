package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k59 {

    /* JADX INFO: renamed from: i */
    public static final k59 f17346i;

    /* JADX INFO: renamed from: j */
    public static final k59 f17347j;

    /* JADX INFO: renamed from: k */
    public static final k59 f17348k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ k59[] f17349l;

    static {
        k59 k59Var = new k59("Start", 0);
        f17346i = k59Var;
        k59 k59Var2 = new k59("Pause", 1);
        f17347j = k59Var2;
        k59 k59Var3 = new k59("Resume", 2);
        f17348k = k59Var3;
        f17349l = new k59[]{k59Var, k59Var2, k59Var3};
    }

    public static k59 valueOf(String str) {
        return (k59) Enum.valueOf(k59.class, str);
    }

    public static k59[] values() {
        return (k59[]) f17349l.clone();
    }
}
