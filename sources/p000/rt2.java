package p000;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rt2 {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f31118c = 0;

    /* JADX INFO: renamed from: a */
    public final lc8 f31119a = lc8.m6727g();

    /* JADX INFO: renamed from: b */
    public boolean f31120b;

    static {
        new rt2(0);
    }

    public rt2(int i) {
        m9419a();
        m9419a();
    }

    /* JADX INFO: renamed from: b */
    public static void m9418b(pb1 pb1Var, tp9 tp9Var, int i, Object obj) throws IOException {
        if (tp9Var == tp9.f34512l) {
            pb1Var.m8350A(i, 3);
            ((AbstractC0190f1) obj).mo3232b(pb1Var);
            pb1Var.m8350A(i, 4);
        }
        pb1Var.m8350A(i, tp9Var.f34516j);
        switch (tp9Var.ordinal()) {
            case 0:
                pb1Var.m8370t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                pb1Var.m8368r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                pb1Var.m8354E(((Long) obj).longValue());
                break;
            case 3:
                pb1Var.m8354E(((Long) obj).longValue());
                break;
            case 4:
                pb1Var.m8372v(((Integer) obj).intValue());
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                pb1Var.m8370t(((Long) obj).longValue());
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                pb1Var.m8368r(((Integer) obj).intValue());
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                pb1Var.m8362l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                if (!(obj instanceof i41)) {
                    pb1Var.m8376z((String) obj);
                } else {
                    pb1Var.m8366p((i41) obj);
                }
                break;
            case 9:
                ((AbstractC0190f1) obj).mo3232b(pb1Var);
                break;
            case 10:
                AbstractC0190f1 abstractC0190f1 = (AbstractC0190f1) obj;
                pb1Var.m8352C(((t93) abstractC0190f1).mo3231a(null));
                abstractC0190f1.mo3232b(pb1Var);
                break;
            case 11:
                if (!(obj instanceof i41)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    pb1Var.m8352C(length);
                    pb1Var.m8363m(bArr, 0, length);
                } else {
                    pb1Var.m8366p((i41) obj);
                }
                break;
            case 12:
                pb1Var.m8352C(((Integer) obj).intValue());
                break;
            case 13:
                pb1Var.m8372v(((Integer) obj).intValue());
                break;
            case 14:
                pb1Var.m8368r(((Integer) obj).intValue());
                break;
            case 15:
                pb1Var.m8370t(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                pb1Var.m8352C((iIntValue << 1) ^ (iIntValue >> 31));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                pb1Var.m8354E((jLongValue << 1) ^ (jLongValue >> 63));
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m9419a() {
        if (this.f31120b) {
            return;
        }
        lc8 lc8Var = this.f31119a;
        int size = lc8Var.f19539i.size();
        for (int i = 0; i < size; i++) {
            Map.Entry entryM6730d = lc8Var.m6730d(i);
            if (entryM6730d.getValue() instanceof t93) {
                t93 t93Var = (t93) entryM6730d.getValue();
                t93Var.getClass();
                xa7 xa7Var = xa7.f40023c;
                xa7Var.getClass();
                xa7Var.m12010a(t93Var.getClass()).mo7004c(t93Var);
                t93Var.m10123h();
            }
        }
        if (!lc8Var.f19541k) {
            if (lc8Var.f19539i.size() > 0) {
                lc8Var.m6730d(0).getKey().getClass();
                px7.m8567c();
                return;
            } else {
                Iterator it = lc8Var.m6731e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    px7.m8567c();
                    return;
                }
            }
        }
        if (!lc8Var.f19541k) {
            lc8Var.f19540j = lc8Var.f19540j.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(lc8Var.f19540j);
            lc8Var.f19543m = lc8Var.f19543m.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(lc8Var.f19543m);
            lc8Var.f19541k = true;
        }
        this.f31120b = true;
    }

    public final Object clone() {
        rt2 rt2Var = new rt2();
        lc8 lc8Var = this.f31119a;
        if (lc8Var.f19539i.size() > 0) {
            Map.Entry entryM6730d = lc8Var.m6730d(0);
            if (entryM6730d.getKey() != null) {
                px7.m8567c();
                return null;
            }
            entryM6730d.getValue();
            throw null;
        }
        Iterator it = lc8Var.m6731e().iterator();
        if (!it.hasNext()) {
            return rt2Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            px7.m8567c();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rt2) {
            return this.f31119a.equals(((rt2) obj).f31119a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f31119a.hashCode();
    }

    public rt2() {
    }
}
