package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ss8 {

    /* JADX INFO: renamed from: i */
    public static final ss8 f32817i;

    /* JADX INFO: renamed from: j */
    public static final ss8 f32818j;

    /* JADX INFO: renamed from: k */
    public static final ss8 f32819k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ ss8[] f32820l;

    static {
        ss8 ss8Var = new ss8("Insert", 0);
        f32817i = ss8Var;
        ss8 ss8Var2 = new ss8("Delete", 1);
        f32818j = ss8Var2;
        ss8 ss8Var3 = new ss8("Replace", 2);
        f32819k = ss8Var3;
        f32820l = new ss8[]{ss8Var, ss8Var2, ss8Var3};
    }

    public static ss8 valueOf(String str) {
        return (ss8) Enum.valueOf(ss8.class, str);
    }

    public static ss8[] values() {
        return (ss8[]) f32820l.clone();
    }
}
