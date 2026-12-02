package p000;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ek7 extends vb1 {

    /* JADX INFO: renamed from: b */
    public final p91 f7893b;

    /* JADX INFO: renamed from: c */
    public final f00 f7894c;

    public ek7(p91 p91Var, a74 a74Var) {
        super(a74Var);
        this.f7893b = p91Var;
        g48 g48VarMo24e = a74Var.mo24e();
        g48VarMo24e.getClass();
        this.f7894c = new f00(g48VarMo24e, (byte) 0);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return this.f7894c;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: g */
    public final int mo2983g(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        return arrayList.size();
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: h */
    public final Iterator mo2984h(Object obj) {
        Object[] objArr = (Object[]) obj;
        objArr.getClass();
        return new C0002a1(objArr, (byte) 1);
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: i */
    public final int mo2985i(Object obj) {
        Object[] objArr = (Object[]) obj;
        objArr.getClass();
        return objArr.length;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: l */
    public final Object mo2986l(Object obj) {
        throw null;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: m */
    public final Object mo2987m(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        Object objNewInstance = Array.newInstance((Class<?>) a25.m59m(this.f7893b), arrayList.size());
        objNewInstance.getClass();
        Object[] array = arrayList.toArray((Object[]) objNewInstance);
        array.getClass();
        return array;
    }

    @Override // p000.vb1
    /* JADX INFO: renamed from: n */
    public final void mo2988n(int i, Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        arrayList.add(i, obj2);
    }
}
