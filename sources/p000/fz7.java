package p000;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fz7 extends AbstractC0411l1 {

    /* JADX INFO: renamed from: a */
    public final p91 f10277a;

    /* JADX INFO: renamed from: b */
    public final List f10278b;

    /* JADX INFO: renamed from: c */
    public final kf4 f10279c;

    /* JADX INFO: renamed from: d */
    public final Map f10280d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f10281e;

    public fz7(String str, p91 p91Var, p91[] p91VarArr, a74[] a74VarArr) {
        this.f10277a = p91Var;
        this.f10278b = wn2.f38991i;
        this.f10279c = o99.m7840K(hj4.f12910j, new my6(str, this, (byte) 14));
        if (p91VarArr.length != a74VarArr.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + p91Var.m8338d() + " should be marked @Serializable");
        }
        int iMin = Math.min(p91VarArr.length, a74VarArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(new ox5(p91VarArr[i], a74VarArr[i]));
        }
        Map mapM9496K = s05.m9496K(arrayList);
        this.f10280d = mapM9496K;
        Set<Map.Entry> setEntrySet = mapM9496K.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : setEntrySet) {
            String strMo3220a = ((a74) entry.getValue()).mo24e().mo3220a();
            Object obj = linkedHashMap.get(strMo3220a);
            if (obj == null) {
                linkedHashMap.containsKey(strMo3220a);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                StringBuilder sb = new StringBuilder("Multiple sealed subclasses of '");
                sb.append(this.f10277a);
                sb.append("' have the same serial name '");
                sb.append(strMo3220a);
                sb.append("': '");
                sb.append(entry2.getKey());
                Object key = entry.getKey();
                sb.append("', '");
                sb.append(key);
                sb.append('\'');
                throw new IllegalStateException(sb.toString().toString());
            }
            linkedHashMap.put(strMo3220a, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(s05.m9521t(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (a74) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.f10281e = linkedHashMap2;
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return (g48) this.f10279c.getValue();
    }

    @Override // p000.AbstractC0411l1
    /* JADX INFO: renamed from: f */
    public final a74 mo3869f(yi1 yi1Var, String str) {
        a74 a74Var = (a74) this.f10281e.get(str);
        if (a74Var != null) {
            return a74Var;
        }
        super.mo3869f(yi1Var, str);
        return null;
    }

    @Override // p000.AbstractC0411l1
    /* JADX INFO: renamed from: g */
    public final a74 mo3870g(eo2 eo2Var, Object obj) {
        a74 a74Var;
        obj.getClass();
        a74 a74Var2 = (a74) this.f10280d.get(fk7.m3566a(obj.getClass()));
        if (a74Var2 != null) {
            a74Var = a74Var2;
        } else {
            super.mo3870g(eo2Var, obj);
            a74Var = null;
        }
        if (a74Var != null) {
            return a74Var;
        }
        return null;
    }

    @Override // p000.AbstractC0411l1
    /* JADX INFO: renamed from: h */
    public final p91 mo3871h() {
        return this.f10277a;
    }

    public fz7(String str, p91 p91Var, p91[] p91VarArr, a74[] a74VarArr, Annotation[] annotationArr) {
        this(str, p91Var, p91VarArr, a74VarArr);
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.f10278b = listAsList;
    }
}
