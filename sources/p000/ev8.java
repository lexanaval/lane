package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ev8 {

    /* JADX INFO: renamed from: i */
    public static final ev8 f8472i;

    /* JADX INFO: renamed from: j */
    public static final ev8 f8473j;

    /* JADX INFO: renamed from: k */
    public static final ev8 f8474k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ ev8[] f8475l;

    static {
        ev8 ev8Var = new ev8("None", 0);
        f8472i = ev8Var;
        ev8 ev8Var2 = new ev8("Touch", 1);
        f8473j = ev8Var2;
        ev8 ev8Var3 = new ev8("Mouse", 2);
        f8474k = ev8Var3;
        f8475l = new ev8[]{ev8Var, ev8Var2, ev8Var3};
    }

    public static ev8 valueOf(String str) {
        return (ev8) Enum.valueOf(ev8.class, str);
    }

    public static ev8[] values() {
        return (ev8[]) f8475l.clone();
    }
}
