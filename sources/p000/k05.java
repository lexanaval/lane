package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k05 {

    /* JADX INFO: renamed from: a */
    public final j05 f17112a;

    public k05(pp9 pp9Var, rp9 rp9Var, pv6 pv6Var) {
        this.f17112a = new j05((Object) pp9Var, (Object) rp9Var, (Object) pv6Var, (byte) 0);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0104  */
    /* JADX WARN: Code duplicated, block: B:41:0x010d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0113  */
    /* JADX WARN: Code duplicated, block: B:44:0x0123  */
    /* JADX WARN: Code duplicated, block: B:45:0x0134  */
    /* JADX WARN: Code duplicated, block: B:47:0x013c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0144  */
    /* JADX WARN: Code duplicated, block: B:50:0x0151  */
    /* JADX WARN: Code duplicated, block: B:51:0x015d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0161  */
    /* JADX WARN: Code duplicated, block: B:55:0x016f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0177  */
    /* JADX WARN: Code duplicated, block: B:57:0x0184  */
    /* JADX WARN: Code duplicated, block: B:58:0x018d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0191  */
    /* JADX WARN: Code duplicated, block: B:61:0x019c  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x01af  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:67:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01de  */
    /* JADX INFO: renamed from: a */
    public static int m5939a(j05 j05Var, Object obj, Object obj2) {
        int iM8349i;
        int size;
        int iM8348h;
        int i;
        rp9 rp9Var;
        int iM8347g;
        int size2;
        int iM8348h2;
        pp9 pp9Var = (pp9) j05Var.f15462j;
        int i2 = rt2.f31118c;
        int iM8349i2 = 1;
        int iM8347g2 = pb1.m8347g(1);
        qp9 qp9Var = tp9.f34512l;
        if (pp9Var == qp9Var) {
            iM8347g2 <<= 1;
        }
        switch (pp9Var.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iM8349i = 8;
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue << 1) ^ (iIntValue >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue << 1) ^ (jLongValue >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 1:
                ((Float) obj).getClass();
                iM8349i = 4;
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue2 << 1) ^ (iIntValue2 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue2 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue2 << 1) ^ (jLongValue2 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 2:
                iM8349i = pb1.m8349i(((Long) obj).longValue());
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue3 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue3 << 1) ^ (iIntValue3 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue3 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue3 << 1) ^ (jLongValue3 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 3:
                iM8349i = pb1.m8349i(((Long) obj).longValue());
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue4 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue4 << 1) ^ (iIntValue4 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue4 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue4 << 1) ^ (jLongValue4 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 4:
                iM8349i = pb1.m8349i(((Integer) obj).intValue());
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue5 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue5 << 1) ^ (iIntValue5 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue5 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue5 << 1) ^ (jLongValue5 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Long) obj).getClass();
                iM8349i = 8;
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue6 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue6 << 1) ^ (iIntValue6 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue6 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue6 << 1) ^ (jLongValue6 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj).getClass();
                iM8349i = 4;
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue7 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue7 << 1) ^ (iIntValue7 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue7 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue7 << 1) ^ (jLongValue7 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Boolean) obj).getClass();
                iM8349i = 1;
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue8 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue8 << 1) ^ (iIntValue8 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue8 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue8 << 1) ^ (jLongValue8 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                if (obj instanceof i41) {
                    size = ((i41) obj).size();
                    iM8348h = pb1.m8348h(size);
                    iM8349i = size + iM8348h;
                } else {
                    iM8349i = pb1.m8346f((String) obj);
                }
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue9 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue9 << 1) ^ (iIntValue9 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue9 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue9 << 1) ^ (jLongValue9 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 9:
                iM8349i = ((t93) ((AbstractC0190f1) obj)).mo3231a(null);
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue10 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue10 << 1) ^ (iIntValue10 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue10 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue10 << 1) ^ (jLongValue10 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 10:
                size = ((t93) ((AbstractC0190f1) obj)).mo3231a(null);
                iM8348h = pb1.m8348h(size);
                iM8349i = size + iM8348h;
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue11 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue11 << 1) ^ (iIntValue11 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue11 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue11 << 1) ^ (jLongValue11 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 11:
                if (obj instanceof i41) {
                    size = ((i41) obj).size();
                    iM8348h = pb1.m8348h(size);
                } else {
                    size = ((byte[]) obj).length;
                    iM8348h = pb1.m8348h(size);
                }
                iM8349i = size + iM8348h;
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue12 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue12 << 1) ^ (iIntValue12 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue12 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue12 << 1) ^ (jLongValue12 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 12:
                iM8349i = pb1.m8348h(((Integer) obj).intValue());
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue13 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue13 << 1) ^ (iIntValue13 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue13 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue13 << 1) ^ (jLongValue13 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 13:
                iM8349i = pb1.m8349i(((Integer) obj).intValue());
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue14 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue14 << 1) ^ (iIntValue14 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue14 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue14 << 1) ^ (jLongValue14 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 14:
                ((Integer) obj).getClass();
                iM8349i = 4;
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue15 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue15 << 1) ^ (iIntValue15 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue15 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue15 << 1) ^ (jLongValue15 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 15:
                ((Long) obj).getClass();
                iM8349i = 8;
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue16 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue16 << 1) ^ (iIntValue16 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue16 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue16 << 1) ^ (jLongValue16 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 16:
                int iIntValue17 = ((Integer) obj).intValue();
                iM8349i = pb1.m8348h((iIntValue17 << 1) ^ (iIntValue17 >> 31));
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue18 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue18 << 1) ^ (iIntValue18 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue17 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue17 << 1) ^ (jLongValue17 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 17:
                long jLongValue18 = ((Long) obj).longValue();
                iM8349i = pb1.m8349i((jLongValue18 << 1) ^ (jLongValue18 >> 63));
                i = iM8349i + iM8347g2;
                rp9Var = (rp9) j05Var.f15463k;
                iM8347g = pb1.m8347g(2);
                if (rp9Var == qp9Var) {
                    iM8347g <<= 1;
                }
                switch (rp9Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 2:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 3:
                        iM8349i2 = pb1.m8349i(((Long) obj2).longValue());
                        return iM8349i2 + iM8347g + i;
                    case 4:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iM8349i2 + iM8347g + i;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                            iM8349i2 = iM8348h2 + size2;
                        } else {
                            iM8349i2 = pb1.m8346f((String) obj2);
                        }
                        return iM8349i2 + iM8347g + i;
                    case 9:
                        iM8349i2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        return iM8349i2 + iM8347g + i;
                    case 10:
                        size2 = ((t93) ((AbstractC0190f1) obj2)).mo3231a(null);
                        iM8348h2 = pb1.m8348h(size2);
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 11:
                        if (obj2 instanceof i41) {
                            size2 = ((i41) obj2).size();
                            iM8348h2 = pb1.m8348h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM8348h2 = pb1.m8348h(size2);
                        }
                        iM8349i2 = iM8348h2 + size2;
                        return iM8349i2 + iM8347g + i;
                    case 12:
                        iM8349i2 = pb1.m8348h(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 13:
                        iM8349i2 = pb1.m8349i(((Integer) obj2).intValue());
                        return iM8349i2 + iM8347g + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM8349i2 = 4;
                        return iM8349i2 + iM8347g + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM8349i2 = 8;
                        return iM8349i2 + iM8347g + i;
                    case 16:
                        int iIntValue19 = ((Integer) obj2).intValue();
                        iM8349i2 = pb1.m8348h((iIntValue19 << 1) ^ (iIntValue19 >> 31));
                        return iM8349i2 + iM8347g + i;
                    case 17:
                        long jLongValue19 = ((Long) obj2).longValue();
                        iM8349i2 = pb1.m8349i((jLongValue19 << 1) ^ (jLongValue19 >> 63));
                        return iM8349i2 + iM8347g + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}
