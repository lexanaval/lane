package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uv4 {

    /* JADX INFO: renamed from: i */
    public static final uv4 f36182i;

    /* JADX INFO: renamed from: j */
    public static final uv4 f36183j;

    /* JADX INFO: renamed from: k */
    public static final uv4 f36184k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ uv4[] f36185l;

    static {
        uv4 uv4Var = new uv4("Notifications", 0);
        f36182i = uv4Var;
        uv4 uv4Var2 = new uv4("AddLibrary", 1);
        f36183j = uv4Var2;
        uv4 uv4Var3 = new uv4("AddFriends", 2);
        f36184k = uv4Var3;
        f36185l = new uv4[]{uv4Var, uv4Var2, uv4Var3};
    }

    public static uv4 valueOf(String str) {
        return (uv4) Enum.valueOf(uv4.class, str);
    }

    public static uv4[] values() {
        return (uv4[]) f36185l.clone();
    }
}
