package p000;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ll8 implements jl8 {

    /* JADX INFO: renamed from: c */
    public final boolean f20028c;

    /* JADX INFO: renamed from: d */
    public final String[] f20029d;

    /* JADX INFO: renamed from: e */
    public final List[] f20030e;

    /* JADX INFO: renamed from: f */
    public final int f20031f;

    /* JADX INFO: renamed from: g */
    public final int[] f20032g;

    /* JADX INFO: renamed from: h */
    public final int[] f20033h;

    public ll8(Map map, boolean z) {
        this.f20028c = z;
        if (map.isEmpty()) {
            this.f20031f = 0;
            this.f20029d = new String[0];
            this.f20030e = new List[0];
            this.f20032g = new int[0];
            this.f20033h = new int[0];
            return;
        }
        if (!z) {
            int size = map.size();
            this.f20031f = size;
            this.f20029d = new String[size];
            this.f20030e = new List[size];
            int iM4825C = i15.m4825C(size);
            int[] iArr = new int[iM4825C];
            for (int i = 0; i < iM4825C; i++) {
                iArr[i] = -1;
            }
            this.f20032g = iArr;
            int i2 = this.f20031f;
            int[] iArr2 = new int[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                iArr2[i3] = -1;
            }
            this.f20033h = iArr2;
            int i4 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                this.f20029d[i4] = str;
                List[] listArr = this.f20030e;
                int size2 = list.size();
                ArrayList arrayList = new ArrayList(size2);
                for (int i5 = 0; i5 < size2; i5++) {
                    arrayList.add((String) list.get(i5));
                }
                listArr[i4] = arrayList;
                int iM6885f = m6885f(str) & (iM4825C - 1);
                int[] iArr3 = this.f20033h;
                int[] iArr4 = this.f20032g;
                iArr3[i4] = iArr4[iM6885f];
                iArr4[iM6885f] = i4;
                i4++;
            }
            return;
        }
        l71 l71Var = new l71();
        l71Var.f19244i = l71.f19241q;
        l71Var.f19245j = l71.f19242r;
        l71Var.f19247l = l71.f19243s;
        for (Map.Entry entry2 : map.entrySet()) {
            String str2 = (String) entry2.getKey();
            List list2 = (List) entry2.getValue();
            List list3 = (List) l71Var.get(str2);
            if (list3 != null) {
                l71Var.put(xb1.m12073x0(list3, list2), str2);
            } else {
                l71Var.put(list2, str2);
            }
        }
        int i6 = l71Var.f19246k;
        this.f20031f = i6;
        this.f20029d = new String[i6];
        this.f20030e = new List[i6];
        int iM4825C2 = i15.m4825C(i6);
        int[] iArr5 = new int[iM4825C2];
        for (int i7 = 0; i7 < iM4825C2; i7++) {
            iArr5[i7] = -1;
        }
        this.f20032g = iArr5;
        int i8 = this.f20031f;
        int[] iArr6 = new int[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            iArr6[i9] = -1;
        }
        this.f20033h = iArr6;
        int i10 = 0;
        for (Map.Entry entry3 : (i71) l71Var.entrySet()) {
            String str3 = (String) entry3.getKey();
            List list4 = (List) entry3.getValue();
            this.f20029d[i10] = str3;
            List[] listArr2 = this.f20030e;
            int size3 = list4.size();
            ArrayList arrayList2 = new ArrayList(size3);
            for (int i11 = 0; i11 < size3; i11++) {
                arrayList2.add((String) list4.get(i11));
            }
            listArr2[i10] = arrayList2;
            int iM6885f2 = m6885f(str3) & (iM4825C2 - 1);
            int[] iArr7 = this.f20033h;
            int[] iArr8 = this.f20032g;
            iArr7[i10] = iArr8[iM6885f2];
            iArr8[iM6885f2] = i10;
            i10++;
        }
    }

    @Override // p000.jl8
    /* JADX INFO: renamed from: a */
    public final Set mo5729a() {
        int i = this.f20031f;
        if (i == 0) {
            return co2.f4694i;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i2 = 0; i2 < i; i2++) {
            linkedHashSet.add(new i05(this.f20029d[i2], this.f20030e[i2]));
        }
        return linkedHashSet;
    }

    @Override // p000.jl8
    /* JADX INFO: renamed from: b */
    public final void mo5730b(m83 m83Var) {
        for (int i = 0; i < this.f20031f; i++) {
            m83Var.mo5o(this.f20029d[i], this.f20030e[i]);
        }
    }

    @Override // p000.jl8
    /* JADX INFO: renamed from: c */
    public final boolean mo5731c() {
        return this.f20028c;
    }

    @Override // p000.jl8
    /* JADX INFO: renamed from: d */
    public final List mo5732d(String str) {
        str.getClass();
        return m6886g(str);
    }

    @Override // p000.jl8
    /* JADX INFO: renamed from: e */
    public final String mo5733e(String str) {
        List listM6886g = m6886g(str);
        if (listM6886g != null) {
            return (String) xb1.m12060k0(listM6886g);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jl8)) {
            return false;
        }
        jl8 jl8Var = (jl8) obj;
        if (this.f20028c != jl8Var.mo5731c()) {
            return false;
        }
        return mo5729a().equals(jl8Var.mo5729a());
    }

    /* JADX INFO: renamed from: f */
    public final int m6885f(String str) {
        if (!this.f20028c) {
            return str.hashCode();
        }
        int length = str.length();
        int lowerCase = 0;
        for (int i = 0; i < length; i++) {
            lowerCase = (lowerCase * 31) + Character.toLowerCase(str.charAt(i));
        }
        return lowerCase;
    }

    /* JADX INFO: renamed from: g */
    public final List m6886g(String str) {
        if (this.f20031f == 0) {
            return null;
        }
        int iM6885f = m6885f(str);
        int[] iArr = this.f20032g;
        int i = iArr[iM6885f & (iArr.length - 1)];
        while (i >= 0) {
            if (ul8.m10755S(this.f20029d[i], str, this.f20028c)) {
                return this.f20030e[i];
            }
            i = this.f20033h[i];
        }
        return null;
    }

    public final int hashCode() {
        Set setMo5729a = mo5729a();
        return setMo5729a.hashCode() + (Boolean.hashCode(this.f20028c) * 961);
    }

    @Override // p000.jl8
    public final boolean isEmpty() {
        return this.f20031f == 0;
    }

    @Override // p000.jl8
    public final Set names() {
        int i = this.f20031f;
        if (i == 0) {
            return co2.f4694i;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i2 = 0; i2 < i; i2++) {
            linkedHashSet.add(this.f20029d[i2]);
        }
        return linkedHashSet;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StringValues(case=");
        sb.append(!this.f20028c);
        sb.append(") ");
        sb.append(mo5729a());
        return sb.toString();
    }
}
