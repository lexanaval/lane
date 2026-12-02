package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m16 extends q16 {

    /* JADX INFO: renamed from: o */
    public n16 f20674o;

    @Override // p000.q16, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof cb7) {
            return super.containsKey((cb7) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof ai9) {
            return super.containsValue((ai9) obj);
        }
        return false;
    }

    @Override // p000.q16
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final n16 mo7067c() {
        s89 s89Var = this.f28221k;
        n16 n16Var = this.f20674o;
        if (s89Var != n16Var.f24675i) {
            this.f28220j = new C0431ll((byte) 22);
            n16Var = new n16(this.f28221k, this.f28224n);
        }
        this.f20674o = n16Var;
        return n16Var;
    }

    @Override // p000.q16, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof cb7) {
            return (ai9) super.get((cb7) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof cb7) ? obj2 : (ai9) super.getOrDefault((cb7) obj, (ai9) obj2);
    }

    @Override // p000.q16, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof cb7) {
            return (ai9) super.remove((cb7) obj);
        }
        return null;
    }
}
