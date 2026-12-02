package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e09 {

    /* JADX INFO: renamed from: i */
    public static final e09 f6994i;

    /* JADX INFO: renamed from: j */
    public static final e09 f6995j;

    /* JADX INFO: renamed from: k */
    public static final e09 f6996k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ e09[] f6997l;

    static {
        e09 e09Var = new e09("Uninitialized", 0);
        f6994i = e09Var;
        e09 e09Var2 = new e09("Detached", 1);
        f6995j = e09Var2;
        e09 e09Var3 = new e09("Attached", 2);
        f6996k = e09Var3;
        f6997l = new e09[]{e09Var, e09Var2, e09Var3};
    }

    public static e09 valueOf(String str) {
        return (e09) Enum.valueOf(e09.class, str);
    }

    public static e09[] values() {
        return (e09[]) f6997l.clone();
    }
}
