package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m78 {

    /* JADX INFO: renamed from: i */
    public static final m78 f20987i;

    /* JADX INFO: renamed from: j */
    public static final m78 f20988j;

    /* JADX INFO: renamed from: k */
    public static final m78 f20989k;

    /* JADX INFO: renamed from: l */
    public static final m78 f20990l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ m78[] f20991m;

    /* JADX INFO: Fake field, exist only in values array */
    m78 EF0;

    static {
        m78 m78Var = new m78("CornerExtraExtraLarge", 0);
        m78 m78Var2 = new m78("CornerExtraLarge", 1);
        f20987i = m78Var2;
        m78 m78Var3 = new m78("CornerExtraLargeIncreased", 2);
        m78 m78Var4 = new m78("CornerExtraLargeTop", 3);
        f20988j = m78Var4;
        m78 m78Var5 = new m78("CornerExtraSmall", 4);
        f20989k = m78Var5;
        m78 m78Var6 = new m78("CornerExtraSmallTop", 5);
        m78 m78Var7 = new m78("CornerFull", 6);
        f20990l = m78Var7;
        f20991m = new m78[]{m78Var, m78Var2, m78Var3, m78Var4, m78Var5, m78Var6, m78Var7, new m78("CornerLarge", 7), new m78("CornerLargeEnd", 8), new m78("CornerLargeIncreased", 9), new m78("CornerLargeStart", 10), new m78("CornerLargeTop", 11), new m78("CornerMedium", 12), new m78("CornerNone", 13), new m78("CornerSmall", 14)};
    }

    public static m78 valueOf(String str) {
        return (m78) Enum.valueOf(m78.class, str);
    }

    public static m78[] values() {
        return (m78[]) f20991m.clone();
    }
}
