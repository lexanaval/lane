package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p78 {
    static {
        new ij4(new ls7((byte) 16));
    }

    /* JADX INFO: renamed from: a */
    public static final k78 m8320a(m78 m78Var, k93 k93Var) {
        o78 o78Var = ((e15) k93Var.m6078j(h15.f12043a)).f7020c;
        switch (m78Var.ordinal()) {
            case 0:
                return o78Var.f24957h;
            case 1:
                return o78Var.f24954e;
            case 2:
                return o78Var.f24956g;
            case 3:
                return m8321b(o78Var.f24954e);
            case 4:
                return o78Var.f24950a;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return m8321b(o78Var.f24950a);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ot7.f26218a;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return o78Var.f24953d;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                mt7 mt7Var = o78Var.f24953d;
                hb2 hb2Var = l78.f19281i;
                return mt7.m7331c(mt7Var, hb2Var, null, null, hb2Var, 6);
            case 9:
                return o78Var.f24955f;
            case 10:
                mt7 mt7Var2 = o78Var.f24953d;
                hb2 hb2Var2 = l78.f19281i;
                return mt7.m7331c(mt7Var2, null, hb2Var2, hb2Var2, null, 9);
            case 11:
                return m8321b(o78Var.f24953d);
            case 12:
                return o78Var.f24952c;
            case 13:
                return e65.f7205r;
            case 14:
                return o78Var.f24951b;
            default:
                fr2.m3615n();
                return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static mt7 m8321b(mt7 mt7Var) {
        hb2 hb2Var = l78.f19281i;
        return mt7.m7331c(mt7Var, null, null, hb2Var, hb2Var, 3);
    }
}
