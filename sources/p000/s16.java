package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s16 extends AbstractC0264h1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31426i;

    /* JADX INFO: renamed from: j */
    public final q16 f31427j;

    public /* synthetic */ s16(q16 q16Var, byte b) {
        this.f31426i = b;
        this.f31427j = q16Var;
    }

    @Override // p000.AbstractC0264h1
    /* JADX INFO: renamed from: a */
    public final int mo2805a() {
        switch (this.f31426i) {
            case 0:
                break;
        }
        return this.f31427j.f28224n;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f31426i) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f31426i) {
            case 0:
                this.f31427j.clear();
                break;
            default:
                this.f31427j.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f31426i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                q16 q16Var = this.f31427j;
                Object obj2 = q16Var.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && q16Var.containsKey(entry.getKey());
            default:
                return this.f31427j.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.f31426i;
        q16 q16Var = this.f31427j;
        switch (b) {
            case 0:
                return new t16(q16Var);
            default:
                t89[] t89VarArr = new t89[8];
                for (int i = 0; i < 8; i++) {
                    t89VarArr[i] = new u89((byte) 1);
                }
                return new u16(q16Var, t89VarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f31426i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.f31427j.remove(entry.getKey(), entry.getValue());
            default:
                q16 q16Var = this.f31427j;
                if (!q16Var.containsKey(obj)) {
                    return false;
                }
                q16Var.remove(obj);
                return true;
        }
    }
}
