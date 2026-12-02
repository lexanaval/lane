package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m88 {

    /* JADX INFO: renamed from: i */
    public static final m88 f21013i;

    /* JADX INFO: renamed from: j */
    public static final m88 f21014j;

    /* JADX INFO: renamed from: k */
    public static final m88 f21015k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ m88[] f21016l;

    static {
        m88 m88Var = new m88("START", 0);
        f21013i = m88Var;
        m88 m88Var2 = new m88("STOP", 1);
        f21014j = m88Var2;
        m88 m88Var3 = new m88("STOP_AND_RESET_REPLAY_CACHE", 2);
        f21015k = m88Var3;
        f21016l = new m88[]{m88Var, m88Var2, m88Var3};
    }

    public static m88 valueOf(String str) {
        return (m88) Enum.valueOf(m88.class, str);
    }

    public static m88[] values() {
        return (m88[]) f21016l.clone();
    }
}
