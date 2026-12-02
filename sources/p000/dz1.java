package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dz1 {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ dz1[] f6932i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ cq2 f6933j;

    /* JADX INFO: Fake field, exist only in values array */
    dz1 EF5;

    static {
        dz1[] dz1VarArr = {new dz1("MONDAY", 0), new dz1("TUESDAY", 1), new dz1("WEDNESDAY", 2), new dz1("THURSDAY", 3), new dz1("FRIDAY", 4), new dz1("SATURDAY", 5), new dz1("SUNDAY", 6)};
        f6932i = dz1VarArr;
        f6933j = new cq2(dz1VarArr);
    }

    public static dz1 valueOf(String str) {
        return (dz1) Enum.valueOf(dz1.class, str);
    }

    public static dz1[] values() {
        return (dz1[]) f6932i.clone();
    }
}
