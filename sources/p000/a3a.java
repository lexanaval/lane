package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a3a extends c3a {

    /* JADX INFO: renamed from: i */
    public final String f130i;

    public a3a(String str) {
        this.f130i = str;
    }

    @Override // p000.c3a
    /* JADX INFO: renamed from: a */
    public final int mo100a() {
        return c3a.m1549d((byte) 96);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        c3a c3aVar = (c3a) obj;
        int iMo100a = c3aVar.mo100a();
        int iM1549d = c3a.m1549d((byte) 96);
        if (iM1549d != iMo100a) {
            return iM1549d - c3aVar.mo100a();
        }
        String str = ((a3a) c3aVar).f130i;
        int length = str.length();
        String str2 = this.f130i;
        if (str2.length() == length) {
            return str2.compareTo(str);
        }
        return str2.length() - str.length();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a3a.class != obj.getClass()) {
            return false;
        }
        return this.f130i.equals(((a3a) obj).f130i);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(c3a.m1549d((byte) 96)), this.f130i});
    }

    public final String toString() {
        return ov6.m8187o(new StringBuilder("\""), this.f130i, "\"");
    }
}
