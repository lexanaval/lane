package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wx8 implements sd7 {

    /* JADX INFO: renamed from: i */
    public static final de7 f39432i;

    /* JADX INFO: renamed from: j */
    public static final wx8 f39433j;

    /* JADX INFO: renamed from: k */
    public static final wx8 f39434k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ wx8[] f39435l;

    static {
        wx8 wx8Var = new wx8("LIGHT", 0);
        f39433j = wx8Var;
        wx8 wx8Var2 = new wx8("DARK", 1);
        f39434k = wx8Var2;
        f39435l = new wx8[]{wx8Var, wx8Var2};
        f39432i = new de7((byte) 9);
    }

    public static wx8 valueOf(String str) {
        return (wx8) Enum.valueOf(wx8.class, str);
    }

    public static wx8[] values() {
        return (wx8[]) f39435l.clone();
    }
}
