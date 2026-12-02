package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class co7 {

    /* JADX INFO: renamed from: i */
    public static final co7 f4706i;

    /* JADX INFO: renamed from: j */
    public static final co7 f4707j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ co7[] f4708k;

    static {
        co7 co7Var = new co7("Ltr", 0);
        f4706i = co7Var;
        co7 co7Var2 = new co7("Rtl", 1);
        f4707j = co7Var2;
        f4708k = new co7[]{co7Var, co7Var2};
    }

    public static co7 valueOf(String str) {
        return (co7) Enum.valueOf(co7.class, str);
    }

    public static co7[] values() {
        return (co7[]) f4708k.clone();
    }
}
