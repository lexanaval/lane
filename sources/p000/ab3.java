package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ab3 {

    /* JADX INFO: renamed from: i */
    public static final ab3 f455i;

    /* JADX INFO: renamed from: j */
    public static final ab3 f456j;

    /* JADX INFO: renamed from: k */
    public static final ab3 f457k;

    /* JADX INFO: renamed from: l */
    public static final ab3 f458l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ ab3[] f459m;

    static {
        ab3 ab3Var = new ab3("Comment", 0);
        f455i = ab3Var;
        ab3 ab3Var2 = new ab3("PlaylistCover", 1);
        f456j = ab3Var2;
        ab3 ab3Var3 = new ab3("Avatar", 2);
        f457k = ab3Var3;
        ab3 ab3Var4 = new ab3("Banner", 3);
        f458l = ab3Var4;
        f459m = new ab3[]{ab3Var, ab3Var2, ab3Var3, ab3Var4};
    }

    public static ab3 valueOf(String str) {
        return (ab3) Enum.valueOf(ab3.class, str);
    }

    public static ab3[] values() {
        return (ab3[]) f459m.clone();
    }
}
