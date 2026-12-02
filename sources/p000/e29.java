package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e29 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7058i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f7059j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f7060k;

    public /* synthetic */ e29(Object obj, Object obj2, byte b) {
        this.f7058i = b;
        this.f7059j = obj;
        this.f7060k = obj2;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        int i;
        int iM7651m0;
        byte b = this.f7058i;
        dc9 dc9Var = dc9.f5870a;
        int i2 = 0;
        Object obj = this.f7060k;
        Object obj2 = this.f7059j;
        switch (b) {
            case 0:
                qe8 qe8Var = (qe8) obj2;
                ef5 ef5Var = (ef5) obj;
                if (qe8Var != null) {
                    ((u32) qe8Var).m10600a();
                }
                ((w73) ef5Var.getValue()).mo240b();
                return dc9Var;
            case 1:
                ((y73) obj2).mo37c(((ih6) obj).f14589d);
                return dc9Var;
            case 2:
                p79 p79Var = (p79) obj2;
                hf3 hf3Var = (hf3) obj;
                vs8 vs8VarM11142b = p79Var.f26926a.m11142b();
                a38 a38Var = (a38) p79Var.f26930e.getValue();
                y04 y04Var = new y04((byte) 2);
                StringBuilder sb = new StringBuilder();
                boolean z = false;
                while (i2 < vs8VarM11142b.f37527k.length()) {
                    int iCodePointAt = Character.codePointAt(vs8VarM11142b, i2);
                    hf3Var.getClass();
                    if (iCodePointAt == 10) {
                        i = 32;
                    } else {
                        i = iCodePointAt == 13 ? 65279 : iCodePointAt;
                    }
                    int iCharCount = Character.charCount(iCodePointAt);
                    if (i != iCodePointAt) {
                        y04Var.m12380i(sb.length(), sb.length() + iCharCount, Character.charCount(i));
                        z = true;
                    }
                    sb.appendCodePoint(i);
                    i2 += iCharCount;
                }
                CharSequence string = z ? sb.toString() : vs8VarM11142b;
                if (string == vs8VarM11142b) {
                    return null;
                }
                long jM1400n = bz4.m1400n(vs8VarM11142b.f37528l, y04Var, a38Var);
                dx8 dx8Var = vs8VarM11142b.f37529m;
                return new n79(new vs8(string, jM1400n, dx8Var != null ? new dx8(bz4.m1400n(dx8Var.f6870a, y04Var, a38Var)) : null, null, null, null, null, 120), y04Var);
            case 3:
                vd9 vd9Var = (vd9) obj;
                String str = vd9Var.f36926p;
                if (((ArrayList) obj2).isEmpty() || (iM7651m0 = nl8.m7651m0(str, '/', vd9Var.f36928r.f7443i.length() + 3, 4)) == -1) {
                    return "";
                }
                int iM7653o0 = nl8.m7653o0(str, new char[]{'?', '#'}, iM7651m0, false);
                return iM7653o0 == -1 ? str.substring(iM7651m0) : str.substring(iM7651m0, iM7653o0);
            default:
                List list = (List) obj;
                List list2 = ((mg4) obj2).m7175g().f4247n;
                ArrayList arrayList = new ArrayList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    yp0 yp0Var = (yp0) xb1.m12061l0(((dg4) it.next()).f6107a, list);
                    if (yp0Var != null) {
                        arrayList.add(yp0Var);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    if (hashSet.add(((yp0) obj3).f42175a.f37402j)) {
                        arrayList2.add(obj3);
                    }
                }
                return xb1.m12033M0(arrayList2, 2);
        }
    }
}
