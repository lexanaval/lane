package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ry2 {

    /* JADX INFO: renamed from: i */
    public static final ry2 f31301i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ ry2[] f31302j;

    /* JADX INFO: Fake field, exist only in values array */
    ry2 EF0;

    static {
        ry2 ry2Var = new ry2("Visible", 0);
        ry2 ry2Var2 = new ry2("Clip", 1);
        f31301i = ry2Var2;
        f31302j = new ry2[]{ry2Var, ry2Var2, new ry2("ExpandIndicator", 2), new ry2("ExpandOrCollapseIndicator", 3)};
    }

    public static ry2 valueOf(String str) {
        return (ry2) Enum.valueOf(ry2.class, str);
    }

    public static ry2[] values() {
        return (ry2[]) f31302j.clone();
    }
}
