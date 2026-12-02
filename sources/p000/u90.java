package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u90 implements InterfaceC0518ny {

    /* JADX INFO: renamed from: i */
    public static final u90 f35296i;

    /* JADX INFO: renamed from: j */
    public static final u90 f35297j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ u90[] f35298k;

    static {
        u90 u90Var = new u90("ReadFailed", 0);
        f35296i = u90Var;
        u90 u90Var2 = new u90("WriteFailed", 1);
        f35297j = u90Var2;
        f35298k = new u90[]{u90Var, u90Var2};
    }

    public static u90 valueOf(String str) {
        return (u90) Enum.valueOf(u90.class, str);
    }

    public static u90[] values() {
        return (u90[]) f35298k.clone();
    }
}
