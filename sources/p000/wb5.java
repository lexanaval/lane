package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wb5 {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ wb5[] f38468i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ cq2 f38469j;

    /* JADX INFO: Fake field, exist only in values array */
    wb5 EF5;

    static {
        wb5[] wb5VarArr = {new wb5("JANUARY", 0), new wb5("FEBRUARY", 1), new wb5("MARCH", 2), new wb5("APRIL", 3), new wb5("MAY", 4), new wb5("JUNE", 5), new wb5("JULY", 6), new wb5("AUGUST", 7), new wb5("SEPTEMBER", 8), new wb5("OCTOBER", 9), new wb5("NOVEMBER", 10), new wb5("DECEMBER", 11)};
        f38468i = wb5VarArr;
        f38469j = new cq2(wb5VarArr);
    }

    public static wb5 valueOf(String str) {
        return (wb5) Enum.valueOf(wb5.class, str);
    }

    public static wb5[] values() {
        return (wb5[]) f38468i.clone();
    }
}
