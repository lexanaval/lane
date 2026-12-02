package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m24 {

    /* JADX INFO: renamed from: i */
    public static final m24 f20717i;

    /* JADX INFO: renamed from: j */
    public static final m24 f20718j;

    /* JADX INFO: renamed from: k */
    public static final m24 f20719k;

    /* JADX INFO: renamed from: l */
    public static final m24 f20720l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ m24[] f20721m;

    static {
        m24 m24Var = new m24("LookaheadMeasurement", 0);
        f20717i = m24Var;
        m24 m24Var2 = new m24("LookaheadPlacement", 1);
        f20718j = m24Var2;
        m24 m24Var3 = new m24("Measurement", 2);
        f20719k = m24Var3;
        m24 m24Var4 = new m24("Placement", 3);
        f20720l = m24Var4;
        f20721m = new m24[]{m24Var, m24Var2, m24Var3, m24Var4};
    }

    public static m24 valueOf(String str) {
        return (m24) Enum.valueOf(m24.class, str);
    }

    public static m24[] values() {
        return (m24[]) f20721m.clone();
    }
}
