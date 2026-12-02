package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m71 {

    /* JADX INFO: renamed from: i */
    public static final m71 f20952i;

    /* JADX INFO: renamed from: j */
    public static final m71 f20953j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ m71[] f20954k;

    static {
        m71 m71Var = new m71("Close", 0);
        f20952i = m71Var;
        m71 m71Var2 = new m71("Owners", 1);
        f20953j = m71Var2;
        f20954k = new m71[]{m71Var, m71Var2};
    }

    public static m71 valueOf(String str) {
        return (m71) Enum.valueOf(m71.class, str);
    }

    public static m71[] values() {
        return (m71[]) f20954k.clone();
    }
}
