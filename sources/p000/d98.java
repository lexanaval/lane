package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d98 {

    /* JADX INFO: renamed from: i */
    public static final d98 f5742i;

    /* JADX INFO: renamed from: j */
    public static final d98 f5743j;

    /* JADX INFO: renamed from: k */
    public static final d98 f5744k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ d98[] f5745l;

    static {
        d98 d98Var = new d98("Hidden", 0);
        f5742i = d98Var;
        d98 d98Var2 = new d98("Expanded", 1);
        f5743j = d98Var2;
        d98 d98Var3 = new d98("PartiallyExpanded", 2);
        f5744k = d98Var3;
        f5745l = new d98[]{d98Var, d98Var2, d98Var3};
    }

    public static d98 valueOf(String str) {
        return (d98) Enum.valueOf(d98.class, str);
    }

    public static d98[] values() {
        return (d98[]) f5745l.clone();
    }
}
