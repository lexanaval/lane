package p000;

import android.app.RemoteAction;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class as8 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f1606i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f1607j;

    public /* synthetic */ as8(Object obj, byte b) {
        this.f1606i = b;
        this.f1607j = obj;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f1606i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f1607j;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj;
                ((Integer) obj2).intValue();
                k93Var.m6065c0(-1376593684);
                String string = ((RemoteAction) obj3).getTitle().toString();
                k93Var.m6090p(false);
                return string;
            case 1:
                ((Integer) obj2).getClass();
                ((ww8) obj3).m11699a(i15.m4828F(1), (k93) obj);
                return dc9Var;
            case 2:
                ((Integer) obj2).getClass();
                cr4.m2067c((r49) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 3:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).floatValue();
                ((gy5) obj3).m4325i(fFloatValue);
                return dc9Var;
            case 4:
                String str = (String) obj;
                List list = (List) obj2;
                str.getClass();
                list.getClass();
                ((ab9) obj3).f483i.mo5297j0(str, list);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                jr5 jr5Var = (jr5) obj3;
                String str2 = (String) obj;
                List list2 = (List) obj2;
                str2.getClass();
                list2.getClass();
                if (!"Content-Length".equals(str2) && !"Content-Type".equals(str2)) {
                    if (ph9.f27301a.contains(str2)) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            jr5Var.mo5o(str2, (String) it.next());
                        }
                    } else {
                        jr5Var.mo5o(str2, xb1.m12066q0(list2, "Cookie".equals(str2) ? "; " : ",", null, null, null, 62));
                    }
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                jp9.m5828d((Long) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new p04(((long) ((kx0) obj3).mo5325a(0, (int) (((x04) obj).f39501a >> 32), (ce4) obj2)) << 32);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new p04(((long) ((lx0) obj3).m6999a(0, (int) (((x04) obj).f39501a & 4294967295L))) & 4294967295L);
            default:
                return new p04(((mx0) obj3).mo5889a(0L, ((x04) obj).f39501a, (ce4) obj2));
        }
    }

    public /* synthetic */ as8(Object obj, int i, byte b) {
        this.f1606i = b;
        this.f1607j = obj;
    }
}
