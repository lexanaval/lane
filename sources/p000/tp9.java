package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class tp9 {

    /* JADX INFO: renamed from: k */
    public static final pp9 f34511k;

    /* JADX INFO: renamed from: l */
    public static final qp9 f34512l;

    /* JADX INFO: renamed from: m */
    public static final rp9 f34513m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ tp9[] f34514n;

    /* JADX INFO: renamed from: i */
    public final up9 f34515i;

    /* JADX INFO: renamed from: j */
    public final byte f34516j;

    /* JADX INFO: Fake field, exist only in values array */
    tp9 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    tp9 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    tp9 EF2;

    static {
        tp9 tp9Var = new tp9("DOUBLE", 0, up9.f35988l, 1);
        tp9 tp9Var2 = new tp9("FLOAT", 1, up9.f35987k, 5);
        up9 up9Var = up9.f35986j;
        tp9 tp9Var3 = new tp9("INT64", 2, up9Var, 0);
        tp9 tp9Var4 = new tp9("UINT64", 3, up9Var, 0);
        up9 up9Var2 = up9.f35985i;
        tp9 tp9Var5 = new tp9("INT32", 4, up9Var2, 0);
        tp9 tp9Var6 = new tp9("FIXED64", 5, up9Var, 1);
        tp9 tp9Var7 = new tp9("FIXED32", 6, up9Var2, 5);
        tp9 tp9Var8 = new tp9("BOOL", 7, up9.f35989m, 0);
        pp9 pp9Var = new pp9("STRING", 8, up9.f35990n, 2);
        f34511k = pp9Var;
        up9 up9Var3 = up9.f35993q;
        qp9 qp9Var = new qp9("GROUP", 9, up9Var3, 3);
        f34512l = qp9Var;
        rp9 rp9Var = new rp9("MESSAGE", 10, up9Var3, 2);
        f34513m = rp9Var;
        f34514n = new tp9[]{tp9Var, tp9Var2, tp9Var3, tp9Var4, tp9Var5, tp9Var6, tp9Var7, tp9Var8, pp9Var, qp9Var, rp9Var, new sp9("BYTES", 11, up9.f35991o, 2), new tp9("UINT32", 12, up9Var2, 0), new tp9("ENUM", 13, up9.f35992p, 0), new tp9("SFIXED32", 14, up9Var2, 5), new tp9("SFIXED64", 15, up9Var, 1), new tp9("SINT32", 16, up9Var2, 0), new tp9("SINT64", 17, up9Var, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tp9(String str, int i, up9 up9Var, int i2) {
        super(str, i);
        this.f34515i = up9Var;
        this.f34516j = i2;
    }

    public static tp9 valueOf(String str) {
        return (tp9) Enum.valueOf(tp9.class, str);
    }

    public static tp9[] values() {
        return (tp9[]) f34514n.clone();
    }
}
