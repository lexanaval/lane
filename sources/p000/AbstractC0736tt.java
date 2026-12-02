package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: tt */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0736tt {

    /* JADX INFO: renamed from: a */
    public static final C0699st f34630a = new C0699st("");

    /* JADX INFO: renamed from: a */
    public static final List m10364a(C0699st c0699st, int i, int i2, C0099cm c0099cm) {
        List list;
        if (i == i2 || (list = c0699st.f32824i) == null) {
            return null;
        }
        int i3 = 0;
        if (i == 0 && i2 >= c0699st.f32825j.length()) {
            if (c0099cm == null) {
                return list;
            }
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            while (i3 < size) {
                Object obj = list.get(i3);
                if (((Boolean) c0099cm.mo37c(((C0662rt) obj).f31100a)).booleanValue()) {
                    arrayList.add(obj);
                }
                i3++;
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        while (i3 < size2) {
            C0662rt c0662rt = (C0662rt) list.get(i3);
            if (c0099cm != null ? ((Boolean) c0099cm.mo37c(c0662rt.f31100a)).booleanValue() : true) {
                int i4 = c0662rt.f31101b;
                int i5 = c0662rt.f31102c;
                if (m10365b(i, i2, i4, i5)) {
                    arrayList2.add(new C0662rt(nv4.m7752k(c0662rt.f31101b, i, i2) - i, nv4.m7752k(i5, i, i2) - i, (InterfaceC0550ot) c0662rt.f31100a, c0662rt.f31103d));
                }
            }
            i3++;
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m10365b(int i, int i2, int i3, int i4) {
        return (((i == i2) | (i3 == i4)) & (i == i3)) | ((i < i4) & (i3 < i2));
    }
}
