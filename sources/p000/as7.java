package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class as7 {

    /* JADX INFO: renamed from: i */
    public static final as7 f1603i;

    /* JADX INFO: renamed from: j */
    public static final as7 f1604j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ as7[] f1605k;

    /* JADX INFO: Fake field, exist only in values array */
    as7 EF0;

    static {
        as7 as7Var = new as7("AUTOMATIC", 0);
        as7 as7Var2 = new as7("TRUNCATE", 1);
        f1603i = as7Var2;
        as7 as7Var3 = new as7("WRITE_AHEAD_LOGGING", 2);
        f1604j = as7Var3;
        f1605k = new as7[]{as7Var, as7Var2, as7Var3};
    }

    public static as7 valueOf(String str) {
        return (as7) Enum.valueOf(as7.class, str);
    }

    public static as7[] values() {
        return (as7[]) f1605k.clone();
    }
}
