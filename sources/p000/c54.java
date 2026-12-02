package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c54 {

    /* JADX INFO: renamed from: a */
    public static final oy3 f3730a = mr9.m7294b(hl8.f12990a, "kotlinx.serialization.json.JsonUnquotedLiteral");

    /* JADX INFO: renamed from: a */
    public static final y54 m1585a(Boolean bool) {
        return new o54(bool, false, null);
    }

    /* JADX INFO: renamed from: b */
    public static final y54 m1586b(Number number) {
        return new o54(number, false, null);
    }

    /* JADX INFO: renamed from: c */
    public static final y54 m1587c(String str) {
        return str == null ? r54.INSTANCE : new o54(str, true, null);
    }

    /* JADX INFO: renamed from: d */
    public static final void m1588d(b54 b54Var, String str) {
        throw new IllegalArgumentException("Element " + fk7.m3566a(b54Var.getClass()) + " is not a " + str);
    }

    /* JADX INFO: renamed from: e */
    public static final Boolean m1589e(y54 y54Var) {
        String strMo7799a = y54Var.mo7799a();
        String[] strArr = bl8.f2920a;
        strMo7799a.getClass();
        if (strMo7799a.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (strMo7799a.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final Integer m1590f(y54 y54Var) {
        Long lValueOf;
        try {
            lValueOf = Long.valueOf(m1593i(y54Var));
        } catch (u44 unused) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (-2147483648L <= jLongValue && jLongValue <= 2147483647L) {
                return Integer.valueOf((int) jLongValue);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final u54 m1591g(b54 b54Var) {
        b54Var.getClass();
        u54 u54Var = b54Var instanceof u54 ? (u54) b54Var : null;
        if (u54Var != null) {
            return u54Var;
        }
        m1588d(b54Var, "JsonObject");
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public static final y54 m1592h(b54 b54Var) {
        y54 y54Var = b54Var instanceof y54 ? (y54) b54Var : null;
        if (y54Var != null) {
            return y54Var;
        }
        m1588d(b54Var, "JsonPrimitive");
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public static final long m1593i(y54 y54Var) {
        al8 al8VarM1390d = bz4.m1390d(e44.f7100d, y54Var.mo7799a());
        String str = al8VarM1390d.f1034o;
        long jM11739k = al8VarM1390d.m11739k();
        if (al8VarM1390d.mo382h() == 10) {
            return jM11739k;
        }
        int i = al8VarM1390d.f39487j;
        int i2 = i > 0 ? i - 1 : i;
        AbstractC0855x0.m11731s(al8VarM1390d, ml1.m7224l("Expected input to contain a single valid number, but got '", (i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' after it"), i2, null, 4);
        throw null;
    }
}
