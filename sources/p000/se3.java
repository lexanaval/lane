package p000;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class se3 extends AbstractC0891y {

    /* JADX INFO: renamed from: a */
    public final a74 f32174a;

    /* JADX INFO: renamed from: b */
    public final a74 f32175b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ byte f32176c;

    /* JADX INFO: renamed from: d */
    public final re3 f32177d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public se3(a74 a74Var, a74 a74Var2, byte b) {
        this(a74Var, a74Var2, (char) 0);
        this.f32176c = b;
        a74Var.getClass();
        a74Var2.getClass();
        switch (b) {
            case 1:
                this(a74Var, a74Var2, (char) 0);
                g48 g48VarMo24e = a74Var.mo24e();
                g48 g48VarMo24e2 = a74Var2.mo24e();
                g48VarMo24e.getClass();
                g48VarMo24e2.getClass();
                this.f32177d = new re3("kotlin.collections.LinkedHashMap", g48VarMo24e, g48VarMo24e2);
                break;
            default:
                g48 g48VarMo24e3 = a74Var.mo24e();
                g48 g48VarMo24e4 = a74Var2.mo24e();
                g48VarMo24e3.getClass();
                g48VarMo24e4.getClass();
                this.f32177d = new re3("kotlin.collections.HashMap", g48VarMo24e3, g48VarMo24e4);
                break;
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        mo2985i(obj);
        g48 g48VarMo24e = mo24e();
        g48VarMo24e.getClass();
        zi1 zi1VarMo148c = eo2Var.mo148c(g48VarMo24e);
        Iterator itMo2984h = mo2984h(obj);
        int i = 0;
        while (itMo2984h.hasNext()) {
            Map.Entry entry = (Map.Entry) itMo2984h.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            zi1VarMo148c.mo161p(mo24e(), i, this.f32174a, key);
            i += 2;
            zi1VarMo148c.mo161p(mo24e(), i2, this.f32175b, value);
        }
        zi1VarMo148c.mo146a(g48VarMo24e);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        byte b = this.f32176c;
        return this.f32177d;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: f */
    public final Object mo4341f() {
        switch (this.f32176c) {
            case 0:
                return new HashMap();
            default:
                return new LinkedHashMap();
        }
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: g */
    public final int mo2983g(Object obj) {
        int size;
        switch (this.f32176c) {
            case 0:
                HashMap map = (HashMap) obj;
                map.getClass();
                size = map.size();
                break;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                linkedHashMap.getClass();
                size = linkedHashMap.size();
                break;
        }
        return size << 1;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: h */
    public final Iterator mo2984h(Object obj) {
        switch (this.f32176c) {
            case 0:
                Map map = (Map) obj;
                map.getClass();
                return map.entrySet().iterator();
            default:
                Map map2 = (Map) obj;
                map2.getClass();
                return map2.entrySet().iterator();
        }
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: i */
    public final int mo2985i(Object obj) {
        switch (this.f32176c) {
            case 0:
                Map map = (Map) obj;
                map.getClass();
                return map.size();
            default:
                Map map2 = (Map) obj;
                map2.getClass();
                return map2.size();
        }
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: k */
    public final void mo3667k(yi1 yi1Var, int i, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        Object objMo2672r = yi1Var.mo2672r(mo24e(), i, this.f32174a, null);
        int iMo3317j = yi1Var.mo3317j(mo24e());
        if (iMo3317j != i + 1) {
            fr2.m3611j(tc5.m10167j(i, iMo3317j, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            return;
        }
        boolean zContainsKey = map.containsKey(objMo2672r);
        a74 a74Var = this.f32175b;
        map.put(objMo2672r, (!zContainsKey || (a74Var.mo24e().mo536e() instanceof p37)) ? yi1Var.mo2672r(mo24e(), iMo3317j, a74Var, null) : yi1Var.mo2672r(mo24e(), iMo3317j, a74Var, s05.m9516o(objMo2672r, map)));
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: l */
    public final Object mo2986l(Object obj) {
        switch (this.f32176c) {
            case 0:
                throw null;
            default:
                throw null;
        }
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: m */
    public final Object mo2987m(Object obj) {
        switch (this.f32176c) {
            case 0:
                HashMap map = (HashMap) obj;
                map.getClass();
                return map;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                linkedHashMap.getClass();
                return linkedHashMap;
        }
    }

    public se3(a74 a74Var, a74 a74Var2, char c) {
        this.f32174a = a74Var;
        this.f32175b = a74Var2;
    }
}
