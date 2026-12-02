package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v16 extends AbstractC0893y1 implements qs3 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36405i;

    /* JADX INFO: renamed from: j */
    public final o16 f36406j;

    public /* synthetic */ v16(o16 o16Var, byte b) {
        this.f36405i = b;
        this.f36406j = o16Var;
    }

    @Override // p000.AbstractC0854x
    /* JADX INFO: renamed from: a */
    public final int mo34a() {
        byte b = this.f36405i;
        o16 o16Var = this.f36406j;
        switch (b) {
            case 0:
                break;
        }
        return o16Var.f24676j;
    }

    @Override // p000.AbstractC0854x, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.f36405i;
        o16 o16Var = this.f36406j;
        switch (b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object obj2 = o16Var.get(entry.getKey());
                    if (obj2 != null) {
                        return obj2.equals(entry.getValue());
                    }
                    if (entry.getValue() == null && o16Var.containsKey(entry.getKey())) {
                        return true;
                    }
                }
                return false;
            default:
                return o16Var.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.f36405i;
        o16 o16Var = this.f36406j;
        switch (b) {
            case 0:
                s89 s89Var = o16Var.f24675i;
                t89[] t89VarArr = new t89[8];
                for (int i = 0; i < 8; i++) {
                    t89VarArr[i] = new u89((byte) 0);
                }
                return new w16(s89Var, t89VarArr);
            default:
                s89 s89Var2 = o16Var.f24675i;
                t89[] t89VarArr2 = new t89[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    t89VarArr2[i2] = new u89((byte) 1);
                }
                return new w16(s89Var2, t89VarArr2);
        }
    }
}
