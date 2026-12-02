package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m11 {

    /* JADX INFO: renamed from: i */
    public static final m11 f20661i;

    /* JADX INFO: renamed from: j */
    public static final m11 f20662j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ m11[] f20663k;

    static {
        m11 m11Var = new m11("Real", 0);
        f20661i = m11Var;
        m11 m11Var2 = new m11("Virtual", 1);
        f20662j = m11Var2;
        f20663k = new m11[]{m11Var, m11Var2};
    }

    public static m11 valueOf(String str) {
        return (m11) Enum.valueOf(m11.class, str);
    }

    public static m11[] values() {
        return (m11[]) f20663k.clone();
    }
}
