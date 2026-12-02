package p000;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mv6 extends t93 {
    private static final mv6 DEFAULT_INSTANCE;
    private static volatile sy5 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private h14 strings_ = ya7.f41614l;

    static {
        mv6 mv6Var = new mv6();
        DEFAULT_INSTANCE = mv6Var;
        t93.m10121j(mv6.class, mv6Var);
    }

    /* JADX INFO: renamed from: m */
    public static mv6 m7336m() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: o */
    public static lv6 m7337o() {
        return (lv6) ((r93) DEFAULT_INSTANCE.mo6406c(5));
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
                return new he7(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new mv6();
            case 4:
                return new lv6(DEFAULT_INSTANCE);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return DEFAULT_INSTANCE;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                sy5 sy5Var = PARSER;
                if (sy5Var != null) {
                    return sy5Var;
                }
                synchronized (mv6.class) {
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
    public final void m7338l(Iterable iterable) {
        h14 h14VarM12564c = this.strings_;
        if (!((ya7) h14VarM12564c).f41615i) {
            ya7 ya7Var = (ya7) h14VarM12564c;
            int i = ya7Var.f41617k;
            h14VarM12564c = ya7Var.m12564c(i == 0 ? 10 : i << 1);
            this.strings_ = h14VarM12564c;
        }
        Charset charset = i14.f13605a;
        if (iterable instanceof gj4) {
            ((gj4) iterable).m4114d();
            px7.m8567c();
            return;
        }
        if (iterable instanceof q37) {
            ((ya7) h14VarM12564c).addAll((Collection) iterable);
            return;
        }
        if ((h14VarM12564c instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) h14VarM12564c).ensureCapacity(((Collection) iterable).size() + ((ya7) h14VarM12564c).f41617k);
        }
        ya7 ya7Var2 = (ya7) h14VarM12564c;
        int i2 = ya7Var2.f41617k;
        for (Object obj : iterable) {
            if (obj == null) {
                String str = "Element at index " + (ya7Var2.f41617k - i2) + " is null.";
                for (int i3 = ya7Var2.f41617k - 1; i3 >= i2; i3--) {
                    ya7Var2.remove(i3);
                }
                fr2.m3614m(str);
                return;
            }
            ya7Var2.add(obj);
        }
    }

    /* JADX INFO: renamed from: n */
    public final h14 m7339n() {
        return this.strings_;
    }
}
