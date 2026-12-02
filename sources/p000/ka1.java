package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ka1 {

    /* JADX INFO: renamed from: i */
    public static final ka1 f17525i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ ka1[] f17526j;

    /* JADX INFO: Fake field, exist only in values array */
    ka1 EF0;

    static {
        ka1 ka1Var = new ka1("UNKNOWN", 0);
        ka1 ka1Var2 = new ka1("ANDROID_FIREBASE", 1);
        f17525i = ka1Var2;
        f17526j = new ka1[]{ka1Var, ka1Var2};
    }

    public static ka1 valueOf(String str) {
        return (ka1) Enum.valueOf(ka1.class, str);
    }

    public static ka1[] values() {
        return (ka1[]) f17526j.clone();
    }
}
