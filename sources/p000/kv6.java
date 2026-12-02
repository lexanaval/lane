package p000;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kv6 extends t93 {
    private static final kv6 DEFAULT_INSTANCE;
    private static volatile sy5 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private n05 preferences_ = n05.f23086j;

    static {
        kv6 kv6Var = new kv6();
        DEFAULT_INSTANCE = kv6Var;
        t93.m10121j(kv6.class, kv6Var);
    }

    /* JADX INFO: renamed from: n */
    public static iv6 m6404n() {
        return (iv6) ((r93) DEFAULT_INSTANCE.mo6406c(5));
    }

    /* JADX INFO: renamed from: o */
    public static kv6 m6405o(FileInputStream fileInputStream) {
        kv6 kv6Var = DEFAULT_INSTANCE;
        mb1 mb1Var = new mb1(fileInputStream);
        ps2 ps2VarM8489a = ps2.m8489a();
        t93 t93VarM10124i = kv6Var.m10124i();
        try {
            xa7 xa7Var = xa7.f40023c;
            xa7Var.getClass();
            lx7 lx7VarM12010a = xa7Var.m12010a(t93VarM10124i.getClass());
            ob1 ob1Var = (ob1) mb1Var.f23495j;
            if (ob1Var == null) {
                ob1Var = new ob1(mb1Var);
            }
            lx7VarM12010a.mo7007f(t93VarM10124i, ob1Var, ps2VarM8489a);
            lx7VarM12010a.mo7004c(t93VarM10124i);
            if (t93.m10120f(t93VarM10124i, true)) {
                return (kv6) t93VarM10124i;
            }
            throw new k24(new zb9().getMessage());
        } catch (RuntimeException e) {
            if (e.getCause() instanceof k24) {
                throw ((k24) e.getCause());
            }
            throw e;
        } catch (k24 e2) {
            if (e2.f17174i) {
                throw new k24(e2.getMessage(), e2);
            }
            throw e2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof k24) {
                throw ((k24) e3.getCause());
            }
            throw new k24(e3.getMessage(), e3);
        } catch (zb9 e4) {
            throw new k24(e4.getMessage());
        }
    }

    @Override // p000.t93
    /* JADX INFO: renamed from: c */
    public final Object mo6406c(int i) {
        sy5 s93Var;
        switch (ov6.m8171B(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new he7(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", jv6.f16826a});
            case 3:
                return new kv6();
            case 4:
                return new iv6(DEFAULT_INSTANCE);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return DEFAULT_INSTANCE;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                sy5 sy5Var = PARSER;
                if (sy5Var != null) {
                    return sy5Var;
                }
                synchronized (kv6.class) {
                    s93Var = PARSER;
                    if (s93Var == null) {
                        s93Var = new s93();
                        PARSER = s93Var;
                    }
                    break;
                }
                return s93Var;
            default:
                fr2.m3607c();
                return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final Map m6407l() {
        return Collections.unmodifiableMap(this.preferences_);
    }

    /* JADX INFO: renamed from: m */
    public final n05 m6408m() {
        n05 n05Var = this.preferences_;
        if (n05Var.f23087i) {
            return n05Var;
        }
        n05 n05VarM7398c = n05Var.m7398c();
        this.preferences_ = n05VarM7398c;
        return n05VarM7398c;
    }
}
