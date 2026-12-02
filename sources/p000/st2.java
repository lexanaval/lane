package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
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
public final class st2 {

    /* JADX INFO: renamed from: j */
    public static final st2 f32838j;

    /* JADX INFO: renamed from: k */
    public static final st2 f32839k;

    /* JADX INFO: renamed from: l */
    public static final st2[] f32840l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ st2[] f32841m;

    /* JADX INFO: renamed from: i */
    public final byte f32842i;

    /* JADX INFO: Fake field, exist only in values array */
    st2 EF0;

    static {
        o34 o34Var = o34.DOUBLE;
        st2 st2Var = new st2("DOUBLE", 0, 0, 1, o34Var);
        o34 o34Var2 = o34.FLOAT;
        st2 st2Var2 = new st2("FLOAT", 1, 1, 1, o34Var2);
        o34 o34Var3 = o34.LONG;
        st2 st2Var3 = new st2("INT64", 2, 2, 1, o34Var3);
        st2 st2Var4 = new st2("UINT64", 3, 3, 1, o34Var3);
        o34 o34Var4 = o34.INT;
        st2 st2Var5 = new st2("INT32", 4, 4, 1, o34Var4);
        st2 st2Var6 = new st2("FIXED64", 5, 5, 1, o34Var3);
        st2 st2Var7 = new st2("FIXED32", 6, 6, 1, o34Var4);
        o34 o34Var5 = o34.BOOLEAN;
        st2 st2Var8 = new st2("BOOL", 7, 7, 1, o34Var5);
        o34 o34Var6 = o34.STRING;
        st2 st2Var9 = new st2("STRING", 8, 8, 1, o34Var6);
        o34 o34Var7 = o34.MESSAGE;
        st2 st2Var10 = new st2("MESSAGE", 9, 9, 1, o34Var7);
        o34 o34Var8 = o34.BYTE_STRING;
        st2 st2Var11 = new st2("BYTES", 10, 10, 1, o34Var8);
        st2 st2Var12 = new st2("UINT32", 11, 11, 1, o34Var4);
        o34 o34Var9 = o34.ENUM;
        st2 st2Var13 = new st2("ENUM", 12, 12, 1, o34Var9);
        st2 st2Var14 = new st2("SFIXED32", 13, 13, 1, o34Var4);
        st2 st2Var15 = new st2("SFIXED64", 14, 14, 1, o34Var3);
        st2 st2Var16 = new st2("SINT32", 15, 15, 1, o34Var4);
        st2 st2Var17 = new st2("SINT64", 16, 16, 1, o34Var3);
        st2 st2Var18 = new st2("GROUP", 17, 17, 1, o34Var7);
        st2 st2Var19 = new st2("DOUBLE_LIST", 18, 18, 2, o34Var);
        st2 st2Var20 = new st2("FLOAT_LIST", 19, 19, 2, o34Var2);
        st2 st2Var21 = new st2("INT64_LIST", 20, 20, 2, o34Var3);
        st2 st2Var22 = new st2("UINT64_LIST", 21, 21, 2, o34Var3);
        st2 st2Var23 = new st2("INT32_LIST", 22, 22, 2, o34Var4);
        st2 st2Var24 = new st2("FIXED64_LIST", 23, 23, 2, o34Var3);
        st2 st2Var25 = new st2("FIXED32_LIST", 24, 24, 2, o34Var4);
        st2 st2Var26 = new st2("BOOL_LIST", 25, 25, 2, o34Var5);
        st2 st2Var27 = new st2("STRING_LIST", 26, 26, 2, o34Var6);
        st2 st2Var28 = new st2("MESSAGE_LIST", 27, 27, 2, o34Var7);
        st2 st2Var29 = new st2("BYTES_LIST", 28, 28, 2, o34Var8);
        st2 st2Var30 = new st2("UINT32_LIST", 29, 29, 2, o34Var4);
        st2 st2Var31 = new st2("ENUM_LIST", 30, 30, 2, o34Var9);
        st2 st2Var32 = new st2("SFIXED32_LIST", 31, 31, 2, o34Var4);
        st2 st2Var33 = new st2("SFIXED64_LIST", 32, 32, 2, o34Var3);
        st2 st2Var34 = new st2("SINT32_LIST", 33, 33, 2, o34Var4);
        st2 st2Var35 = new st2("SINT64_LIST", 34, 34, 2, o34Var3);
        st2 st2Var36 = new st2("DOUBLE_LIST_PACKED", 35, 35, 3, o34Var);
        f32838j = st2Var36;
        st2 st2Var37 = new st2("FLOAT_LIST_PACKED", 36, 36, 3, o34Var2);
        st2 st2Var38 = new st2("INT64_LIST_PACKED", 37, 37, 3, o34Var3);
        st2 st2Var39 = new st2("UINT64_LIST_PACKED", 38, 38, 3, o34Var3);
        st2 st2Var40 = new st2("INT32_LIST_PACKED", 39, 39, 3, o34Var4);
        st2 st2Var41 = new st2("FIXED64_LIST_PACKED", 40, 40, 3, o34Var3);
        st2 st2Var42 = new st2("FIXED32_LIST_PACKED", 41, 41, 3, o34Var4);
        st2 st2Var43 = new st2("BOOL_LIST_PACKED", 42, 42, 3, o34Var5);
        st2 st2Var44 = new st2("UINT32_LIST_PACKED", 43, 43, 3, o34Var4);
        st2 st2Var45 = new st2("ENUM_LIST_PACKED", 44, 44, 3, o34Var9);
        st2 st2Var46 = new st2("SFIXED32_LIST_PACKED", 45, 45, 3, o34Var4);
        st2 st2Var47 = new st2("SFIXED64_LIST_PACKED", 46, 46, 3, o34Var3);
        st2 st2Var48 = new st2("SINT32_LIST_PACKED", 47, 47, 3, o34Var4);
        st2 st2Var49 = new st2("SINT64_LIST_PACKED", 48, 48, 3, o34Var3);
        f32839k = st2Var49;
        f32841m = new st2[]{st2Var, st2Var2, st2Var3, st2Var4, st2Var5, st2Var6, st2Var7, st2Var8, st2Var9, st2Var10, st2Var11, st2Var12, st2Var13, st2Var14, st2Var15, st2Var16, st2Var17, st2Var18, st2Var19, st2Var20, st2Var21, st2Var22, st2Var23, st2Var24, st2Var25, st2Var26, st2Var27, st2Var28, st2Var29, st2Var30, st2Var31, st2Var32, st2Var33, st2Var34, st2Var35, st2Var36, st2Var37, st2Var38, st2Var39, st2Var40, st2Var41, st2Var42, st2Var43, st2Var44, st2Var45, st2Var46, st2Var47, st2Var48, st2Var49, new st2("GROUP_LIST", 49, 49, 2, o34Var7), new st2("MAP", 50, 50, 4, o34.VOID)};
        st2[] st2VarArrValues = values();
        f32840l = new st2[st2VarArrValues.length];
        for (st2 st2Var50 : st2VarArrValues) {
            f32840l[st2Var50.f32842i] = st2Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public st2(String str, int i, int i2, int i3, o34 o34Var) {
        super(str, i);
        this.f32842i = i2;
        int iM8171B = ov6.m8171B(i3);
        if (iM8171B == 1 || iM8171B == 3) {
            Class cls = o34Var.f24787i;
        }
        if (i3 == 1) {
            o34Var.ordinal();
        }
    }

    public static st2 valueOf(String str) {
        return (st2) Enum.valueOf(st2.class, str);
    }

    public static st2[] values() {
        return (st2[]) f32841m.clone();
    }
}
