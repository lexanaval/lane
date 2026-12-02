package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ao0 {

    /* JADX INFO: renamed from: a */
    public static final zn0 f1370a = new zn0(jo7.m5801h(4294953595L), zl5.m13005E(new pe8(jo7.m5801h(4286080063L), 4539628425441055867L, 0.9f, 0.62f, 0.12f), new pe8(jo7.m5801h(4282793259L), 4567010310797645578L, 0.9f, 0.6f, 0.1f)));

    /* JADX INFO: renamed from: a */
    public static final zn0 m518a(String str) {
        zn0 zn0Var = f1370a;
        if (str != null && str.length() == 7) {
            int i = 0;
            if (str.charAt(0) == '#') {
                String strM7644f0 = nl8.m7644f0(1, str);
                for (int i2 = 0; i2 < strM7644f0.length(); i2++) {
                    char cCharAt = strM7644f0.charAt(i2);
                    if (('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < 'g') || ('A' <= cCharAt && cCharAt < 'G'))) {
                    }
                }
                String strSubstring = str.substring(1);
                vv6.m11125k(16);
                long jM5801h = jo7.m5801h(Long.parseLong(strSubstring, 16) | 4278190080L);
                List list = zn0Var.f43613b;
                ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                for (Object obj : list) {
                    int i3 = i + 1;
                    if (i < 0) {
                        zl5.m13018R();
                        throw null;
                    }
                    arrayList.add(pe8.m8410a((pe8) obj, jo7.m5779B(bc1.f2448b, jM5801h, i == 0 ? 0.85f : 0.6f), i == 0 ? 0.34f : 0.2f, 14));
                    i = i3;
                }
                return new zn0(jM5801h, arrayList);
            }
        }
        return zn0Var;
    }
}
