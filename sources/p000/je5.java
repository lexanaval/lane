package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class je5 extends i05 implements v64 {

    /* JADX INFO: renamed from: l */
    public final t16 f16111l;

    /* JADX INFO: renamed from: m */
    public Object f16112m;

    public je5(t16 t16Var, Object obj, Object obj2) {
        super(obj, obj2, (byte) 0);
        this.f16111l = t16Var;
        this.f16112m = obj2;
    }

    @Override // p000.i05, java.util.Map.Entry
    public final Object getValue() {
        return this.f16112m;
    }

    @Override // p000.i05, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f16112m;
        this.f16112m = obj;
        r16 r16Var = (r16) this.f16111l.f33227j;
        q16 q16Var = r16Var.f29764l;
        Object obj3 = this.f13580j;
        if (!q16Var.containsKey(obj3)) {
            return obj2;
        }
        boolean z = r16Var.f26636k;
        if (!z) {
            q16Var.put(obj3, obj);
        } else {
            if (!z) {
                bf2.m1136e();
                return null;
            }
            t89 t89Var = r16Var.f26634i[r16Var.f26635j];
            Object obj4 = t89Var.f33559i[t89Var.f33561k];
            q16Var.put(obj3, obj);
            r16Var.m9133d(obj4 != null ? obj4.hashCode() : 0, q16Var.f28221k, obj4, 0);
        }
        r16Var.f29767o = q16Var.f28223m;
        return obj2;
    }
}
