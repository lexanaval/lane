package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f57 {

    /* JADX INFO: renamed from: i */
    public static final f57 f8850i;

    /* JADX INFO: renamed from: j */
    public static final f57 f8851j;

    /* JADX INFO: renamed from: k */
    public static final f57 f8852k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ f57[] f8853l;

    static {
        f57 f57Var = new f57("Frame", 0);
        f8850i = f57Var;
        f57 f57Var2 = new f57("Slots", 1);
        f8851j = f57Var2;
        f57 f57Var3 = new f57("Picker", 2);
        f8852k = f57Var3;
        f8853l = new f57[]{f57Var, f57Var2, f57Var3};
    }

    public static f57 valueOf(String str) {
        return (f57) Enum.valueOf(f57.class, str);
    }

    public static f57[] values() {
        return (f57[]) f8853l.clone();
    }
}
