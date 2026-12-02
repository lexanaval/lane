package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hx3 {

    /* JADX INFO: renamed from: i */
    public static final hx3 f13429i;

    /* JADX INFO: renamed from: j */
    public static final hx3 f13430j;

    /* JADX INFO: renamed from: k */
    public static final hx3 f13431k;

    /* JADX INFO: renamed from: l */
    public static final hx3 f13432l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ hx3[] f13433m;

    static {
        hx3 hx3Var = new hx3("Untransformed", 0);
        f13429i = hx3Var;
        hx3 hx3Var2 = new hx3("Insertion", 1);
        f13430j = hx3Var2;
        hx3 hx3Var3 = new hx3("Replacement", 2);
        f13431k = hx3Var3;
        hx3 hx3Var4 = new hx3("Deletion", 3);
        f13432l = hx3Var4;
        f13433m = new hx3[]{hx3Var, hx3Var2, hx3Var3, hx3Var4};
    }

    public static hx3 valueOf(String str) {
        return (hx3) Enum.valueOf(hx3.class, str);
    }

    public static hx3[] values() {
        return (hx3[]) f13433m.clone();
    }
}
