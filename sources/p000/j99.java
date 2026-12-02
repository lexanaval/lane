package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j99 {

    /* JADX INFO: renamed from: i */
    public static final j99 f15938i;

    /* JADX INFO: renamed from: j */
    public static final j99 f15939j;

    /* JADX INFO: renamed from: k */
    public static final j99 f15940k;

    /* JADX INFO: renamed from: l */
    public static final j99 f15941l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ j99[] f15942m;

    static {
        j99 j99Var = new j99("SUCCESSFUL", 0);
        f15938i = j99Var;
        j99 j99Var2 = new j99("REREGISTER", 1);
        f15939j = j99Var2;
        j99 j99Var3 = new j99("CANCELLED", 2);
        f15940k = j99Var3;
        j99 j99Var4 = new j99("ALREADY_SELECTED", 3);
        f15941l = j99Var4;
        f15942m = new j99[]{j99Var, j99Var2, j99Var3, j99Var4};
    }

    public static j99 valueOf(String str) {
        return (j99) Enum.valueOf(j99.class, str);
    }

    public static j99[] values() {
        return (j99[]) f15942m.clone();
    }
}
