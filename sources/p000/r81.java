package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r81 {

    /* JADX INFO: renamed from: i */
    public static final C0431ll f30113i;

    /* JADX INFO: renamed from: j */
    public static final r81 f30114j;

    /* JADX INFO: renamed from: k */
    public static final r81 f30115k;

    /* JADX INFO: renamed from: l */
    public static final r81 f30116l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ r81[] f30117m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ cq2 f30118n;

    /* JADX INFO: Fake field, exist only in values array */
    r81 EF1;

    static {
        r81 r81Var = new r81("UNASSIGNED", 0);
        r81 r81Var2 = new r81("UPPERCASE_LETTER", 1);
        r81 r81Var3 = new r81("LOWERCASE_LETTER", 2);
        r81 r81Var4 = new r81("TITLECASE_LETTER", 3);
        r81 r81Var5 = new r81("MODIFIER_LETTER", 4);
        r81 r81Var6 = new r81("OTHER_LETTER", 5);
        r81 r81Var7 = new r81("NON_SPACING_MARK", 6);
        f30114j = r81Var7;
        r81 r81Var8 = new r81("ENCLOSING_MARK", 7);
        f30115k = r81Var8;
        r81 r81Var9 = new r81("COMBINING_SPACING_MARK", 8);
        f30116l = r81Var9;
        r81[] r81VarArr = {r81Var, r81Var2, r81Var3, r81Var4, r81Var5, r81Var6, r81Var7, r81Var8, r81Var9, new r81("DECIMAL_DIGIT_NUMBER", 9), new r81("LETTER_NUMBER", 10), new r81("OTHER_NUMBER", 11), new r81("SPACE_SEPARATOR", 12), new r81("LINE_SEPARATOR", 13), new r81("PARAGRAPH_SEPARATOR", 14), new r81("CONTROL", 15), new r81("FORMAT", 16), new r81("PRIVATE_USE", 17), new r81("SURROGATE", 18), new r81("DASH_PUNCTUATION", 19), new r81("START_PUNCTUATION", 20), new r81("END_PUNCTUATION", 21), new r81("CONNECTOR_PUNCTUATION", 22), new r81("OTHER_PUNCTUATION", 23), new r81("MATH_SYMBOL", 24), new r81("CURRENCY_SYMBOL", 25), new r81("MODIFIER_SYMBOL", 26), new r81("OTHER_SYMBOL", 27), new r81("INITIAL_QUOTE_PUNCTUATION", 28), new r81("FINAL_QUOTE_PUNCTUATION", 29)};
        f30117m = r81VarArr;
        f30118n = new cq2(r81VarArr);
        f30113i = new C0431ll((byte) 6);
    }

    public static r81 valueOf(String str) {
        return (r81) Enum.valueOf(r81.class, str);
    }

    public static r81[] values() {
        return (r81[]) f30117m.clone();
    }
}
